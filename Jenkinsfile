// web-e2e-tests pipeline
//   1. installs core-ui into the local Maven repo
//   2. runs the Cucumber suite headless
//   3. on failures: runs the fix-failure agent, re-checks, then pr-agent raises a PR (never merges)
//
// Works on a Jenkins controller running on macOS/Linux (sh) or Windows (bat).
// Jenkins credentials expected (Manage Jenkins > Credentials > System > Global):
//   github-https  - Username with password: GitHub username + fine-grained PAT   (git clone/push)
//   github-pat    - Secret text: the same fine-grained PAT                         (gh CLI, pr-agent)
//   copilot-pat   - Secret text: the same PAT (needs "Copilot Requests" account permission)
//   app-test-user - (optional) Username with password for your application under test

def run(String cmd) {
    if (isUnix()) { sh cmd } else { bat cmd }
}

def runStatus(String cmd) {
    return isUnix() ? sh(script: cmd, returnStatus: true) : bat(script: cmd, returnStatus: true)
}

def failedScenarios() {
    if (!fileExists('target/rerun.txt')) return []
    return readFile('target/rerun.txt').readLines().collect { it.trim() }.findAll { it }
}

pipeline {
    agent any

    parameters {
        string(name: 'TAGS', defaultValue: '', description: 'Cucumber tag expression, e.g. @smoke or "@SCRUM-12 and not @wip". Empty = all.')
        string(name: 'BASE_URL', defaultValue: '', description: 'Override base.url. Empty = value in config.properties.')
        booleanParam(name: 'AUTO_FIX', defaultValue: true, description: 'On failure run fix-failure + pr-agent (uses Copilot credits).')
        string(name: 'MAX_FAILURES_TO_FIX', defaultValue: '5', description: 'Skip auto-fix if more scenarios than this failed (likely an outage, not broken tests).')
    }

    environment {
        GITHUB_OWNER  = 'CHANGE_ME_GITHUB_USERNAME'
        CORE_UI_REPO  = "https://github.com/${GITHUB_OWNER}/core-ui.git"
        AGENTS_REPO   = "https://github.com/${GITHUB_OWNER}/copilot-agents.git"
        BASE_BRANCH   = 'main'
        HEADLESS      = 'true'
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '20'))
        disableConcurrentBuilds()
        timeout(time: 60, unit: 'MINUTES')
    }

    // Copilot Free has a small monthly allowance - keep scheduled runs modest.
    triggers {
        cron('H 7 * * 1-5')   // weekdays around 07:00
    }

    stages {

        stage('Install core-ui') {
            steps {
                dir('.deps/core-ui') {
                    git url: env.CORE_UI_REPO, branch: 'main', credentialsId: 'github-https'
                    run 'mvn -B -q clean install -DskipTests'
                }
            }
        }

        stage('Run UI tests') {
            steps {
                script {
                    def tagArg = params.TAGS?.trim() ? "\"-Dcucumber.filter.tags=${params.TAGS.trim()}\"" : ''
                    def urlArg = params.BASE_URL?.trim() ? "\"-Dbase.url=${params.BASE_URL.trim()}\"" : ''
                    int rc = runStatus("mvn -B clean test -Dheadless=true -DtestFailureIgnore=true ${tagArg} ${urlArg}")

                    def failed = failedScenarios()
                    env.FAILED_COUNT = "${failed.size()}"
                    if (rc != 0 && failed.isEmpty()) {
                        error "Maven failed (exit ${rc}) without scenario failures - compilation or setup problem, not auto-fixable."
                    }
                    if (!failed.isEmpty()) {
                        writeFile file: 'target/rerun-initial.txt', text: failed.join('\n') + '\n'
                        unstable "${failed.size()} scenario(s) failed"
                    }
                }
            }
        }

        stage('Auto-fix failures (fix-failure agent)') {
            when {
                expression {
                    params.AUTO_FIX &&
                    env.FAILED_COUNT.toInteger() > 0 &&
                    env.FAILED_COUNT.toInteger() <= params.MAX_FAILURES_TO_FIX.toInteger()
                }
            }
            steps {
                dir('.deps/copilot-agents') {
                    git url: env.AGENTS_REPO, branch: 'main', credentialsId: 'github-https'
                }
                script {
                    if (isUnix()) {
                        sh 'mkdir -p .github/agents && cp .deps/copilot-agents/agents/*.agent.md .github/agents/'
                    } else {
                        bat '''
                            if not exist .github\\agents mkdir .github\\agents
                            copy /Y .deps\\copilot-agents\\agents\\*.agent.md .github\\agents\\
                        '''
                    }
                }
                withCredentials([string(credentialsId: 'copilot-pat', variable: 'COPILOT_GITHUB_TOKEN')]) {
                    run 'copilot -p "Fix the failing scenarios listed in target/rerun.txt, following your instructions exactly. Write target/autofix-report.md." --agent=fix-failure --allow-all-tools --additional-mcp-config @.deps/copilot-agents/mcp/copilot-cli-mcp-config.json --share=target/fix-failure-session.md'
                }
            }
        }

        stage('Raise PR (pr-agent)') {
            when {
                expression {
                    params.AUTO_FIX && fileExists('target/autofix-report.md') &&
                    !readFile('target/autofix-report.md').contains('NOTHING_FIXED')
                }
            }
            steps {
                withCredentials([
                    string(credentialsId: 'copilot-pat', variable: 'COPILOT_GITHUB_TOKEN'),
                    string(credentialsId: 'github-pat', variable: 'GH_TOKEN')
                ]) {
                    run 'copilot -p "Raise a pull request for the test fixes described in target/autofix-report.md, following your instructions exactly." --agent=pr-agent --allow-all-tools --share=target/pr-agent-session.md'
                }
            }
        }
    }

    post {
        always {
            junit testResults: 'target/cucumber-junit.xml', allowEmptyResults: true
            archiveArtifacts allowEmptyArchive: true, artifacts: [
                'target/cucumber-report.html',
                'target/cucumber-report.json',
                'target/rerun-initial.txt',
                'target/autofix-report.md',
                'target/pr-body.md',
                'target/*-session.md',
                'target/playwright-artifacts/**'
            ].join(',')
        }
    }
}

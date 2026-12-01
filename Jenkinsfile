// web-e2e-tests pipeline
//   1. installs core-ui into the local Maven repo
//   2. runs the Cucumber suite headless
//   3. on failures: Claude Code runs the fix-failure agent, then pr-agent raises a PR (never merges)
//
// Works on a Jenkins controller running on macOS/Linux (sh) or Windows (bat).
// Jenkins credentials expected (Manage Jenkins > Credentials > System > Global):
//   github-https      - Username with password: GitHub username + fine-grained PAT (git clone/push)
//   github-pat        - Secret text: the same fine-grained PAT                       (gh CLI, pr-agent)
//   claude-oauth-token - Secret text: token from `claude setup-token` (Claude Pro/Max)  (Claude Code)
//   app-test-user     - (optional) Username with password for your application under test

def shellCmd(String cmd) {
    if (isUnix()) { sh cmd } else { bat cmd }
}

def shellCmdStatus(String cmd) {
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
        booleanParam(name: 'AUTO_FIX', defaultValue: true, description: 'On failure run fix-failure + pr-agent with Claude Code (uses your Claude Pro usage).')
        string(name: 'MAX_FAILURES_TO_FIX', defaultValue: '5', description: 'Skip auto-fix if more scenarios than this failed (likely an outage, not broken tests).')
    }

    environment {
        GITHUB_OWNER  = 'sandarbh90'
        CORE_UI_REPO  = "https://github.com/${GITHUB_OWNER}/core-ui.git"
        AGENTS_REPO   = "https://github.com/${GITHUB_OWNER}/claude-agents.git"
        BASE_BRANCH   = 'main'
        HEADLESS      = 'true'
        // Spend caps per agent run (USD) - Claude Code stops when it reaches them
        FIX_BUDGET_USD = '3'
        PR_BUDGET_USD  = '0.5'
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '20'))
        disableConcurrentBuilds()
        timeout(time: 60, unit: 'MINUTES')
    }

    // Each auto-fix run uses your Claude Pro usage - keep scheduled runs modest.
    triggers {
        cron('H 7 * * 1-5')   // weekdays around 07:00
    }

    stages {

        stage('Install core-ui') {
            steps {
                dir('.deps/core-ui') {
                    git url: env.CORE_UI_REPO, branch: 'main', credentialsId: 'github-https'
                    script { shellCmd 'mvn -B -q clean install -DskipTests' }
                }
            }
        }

        stage('Run UI tests') {
            steps {
                script {
                    def tagArg = params.TAGS?.trim() ? "\"-Dcucumber.filter.tags=${params.TAGS.trim()}\"" : ''
                    def urlArg = params.BASE_URL?.trim() ? "\"-Dbase.url=${params.BASE_URL.trim()}\"" : ''
                    int rc = shellCmdStatus("mvn -B clean test -Dheadless=true -DtestFailureIgnore=true ${tagArg} ${urlArg}")

                    // Keep the original results: the fix-failure agent's re-runs overwrite cucumber-junit.xml
                    if (fileExists('target/cucumber-junit.xml')) {
                        writeFile file: 'target/initial-results/cucumber-junit.xml', text: readFile('target/cucumber-junit.xml')
                    }
                    if (fileExists('target/cucumber-report.html')) {
                        writeFile file: 'target/initial-results/cucumber-report.html', text: readFile('target/cucumber-report.html')
                    }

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
                dir('.deps/claude-agents') {
                    git url: env.AGENTS_REPO, branch: 'main', credentialsId: 'github-https'
                }
                script {
                    if (isUnix()) {
                        sh 'mkdir -p .claude/agents && cp .deps/claude-agents/agents/*.md .claude/agents/'
                    } else {
                        bat '''
                            if not exist .claude\\agents mkdir .claude\\agents
                            copy /Y .deps\\claude-agents\\agents\\*.md .claude\\agents\\
                        '''
                    }
                }
                withCredentials([string(credentialsId: 'claude-oauth-token', variable: 'CLAUDE_CODE_OAUTH_TOKEN')]) {
                    script {
                        shellCmd('claude -p "Fix the failing scenarios listed in target/rerun.txt, following your instructions exactly. Write target/autofix-report.md." ' +
                            '--agent fix-failure ' +
                            '--mcp-config .deps/claude-agents/mcp/ci-mcp.json --strict-mcp-config ' +
                            '--permission-mode acceptEdits --permission-prompts none ' +
                            '--allowedTools "Bash(mvn *),mcp__playwright" ' +
                            '--disallowedTools "Bash(git *),Bash(gh *)" ' +
                            "--max-budget-usd ${env.FIX_BUDGET_USD} " +
                            '--output-format json > target/fix-failure-result.json')
                    }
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
                    string(credentialsId: 'claude-oauth-token', variable: 'CLAUDE_CODE_OAUTH_TOKEN'),
                    string(credentialsId: 'github-pat', variable: 'GH_TOKEN')
                ]) {
                    script {
                        shellCmd("claude -p \"Raise a pull request for the test fixes described in target/autofix-report.md, following your instructions exactly. Base branch: ${env.BASE_BRANCH}. Build tag: ${env.BUILD_TAG}. Build URL: ${env.BUILD_URL}\" " +
                            '--agent pr-agent --strict-mcp-config ' +
                            '--permission-mode acceptEdits --permission-prompts none ' +
                            '--allowedTools "Bash(git *),Bash(gh *)" ' +
                            '--disallowedTools "Bash(git push --force *),Bash(git push -f *),Bash(gh pr merge *),Bash(git reset --hard *)" ' +
                            "--max-budget-usd ${env.PR_BUDGET_USD} " +
                            '--output-format json > target/pr-agent-result.json')
                    }
                }
            }
        }
    }

    post {
        always {
            junit testResults: 'target/initial-results/cucumber-junit.xml', allowEmptyResults: true
            archiveArtifacts allowEmptyArchive: true, artifacts: [
                'target/initial-results/**',
                'target/cucumber-report.html',
                'target/cucumber-report.json',
                'target/rerun-initial.txt',
                'target/autofix-report.md',
                'target/pr-body.md',
                'target/*-result.json',
                'target/playwright-artifacts/**'
            ].join(',')
        }
    }
}

# CLAUDE.md

Project instructions are shared with GitHub Copilot; the single source is:

@.github/copilot-instructions.md

## Agents
Claude Code subagents live in `.claude/agents/` and mirror `.github/agents/` (Copilot format).
When you change an agent's instructions, update both copies.

Typical pipeline:
1. `jira-agent` - fetch a Jira story into `stories/<KEY>.md`.
2. `playwright-test` - generate and run Cucumber tests for that story.
3. `fix-failure` - triage and repair failed scenarios, write `target/autofix-report.md`.
4. `pr-agent` - commit the fixes on an `autofix/` branch and open a PR.

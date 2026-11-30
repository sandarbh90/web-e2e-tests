# Copilot instructions - web-e2e-tests

This repo holds Cucumber BDD UI tests in Java 21 + Maven, built on the `core-ui` library (`com.sandarbh.qa:core-ui`).

## Structure
- `src/test/resources/features/**` - Gherkin. Feature tagged `@<JIRA-KEY>`, scenarios `@<JIRA-KEY>-AC<n>`.
- `src/test/java/com/sandarbh/qa/e2e/pages` - page objects, all `extends BasePage`.
- `src/test/java/com/sandarbh/qa/e2e/steps` - thin step definitions calling page objects.
- `src/test/java/com/sandarbh/qa/e2e/hooks/Hooks.java` - browser lifecycle via `BrowserManager`.
- `stories/<KEY>.md` - acceptance criteria written by the jira_agent.

## Conventions
- Locators: `byRole` > `byLabel` > `byPlaceholder` > `byTestId` > `byText` > `css`. No XPath.
- No `Thread.sleep` / `waitForTimeout`; rely on auto-wait and BasePage assertions.
- Locators are private final fields; public page methods express user intent.
- Secrets via `FrameworkConfig.get(...)` (env vars / Jenkins credentials). Never hard-code credentials.
- Run a story: `mvn test -Dcucumber.filter.tags="@KEY"`; watch the browser: add `-Dheadless=false`.

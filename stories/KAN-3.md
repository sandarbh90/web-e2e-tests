# KAN-3: Change title of the page to swag labs
Jira: https://sandarbhmaheshwari.atlassian.net/browse/KAN-3
Status: To Do | Type: Task | Fetched: 2026-12-07

## Story
When I login as a standard user

Then I validate title of the page is “Swag Labs”

## Acceptance criteria
AC1: Page title is "Swag Labs" after login as a standard user
  When I login as a standard user
  Then I validate title of the page is “Swag Labs”

(AC text is verbatim from Jira. The Jira description has no explicit AC labels; AC1 maps to its single When/Then block.)

## Test data / environment notes
- Role/user: "standard user" (stated in story).
- Expected title: "Swag Labs" (stated in story).
- Application URL: none stated in the story. Repo config `src/test/resources/config.properties` points to https://www.saucedemo.com with username `standard_user` (inferred; credentials come from repo config, not stored here).

## Open questions
- "Title of the page": the browser tab title (`<title>`), the visible header logo text ("Swag Labs" on the inventory page), or both?
- The summary says "Change title of the page", implying a product change. Is the title currently something else, or is this a check of existing behaviour?
- Should the title also be checked on the login page or other pages (cart, checkout), or only the page shown right after login?
- Is the target environment the SauceDemo site in the repo config (inferred), or a different URL?

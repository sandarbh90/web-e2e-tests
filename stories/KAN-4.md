# KAN-4: Check the price is updated for Sauce Labs Fleece Jacket
Jira: https://sandarbhmaheshwari.atlassian.net/browse/KAN-4
Status: To Do | Type: Task | Priority: Medium | Fetched: 2026-12-14

## Story
When I login as a standard user

Then I validate that the price of “Sauce Labs Fleece Jacket” is updated to “$49.99”

## Acceptance criteria
AC1: Sauce Labs Fleece Jacket price is $49.99 after login as a standard user
  When I login as a standard user
  Then I validate that the price of “Sauce Labs Fleece Jacket” is updated to “$49.99”

(AC text is verbatim from Jira. The Jira description has no explicit AC labels; AC1 maps to its single When/Then block. The issue has no comments.)

## Test data / environment notes
- Role/user: "standard user" (stated in story).
- Product: "Sauce Labs Fleece Jacket" (stated in story).
- Expected price: "$49.99" (stated in story).
- Application URL: none stated in the story. Repo config `src/test/resources/config.properties` points to https://www.saucedemo.com with username `standard_user` (inferred; credentials come from repo config, not stored here).

## Open questions
- Where should the price be checked: the inventory list only, or also the product detail page, cart and checkout overview?
- "Updated to $49.99" implies a price change. What was the previous price, and is this checking a product change or existing behaviour?
- Is the target environment the SauceDemo site in the repo config (inferred), or a different URL?

# KAN-2: Write e2e test for the product addition and remove from the cart
Jira: https://sandarbhmaheshwari.atlassian.net/browse/KAN-2
Status: To Do | Type: Task | Fetched: 2026-12-01

## Story
Given I login as a standard user
When I add multiple products in the cart
Then I verified produts are added into the cart

Given I login as a standard user
When I add multiple products in the cart
And I verified produts are added into the cart
When I click on Remove from the cart
Then I verify that the product is removed from the cart

## Acceptance criteria
AC1: Add multiple products to the cart as a standard user
  Given I login as a standard user
  When I add multiple products in the cart
  Then I verified produts are added into the cart

AC2: Remove a product from the cart as a standard user
  Given I login as a standard user
  When I add multiple products in the cart
  And I verified produts are added into the cart
  When I click on Remove from the cart
  Then I verify that the product is removed from the cart

(AC text is verbatim from Jira, including the "produts" typo. The Jira description has no explicit AC labels; AC1/AC2 map to its two Given/When/Then blocks.)

## Test data / environment notes
- Role/user: "standard user" (stated in story).
- Application URL: none stated in the story. Repo config `src/test/resources/config.properties` points to https://www.saucedemo.com with username `standard_user` (inferred; credentials come from repo config, not stored here).
- Products: "multiple products" stated; which ones and how many are not stated.

## Open questions
- Which products, and how many, count as "multiple" (e.g. 2, 3, all six)?
- How should "products are added into the cart" be verified: cart badge count, cart page item names, prices, quantities, or all of these?
- AC2: "Remove" from where: the cart page or the inventory page's Remove button? Remove one product or all of them?
- AC2: after removal, should the test also check that the remaining products are still in the cart and that the badge count drops?
- Are negative/edge paths (e.g. removing the last item leaves an empty cart, other user types) in scope?
- Is the target environment the SauceDemo site in the repo config (inferred), or a different URL?

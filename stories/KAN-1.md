# KAN-1: Write E2E test for checkout process
Jira: https://sandarbhmaheshwari.atlassian.net/browse/KAN-1
Status: To Do | Type: Task | Fetched: 2026-12-01

## Story
Given I login as a standard user
And I add a product in the cart
And I click checkout
When I add information details
And I click on Continue
Then I confirm all the details are correct on review page
And I click on finish
And I validate "Thank you for your order!" message is displayed

## Acceptance criteria
AC1: Successful checkout as a standard user
  Given I login as a standard user
  And I add a product in the cart
  And I click checkout
  When I add information details
  And I click on Continue
  Then I confirm all the details are correct on review page
  And I click on finish
  And I validate "Thank you for your order!" message is displayed

## Test data / environment notes
- Role/user: "standard user" (stated in story).
- Expected confirmation text: "Thank you for your order!" (stated in story).
- Application URL: none stated in the story. Repo config `src/test/resources/config.properties` points to https://www.saucedemo.com with username `standard_user` (inferred; credentials come from repo config, not stored here).
- Product: none stated (any product).
- Checkout information details (first name, last name, postal code, etc.): none stated.

## Open questions
- Which product(s) should be added to the cart? Any product, a specific one, or more than one?
- What values should be used for the "information details" step (e.g. first name, last name, postal code)?
- What does "all the details are correct on review page" cover exactly: product name, quantity, item price, item total, tax, total, payment/shipping info?
- Should the test also assert on the remainder of the confirmation page (e.g. header, sub-text, "Back Home" button, cart badge cleared), or only the "Thank you for your order!" message?
- Are negative paths (e.g. missing information details, other user types) in scope, or only this happy path?
- Is the target environment the SauceDemo site in the repo config (inferred), or a different URL?

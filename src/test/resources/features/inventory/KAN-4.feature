@KAN-4
Feature: Product price in the catalogue
  As a standard user I see the updated price of the Sauce Labs Fleece Jacket.
  Story: stories/KAN-4.md

  # The story doesn't say where the price is shown; AC1 is verified on the products list
  # shown right after login.
  @KAN-4-AC1
  Scenario: Sauce Labs Fleece Jacket price is $49.99 after login as a standard user
    Given the user is on the login page
    When the user logs in with valid credentials
    Then the products page is displayed
    And the price of "Sauce Labs Fleece Jacket" is "$49.99"

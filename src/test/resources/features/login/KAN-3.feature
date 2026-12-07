@KAN-3
Feature: Page title after login
  As a standard user I see the "Swag Labs" title after logging in.
  Story: stories/KAN-3.md

  # "Title of the page" is ambiguous in the story; AC1 is verified as the browser tab title,
  # and the visible header logo text is checked in the same scenario.
  @KAN-3-AC1
  Scenario: Page title is "Swag Labs" after login as a standard user
    Given the user is on the login page
    When the user logs in with valid credentials
    Then the products page is displayed
    And the browser tab title is "Swag Labs1"
    And the header logo reads "Swag Labs1"

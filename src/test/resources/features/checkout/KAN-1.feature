@KAN-1
Feature: Checkout process
  As a standard user I can buy a product end to end and receive an order confirmation.
  Story: stories/KAN-1.md

  @KAN-1-AC1
  Scenario: Successful checkout as a standard user
    Given the user is on the login page
    And the user logs in with valid credentials
    And the user adds the first listed product to the cart
    And the user proceeds to checkout from the cart
    When the user enters checkout information with first name "Test", last name "User" and postal code "12345"
    And the user continues to the order review
    Then the order review lists the product added to the cart
    And the order review shows the item total and the total including tax
    When the user finishes the order
    Then the order confirmation message "Thank you for your order!" is displayed

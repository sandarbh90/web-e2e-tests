@KAN-2
Feature: Add and remove products in the cart
  As a standard user I can add several products to my cart and remove one again.
  Story: stories/KAN-2.md

  @KAN-2-AC1
  Scenario: Standard user adds multiple products to the cart
    Given the user is on the login page
    And the user logs in with valid credentials
    When the user adds the first 2 listed products to the cart
    And the user opens the cart
    Then the cart lists exactly the products added
    And the cart icon shows 2 items

  @KAN-2-AC2
  Scenario: Standard user removes a product from the cart
    Given the user is on the login page
    And the user logs in with valid credentials
    And the user adds the first 2 listed products to the cart
    And the user opens the cart
    And the cart lists exactly the products added
    When the user removes the first added product from the cart
    Then the cart no longer lists the removed product
    And the cart still lists the other added products
    And the cart icon shows 1 item

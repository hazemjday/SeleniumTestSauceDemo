Feature: Shopping Cart
    As a Sauce Demo customer
    I want to add and remove items from my cart
    So that I can manage what I'm about to purchase

Background:
    Given the user is logged in as "standard_user"

Scenario: Cart is empty by default
    Then the cart badge should not be displayed


Scenario: Add multiple items to the cart
    When the user adds the first 3 items to the cart
    Then the cart badge should show 3


Scenario: Remove an item from the cart
    And the user has added "Sauce Labs Backpack" to the cart
    When the user removes "Sauce Labs Backpack" from the cart
    Then the cart badge should not be displayed

Scenario: Cart persists when navigating to the cart page
    And the user has added 2 items to the cart
    When the user navigates to the cart page
    Then the cart page should display 2 items
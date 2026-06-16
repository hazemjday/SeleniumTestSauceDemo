Feature: Checkout
  As a Sauce Demo customer
  I want to complete the checkout process
  So that I can finish my purchase

    Background:
    Given the user is logged in as "standard_user"
    And the user has added 2 items to the cart
    And the user navigates to the cart page
    And the user proceeds to checkout

    Scenario: Checkout with valid information
    When the user fills in first name "Hazem" last name "Test" and zip "5000"
    And the user clicks continue
    Then the order summary should be displayed

    Scenario: Checkout fails with missing first name
    When the user fills in first name "" last name "Test" and zip "5000"
    And the user clicks continue
    Then the checkout error should say "First Name is required"

    Scenario: Checkout fails with missing last name
    When the user fills in first name "Hazem" last name "" and zip "5000"
    And the user clicks continue
    Then the checkout error should say "Last Name is required"

    Scenario: Checkout fails with missing zip code
    When the user fills in first name "Hazem" last name "Test" and zip ""
    And the user clicks continue
    Then the checkout error should say "Postal Code is required"

    Scenario: Order summary shows correct item total and tax
    When the user fills in first name "Hazem" last name "Test" and zip "5000"
    And the user clicks continue
    Then the item total should match the cart total
    And the tax should be calculated correctly
    And the final total should equal item total plus tax

    Scenario: Complete the order successfully
    When the user fills in first name "Hazem" last name "Test" and zip "5000"
    And the user clicks continue
    And the user clicks finish
    Then the order should be completed successfully
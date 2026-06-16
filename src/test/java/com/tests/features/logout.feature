Feature: Logout
  As a Sauce Demo customer
  I want to log out of my account
  So that my session is properly closed and secure

  Background:
    Given the user is logged in as "standard_user"

  Scenario: User logs out from inventory page
    When the user clicks the logout button
    Then the user should be redirected to the login page

  Scenario: Session is invalidated after logout
    When the user clicks the logout button
    And the user tries to navigate directly to the inventory page
    Then the user should be redirected to the login page
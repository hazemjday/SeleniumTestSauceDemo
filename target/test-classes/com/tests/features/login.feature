#each scenario respond to a specific question 
# we can add login without username or without password
Feature: Login
    As a Sauce Demo customer
    I want to log into my account
    So that I can access the store

Scenario Outline: Successful login with valid users
    Given the user is on the login page
    When the user logs in as "<user>"
    Then the user should land on the inventory page

        Examples:
        | user                    |
        | standard_user           |
        | problem_user            |
        | performance_glitch_user |
        | error_user              |
        | visual_user             |


Scenario: Locked out user cannot login
    Given the user is on the login page
    When the user logs in as "locked_out_user"
    Then an error message should be displayed


Scenario: Login with empty username
    Given the user is on the login page
    When the user logs in with username "" and password "secret_sauce"
    Then an error message should say "Username is required"


Scenario: Login with wrong password
    Given the user is on the login page
    When the user logs in with username "standard_user" and password "wrong_pass"
    Then an error message should say "Username and password do not match any user in this service"
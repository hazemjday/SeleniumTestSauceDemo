package com.tests.steps;

import com.tests.hooks.Hooks;
import com.tests.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("the user is on the login page")
    public void userIsOnLoginPage() {
        Hooks.getDriver().get("https://www.saucedemo.com");
        loginPage = new LoginPage(Hooks.getDriver());
    }

    @When("the user logs in as {string}")
    public void loginAs(String username) {
        loginPage.enterUsername(username);
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
    }

    @When("the user logs in with username {string} and password {string}")
    public void loginWithCredentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("the user should land on the inventory page")
    public void verifyOnInventoryPage() {
        Assertions.assertTrue(
            Hooks.getDriver().getCurrentUrl().contains("inventory"),
            "Expected to land on inventory page but URL was: " + Hooks.getDriver().getCurrentUrl()
        );
    }

    @Then("an error message should be displayed")
    public void verifyErrorMessageDisplayed() {
        Assertions.assertTrue(
            loginPage.isErrorMessageDisplayed(),
            "Expected an error message to be displayed"
        );
    }

    @Then("an error message should say {string}")
    public void verifyErrorMessageText(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assertions.assertTrue(
            actualMessage.contains(expectedMessage),
            "Expected error message to contain: \"" + expectedMessage + "\" but got: \"" + actualMessage + "\""
        );
    }
    

@Given("the user is logged in as {string}")
    public void loggedIn(String username) {
    Hooks.getDriver().get("https://www.saucedemo.com");
    loginPage = new LoginPage(Hooks.getDriver());
    loginPage.enterUsername(username);
    loginPage.enterPassword("secret_sauce");
    loginPage.clickLogin();
    }
}
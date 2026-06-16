package com.tests.steps;


import com.tests.hooks.Hooks;
import com.tests.pages.InventoryPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LogoutSteps {

    private InventoryPage inventoryPage;

    @When("the user clicks the logout button")
    public void clickLogout() {
        inventoryPage = new InventoryPage(Hooks.getDriver());
        inventoryPage.clickLogout();
    }

    @And("the user tries to navigate directly to the inventory page")
    public void navigateDirectlyToInventory() {
        Hooks.getDriver().get("https://www.saucedemo.com/inventory.html");
    }

    @Then("the user should be redirected to the login page")
    public void verifyRedirectedToLoginPage() {
        boolean redirected = new WebDriverWait(Hooks.getDriver(), Duration.ofSeconds(10))
            .until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
        Assertions.assertTrue(redirected,
            "Expected login page URL but was: " + Hooks.getDriver().getCurrentUrl());
    }
}
package com.tests.steps;

import com.tests.hooks.Hooks;
import com.tests.pages.InventoryPage;
import com.tests.pages.CartPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CartSteps {

    private final InventoryPage inventoryPage = new InventoryPage(Hooks.getDriver());
    private CartPage cartPage;

// first scenario initially empty badge 
    @Then("the cart badge should not be displayed")
    public void verifyCartBadgeNotDisplayed() {
        Assertions.assertFalse(
            inventoryPage.isCartBadgeDisplayed(),
            "Expected cart badge to not be displayed, but it was"
        );
    }


//second scenario when we add three first items they should be displaued in the badge 
    @When("the user adds the first {int} items to the cart")
    public void addFirstNItemsToCart(int count) {
        inventoryPage.addFirstNItemsToCart(count);
    }

    @Then("the cart badge should show {int}")
    public void verifyCartBadgeCount(int expectedCount) {
        int actualCount = inventoryPage.getCartBadgeCount();
        Assertions.assertEquals(
            expectedCount, actualCount,
            "Expected cart badge to show " + expectedCount + " but was " + actualCount
        );
    }
//the same then of the first scenario


//third scenario add an item and remove it 
    @Given("the user has added {string} to the cart")
    public void givenUserHasAddedItemToCart(String itemName) {
        inventoryPage.addItemToCartByName(itemName);
    }
    
    @When("the user removes {string} from the cart")
    public void removeItemFromCart(String itemName) {
        inventoryPage.removeItemFromCartByName(itemName);
    }

//fourth scenario the cart contains the same added number of products 
    @Given("the user has added {int} items to the cart")
    public void givenUserHasAddedNItemsToCart(int count) {
        inventoryPage.addFirstNItemsToCart(count);
    }

    @When("the user navigates to the cart page")
    public void navigateToCartPage() {
        inventoryPage.clickCartIcon();
    }



    @Then("the cart page should display {int} items")
    public void verifyCartPageItemCount(int expectedCount) {
        cartPage = new CartPage(Hooks.getDriver());
        int actualCount = cartPage.getCartItemCount();
        Assertions.assertEquals(
            expectedCount, actualCount,
            "Expected cart page to show " + expectedCount + " items but was " + actualCount
        );
    }
}
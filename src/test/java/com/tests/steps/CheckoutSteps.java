package com.tests.steps;

import com.tests.hooks.Hooks;
import com.tests.pages.CartPage;
import com.tests.pages.CheckoutCompletePage;
import com.tests.pages.CheckoutStepOnePage;
import com.tests.pages.CheckoutStepTwoPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private CartPage cartPage;
    private CheckoutStepOnePage checkoutStepOnePage;
    private CheckoutStepTwoPage checkoutStepTwoPage;
    private CheckoutCompletePage checkoutCompletePage;
    private double cartTotalBeforeCheckout;

    // all the filling conditions 
    @When("the user proceeds to checkout")
    public void proceedToCheckout() {
        cartPage = new CartPage(Hooks.getDriver());
        cartTotalBeforeCheckout = cartPage.getCartTotal();
        cartPage.clickCheckout();
    }

    @And("the user fills in first name {string} last name {string} and zip {string}")
    public void fillCheckoutInfo(String firstName, String lastName, String zip) {
        checkoutStepOnePage = new CheckoutStepOnePage(Hooks.getDriver());
        checkoutStepOnePage.fillFirstName(firstName);
        checkoutStepOnePage.fillLastName(lastName);
        checkoutStepOnePage.fillZipCode(zip);
    }

    @And("the user clicks continue")
    public void clickContinue() {
        checkoutStepOnePage.clickContinue();
    }

    @Then("the order summary should be displayed")
    public void verifyOrderSummaryDisplayed() {
        Assertions.assertTrue(
            Hooks.getDriver().getCurrentUrl().contains("checkout-step-two"),
            "Expected to be on order summary page"
        );
    }



    @Then("the checkout error should say {string}")
    public void verifyErrorMessage(String expectedMessage) {
        String actualMessage = checkoutStepOnePage.getErrorMessage();
        Assertions.assertTrue(
            actualMessage.contains(expectedMessage),
            "Expected error: \"" + expectedMessage + "\" but got: \"" + actualMessage + "\""
        );
    }


@And("the user clicks finish")
public void clickFinish() {
    checkoutStepTwoPage = new CheckoutStepTwoPage(Hooks.getDriver());
    checkoutStepTwoPage.clickFinish();
}

@Then("the order should be completed successfully")
public void verifyOrderCompleted() {
    checkoutCompletePage = new CheckoutCompletePage(Hooks.getDriver());
    String confirmationMessage = checkoutCompletePage.getConfirmationMessage();
    Assertions.assertTrue(
        confirmationMessage.contains("Thank you for your order"),
        "Expected order confirmation message but got: " + confirmationMessage
    );
}

//checkout the same prices exist 
@Then("the item total should match the cart total")
public void verifyItemTotalMatchesCartTotal() {
    checkoutStepTwoPage = new CheckoutStepTwoPage(Hooks.getDriver());
    double itemTotal = checkoutStepTwoPage.getItemTotal();

    Assertions.assertEquals(
        cartTotalBeforeCheckout, itemTotal, 0.01,
        "Expected item total to match cart total"
    );
}

@Then("the tax should be calculated correctly")
public void verifyTaxCalculation() {
    double itemTotal = checkoutStepTwoPage.getItemTotal();
    double tax = checkoutStepTwoPage.getTax();
    double expectedTax = Math.round(itemTotal * 0.08 * 100.0) / 100.0; // Sauce Demo uses 8% tax

    Assertions.assertEquals(
        expectedTax, tax, 0.01,
        "Expected tax to be 8% of item total"
    );
}

@Then("the final total should equal item total plus tax")
public void verifyFinalTotal() {
    double itemTotal = checkoutStepTwoPage.getItemTotal();
    double tax = checkoutStepTwoPage.getTax();
    double total = checkoutStepTwoPage.getFinalTotal();

    double expectedTotal = Math.round((itemTotal + tax) * 100.0) / 100.0;

    Assertions.assertEquals(
        expectedTotal, total, 0.01,
        "Expected total to equal item total + tax"
    );
}
}
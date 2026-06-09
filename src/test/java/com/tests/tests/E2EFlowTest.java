package com.tests.tests;
import com.tests.pages.CartPage;
import com.tests.pages.CheckoutCompletePage;
import com.tests.pages.CheckoutStepOnePage;
import com.tests.pages.CheckoutStepTwoPage;
import com.tests.pages.InventoryPage;
import com.tests.pages.LoginPage;
import com.tests.pages.LogoutPage;

import io.qameta.allure.Step;

import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class E2EFlowTest  {


@Step("Step 1 — Login as {username}")
    public void step1_login(WebDriver driver, 
                            String username, 
                            String password, 
                            String expectedResult) {
        LoginPage loginPage = new LoginPage(driver);

        // login and for each login test if the
        long startTime = System.currentTimeMillis();
        loginPage.login(username, password);
        long endTime     = System.currentTimeMillis();
        long elapsedTime = endTime - startTime;

        // log response time for all users — useful for performance_glitch comparison
        System.out.println("=== LOGIN RESULT ===");
        System.out.println("User     : " + username);
        System.out.println("Duration : " + elapsedTime + "ms");
        System.out.println("URL after: " + loginPage.getCurrentUrl());

        // --- ASSERT ---
        if (expectedResult.equals("LOCKED")) {

            // if the user logged and url changed then the test fails 
            assertTrue(
                loginPage.isOnLoginPage(),
                "[" + username + "] Expected to stay on login page but was: "
                + loginPage.getCurrentUrl()
            );

            // verify the error message appeared
            assertTrue(
                loginPage.isErrorMessageDisplayed(),
                "[" + username + "] Expected error message to be displayed"
            );
            //verifies the error message contains locked
            assertTrue(
                loginPage.getErrorMessage().toLowerCase().contains("locked"),
                "[" + username + "] Expected error message to contain 'locked' but was: "
                + loginPage.getErrorMessage()
            );

            System.out.println("Error    : " + loginPage.getErrorMessage());

        } else {

            // all other users — should land on inventory page
            assertTrue(
                loginPage.isOnInventoryPage(),
                "[" + username + "] Expected /inventory.html but was: "
                + loginPage.getCurrentUrl()
            );

        }

        System.out.println("Result   : " + (expectedResult.equals("LOCKED") ? "BLOCKED ✓" : "LOGGED IN ✓"));
        System.out.println("====================");
    }




    @Step("Step 2+3 — Sort inventory and add 2 items to cart")
    public double step2_inventory(WebDriver driver, String username) {

        System.out.println("\n→ STEP 2: Sort by Price Low to High");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.sortByPriceLowToHigh();

        // get prices + names after sort
        List<Double> prices = inventoryPage.getProductPrices();
        List<String> names  = inventoryPage.getProductNames();

        // print all products in sorted order
        System.out.println("  Prices after sort:");
        for (int i = 0; i < prices.size(); i++) {
            System.out.println("    [" + i + "] " + names.get(i) + " → $" + prices.get(i));
        }

        // assert prices are in ascending order
        if (!inventoryPage.isPriceSortedLowToHigh(prices)) {
    System.out.println("  BUG DETECTED: sort broken for " + username);
    System.out.println("     Prices: " + prices);
    // don't throw — continue to next steps
} else {
    System.out.println("  Result   : SORTED CORRECTLY ✓");
}

        // ── STEP 3 — ADD 2 CHEAPEST ITEMS ───────────────────────────
        System.out.println("\n→ STEP 3: Add 2 Cheapest Items to Cart");

        System.out.println("  Adding: [0] " + names.get(0) + " → $" + prices.get(0));
        System.out.println("  Adding: [1] " + names.get(1) + " → $" + prices.get(1));

        // calculate expected total — passed to cart step for price verification
        double expectedTotal = prices.get(0) + prices.get(1);
        System.out.println("  Expected item total: $" + String.format("%.2f", expectedTotal));

        inventoryPage.addFirstTwoItemsToCart();

        // verify cart badge = 2
        int cartCount = inventoryPage.getCartBadgeCount();
        assertEquals(2, cartCount,
            "[" + username + "] Cart badge should be 2 after adding 2 items, was: " + cartCount
        );
        System.out.println("  Cart badge : " + cartCount + " ✓");
        System.out.println("  Result     : 2 ITEMS ADDED ✓");

        // navigate to cart — ready for step 4
        inventoryPage.clickCartIcon();
     
        assertTrue(
            inventoryPage.isOnCartPage(),
            "[" + username + "] Expected /cart.html but was: "
            + driver.getCurrentUrl()
        );
        System.out.println("  Cart page  : NAVIGATED ✓");

        // return expectedTotal so CartPage can verify prices
        return expectedTotal;

    }


@Step("Step 4 — Verify cart total")
    //verifying the cart is correctly added the two items with the correct price
    public void step4_cart(WebDriver driver, String username, double expectedTotal) {

    System.out.println("\n→ STEP 4: Verify Cart");

    CartPage cartPage = new CartPage(driver);

    // verify 2 items in cart
    int itemCount = cartPage.getCartItemCount();
    assertEquals(2, itemCount,
        "[" + username + "] Cart should have 2 items, found: " + itemCount
    );
    System.out.println("  Items in cart : " + itemCount + " ✓");

    // calculate cart total and compare to expectedTotal from step 2
    double cartTotal = cartPage.calculateCartTotal();
    System.out.println("  Cart total    : $" + String.format("%.2f", cartTotal));
    System.out.println("  Expected total: $" + String.format("%.2f", expectedTotal));

    if (cartTotal == expectedTotal) {
        System.out.println("  Price match   : PASS ✓");
    } else {
        System.out.println("  Price match   : FAIL ✗ [BUG] "
            + username + " cart=$" + cartTotal
            + " expected=$" + expectedTotal);
    }

    // proceed to checkout
    cartPage.clickCheckout();
    assertTrue(
            cartPage.isOnCheckoutStepOne(),
            "[" + username + "] Expected checkout-step-one but was: "
            + driver.getCurrentUrl()
        );
        System.out.println("  Result        : CHECKOUT PAGE REACHED ✓");
}

//checkout one where we enter a username a and then submit
@Step("Step 5 — Fill checkout form")
public boolean step5_checkoutStepOne(WebDriver driver, String username) {

    System.out.println("\n→ STEP 5: Fill Checkout Form");

    CheckoutStepOnePage checkoutStepOne = new CheckoutStepOnePage(driver);

    // fill the 3 fields
    checkoutStepOne.fillFirstName("John");
    checkoutStepOne.fillLastName("Doe");
    checkoutStepOne.fillZipCode("12345");

    System.out.println("  First Name : John ✓");
    System.out.println("  Last Name  : Doe ✓");
    System.out.println("  Zip Code   : 12345 ✓");
    try {
    Thread.sleep(1000); // 1 second
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
    // click continue
    checkoutStepOne.clickContinue();
    try {
    Thread.sleep(1000); // 1 second
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
    // verify navigation to step two
    if (!checkoutStepOne.isOnCheckoutStepTwo()) {
        // soft — known bug for error_user (last name field broken)
        System.out.println("  Result     : FAIL ✗ [BUG] "
            + username + " form submit blocked");
        return false; // signals AppTest to stop this user
    }

    System.out.println("  Result     : FORM SUBMITTED ✓");
    return true;
}



// the step2 checkout  that the total and tax are calculated correctly
@Step("Step 6 — Verify order summary")
public Boolean step6_checkoutStepTwo(WebDriver driver, String username, double expectedTotal) {

        System.out.println("\n→ STEP 6: Verify Order Summary");

        CheckoutStepTwoPage checkoutStepTwo = new CheckoutStepTwoPage(driver);

        // ── 1. verify item total matches expectedTotal from Step 2 ────────
        double itemTotal = checkoutStepTwo.getItemTotal();
        System.out.println("  Item total : $" + String.format("%.2f", itemTotal));
        System.out.println("  Expected   : $" + String.format("%.2f", expectedTotal));

        if (itemTotal == expectedTotal) {
            System.out.println("  Item total : PASS ✓");
        } else {
            // soft — visual_user will fail here (fake prices vs real prices)
            System.out.println("  Item total : FAIL ✗ [BUG] "
                + username + " got=$" + itemTotal
                + " expected=$" + expectedTotal);
        }

        // ── 2. verify tax = itemTotal × 8% ───────────────────────────────
        double actualTax   = checkoutStepTwo.getTax();
        double expectedTax = Math.round(itemTotal * 0.08 * 100.0) / 100.0;
        System.out.println("  Tax        : $" + String.format("%.2f", actualTax));

        if (actualTax == expectedTax) {
            System.out.println("  Tax        : PASS ✓");
        } else {
            System.out.println("  Tax        : FAIL ✗ [BUG] "
                + username + " got=$" + actualTax
                + " expected=$" + expectedTax);
        }

        // ── 3. verify finalTotal = itemTotal + tax ────────────────────────
        double actualFinal   = checkoutStepTwo.getFinalTotal();
        double expectedFinal = Math.round((itemTotal + actualTax) * 100.0) / 100.0;
        System.out.println("  Final total: $" + String.format("%.2f", actualFinal));

        if (actualFinal == expectedFinal) {
            System.out.println("  Final total: PASS ✓");
        } else {
            System.out.println("  Final total: FAIL ✗ [BUG] "
                + username + " got=$" + actualFinal
                + " expected=$" + expectedFinal);
        }

        // ── 4. click finish → order confirmed ────────────────────────────
        checkoutStepTwo.clickFinish();
        try {
        Thread.sleep(1000); // 1 second
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
        if (!checkoutStepTwo.isOnCheckoutComplete()) {
    System.out.println("  Result     : FAIL ✗ [BUG] "
        + username + " finish button broken, stuck on: "
        + driver.getCurrentUrl());
    return false;
}
System.out.println("  Result     : ORDER FINISHED ✓");
return true;

    }
    
    @Step("Step 8 — Verify order complete")
     public void step8_checkoutComplete(WebDriver driver, String username) {
 
        System.out.println("\n→ STEP 8: Verify Order Complete");
 
        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
 
        // verify confirmation message
        String message = completePage.getConfirmationMessage();
        System.out.println("  Message    : " + message);
 
        assertTrue(
            message.contains("Thank you for your order"),
            "[" + username + "] Expected thank you message but got: " + message
        );
        System.out.println("  Confirm msg: PASS ✓");
 
        // click back home
        completePage.clickBackHome();
 
        // verify back on inventory
        assertTrue(
            completePage.isOnInventoryPage(),
            "[" + username + "] Expected /inventory.html but was: "
            + driver.getCurrentUrl()
        );
        System.out.println("  Navigation : BACK ON INVENTORY ✓");
 
        try {
    Thread.sleep(1000); // 1 second
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
        }
        // verify cart is empty
        assertTrue(
            completePage.isCartEmpty(),
            "[" + username + "] Expected cart to be empty after order"
        );
        System.out.println("  Cart       : EMPTY ✓");
        System.out.println("  Result     : ORDER COMPLETE ✓");
    }


    //test the logout works and the session is deleted
    @Step("Step 9+10 — Logout and back button blocked")
    public void step9_logout(WebDriver driver, String username) {
 
        System.out.println("\n→ STEP 9: Logout");
 
        LogoutPage logoutPage = new LogoutPage(driver);
 
        // open burger menu
        logoutPage.clickBurgerMenu();
        System.out.println("  Burger menu: OPENED ✓");
        
        try {
    Thread.sleep(1000); // 1 second
        } catch (InterruptedException e) {
    Thread.currentThread().interrupt();
        }
        // click logout
        logoutPage.clickLogout();
        try {
    Thread.sleep(1000); // 1 second
        } catch (InterruptedException e) {
    Thread.currentThread().interrupt();
        }
        // verify back on login page
        assertTrue(
            logoutPage.isOnLoginPage(),
            "[" + username + "] Expected login page after logout but was: "
            + driver.getCurrentUrl()
        );
        System.out.println("  Logout     : BACK ON LOGIN PAGE ✓");
 
        // verify login button is visible (session fully cleared)
        assertTrue(
            logoutPage.isLoginButtonVisible(),
            "[" + username + "] Expected login button to be visible after logout"
        );
        System.out.println("  Session    : CLEARED ✓");
        System.out.println("  Result     : LOGOUT SUCCESS ✓");
 
        // ── STEP 10 — Back button blocked ───────────────────────────
        System.out.println("\n→ STEP 10: Back Button Blocked");
 
        logoutPage.pressBackButton();
 
        // verify browser back did NOT navigate to inventory
        assertTrue(
            logoutPage.isOnLoginPage(),
            "[" + username + "] SECURITY BUG: back button returned to app after logout! URL: "
            + driver.getCurrentUrl()
        );
        System.out.println("  Back button: BLOCKED ✓");
        System.out.println("  Result     : SESSION SECURE ✓");
    }


}
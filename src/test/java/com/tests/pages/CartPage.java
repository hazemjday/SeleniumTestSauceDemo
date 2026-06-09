package com.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // --- LOCATORS ---
    private final By cartItems       = By.className("cart_item");
    private final By itemPrices      = By.className("inventory_item_price");
    private final By checkoutButton  = By.id("checkout");
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    // returns number of items in cart
    public int getCartItemCount() {
        List<WebElement> items = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItems)
        );
        return items.size();
    }

    // --- RESPONSIBILITY 2 ---
    // calculates total of all items in cart
    public double calculateCartTotal() {
        List<WebElement> prices = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(itemPrices)
        );

        double total = 0.0;
        for (WebElement price : prices) {
            String priceText = price.getText().replace("$", "").trim();
            total += Double.parseDouble(priceText);
        }
        return total;
    }


    // clicks checkout button → goes to checkout step 1
    public void clickCheckout() {
        wait.until(
            ExpectedConditions.elementToBeClickable(checkoutButton)
        ).click();
    }


//verifies its in the checkout page 
public boolean isOnCheckoutStepOne() {
    return driver.getCurrentUrl().contains("checkout-step-one");
}


}
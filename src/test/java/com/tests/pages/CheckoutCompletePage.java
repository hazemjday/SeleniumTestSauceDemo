package com.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompletePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // --- LOCATORS ---
    private final By confirmationHeader = By.className("complete-header");
    private final By backHomeBtn        = By.id("back-to-products");
    private final By cartBadge          = By.className("shopping_cart_badge");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // verify that the validation message exist
    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationHeader))
                .getText()
                .trim();
    }

    // navigates back to inventory page
    public void clickBackHome() {
        wait.until(ExpectedConditions.elementToBeClickable(backHomeBtn))
            .click();
    }

    // returns true if back on inventory page
    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    // returns true if cart badge is gone (cart is empty after order)
    public boolean isCartEmpty() {
        return driver.findElements(cartBadge).isEmpty();
    }
}
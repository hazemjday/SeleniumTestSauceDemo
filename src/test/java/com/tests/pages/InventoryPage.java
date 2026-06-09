package com.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // --- LOCATORS ---
    private final By sortDropdown      = By.className("product_sort_container");
    private final By productPrices     = By.className("inventory_item_price");
    private final By productNames      = By.className("inventory_item_name");
    private final By addToCartButtons  = By.cssSelector("button.btn_inventory");
    private final By cartBadge         = By.className("shopping_cart_badge");
    private final By cartIcon          = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


// click on the sort value  
//the error_user has an alert we are going to handled after 
    public void sortByPriceLowToHigh() {
    WebElement dropdown = wait.until(
        ExpectedConditions.elementToBeClickable(sortDropdown)
    );
    Select select = new Select(dropdown);
    select.selectByValue("lohi");

    // handle alert popup that error_user triggers
    try {
        org.openqa.selenium.Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("  ⚠ ALERT DETECTED: " + alertText);
        alert.dismiss(); // close the alert
    } catch (org.openqa.selenium.NoAlertPresentException e) {
        // no alert — normal behavior for other users
    }
}

    // return the list of pricex
    public List<Double> getProductPrices() {
        List<WebElement> priceElements = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(productPrices)
        );
        List<Double> prices = new ArrayList<>();
        for (WebElement el : priceElements) {
            String priceText = el.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    // returns product names in current order
    public List<String> getProductNames() {
        List<WebElement> nameElements = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames)
        );

        List<String> names = new ArrayList<>();
        for (WebElement el : nameElements) {
            names.add(el.getText());
        }
        return names;
    }

    // --- STEP 3 — ADD TO CART ---

    // adds the first 2 items (cheapest after sort) find elements because 
    //the page already loaded 
    public void addFirstTwoItemsToCart() {
        List<WebElement> buttons = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(addToCartButtons)
        );
        buttons.get(0).click();
        buttons = driver.findElements(addToCartButtons);
        buttons.get(1).click();
    }

    // returns cart badge number
    public int getCartBadgeCount() {
        try {
            WebElement badge = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartBadge)
            );
            return Integer.parseInt(badge.getText());
        } catch (Exception e) {
            return 0; // badge not visible = cart empty
        }
    }

    // navigates to cart page
    public void clickCartIcon() {
        wait.until(
            ExpectedConditions.elementToBeClickable(cartIcon)
        ).click();
    }

    // verifies prices are in ascending order
    // returns true if sorted correctly
    public boolean isPriceSortedLowToHigh(List<Double> prices) {
        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) > prices.get(i + 1)) {
                return false; // found a price higher than next → not sorted
            }
        }
        return true;
    }


        // verifies we are on cart page
    public boolean isOnCartPage() {
        return driver.getCurrentUrl().contains("/cart.html");
    }
}

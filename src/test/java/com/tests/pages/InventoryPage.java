package com.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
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
    private final By burgerMenuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");



    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //check if there is items in the badge
public boolean isCartBadgeDisplayed() {
    List<WebElement> badge = driver.findElements(cartBadge);
    return !badge.isEmpty();
}

//get all the buttons in a list by className then use them 
public void addFirstNItemsToCart(int count) {
    List<WebElement> buttons = driver.findElements(addToCartButtons);
    for (int i = 0; i < count && i < buttons.size(); i++) {
        buttons.get(i).click();
    }
}

//verify that the correct number appears in the cart
public int getCartBadgeCount() {
    if (!isCartBadgeDisplayed()) {
        return 0;
    }
    return Integer.parseInt(driver.findElement(cartBadge).getText());
}


public void addItemToCartByName(String itemName) {
    List<WebElement> names = driver.findElements(productNames);
    List<WebElement> buttons = driver.findElements(addToCartButtons);

    for (int i = 0; i < names.size(); i++) {
        if (names.get(i).getText().equalsIgnoreCase(itemName)) {
            buttons.get(i).click();
            return;
        }
    }
    throw new RuntimeException("Item not found: " + itemName);
}

//the remove button is the same the addbuttob
public void removeItemFromCartByName(String itemName) {
    List<WebElement> names = driver.findElements(productNames);
    List<WebElement> buttons = driver.findElements(addToCartButtons);

    for (int i = 0; i < names.size(); i++) {
        if (names.get(i).getText().equalsIgnoreCase(itemName)) {
            buttons.get(i).click(); // same button, now reads "Remove"
            return;
        }
    }
    throw new RuntimeException("Item not found in cart: " + itemName);
}


public void clickCartIcon() {
    driver.findElement(cartIcon).click();
}

public void clickLogout() {
    driver.findElement(burgerMenuButton).click();
    wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
}


}

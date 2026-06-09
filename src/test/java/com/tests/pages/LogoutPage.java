package com.tests.pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.time.Duration;
 
public class LogoutPage {
 
    private WebDriver driver;
    private WebDriverWait wait;
 
    // --- LOCATORS ---
    private final By burgerMenu  = By.id("react-burger-menu-btn");
    private final By logoutLink  = By.id("logout_sidebar_link");
    private final By loginBtn    = By.id("login-button");
 
    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
 
    // opens the burger menu
    public void clickBurgerMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenu))
            .click();
    }
 
    // clicks logout link inside burger menu
    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink))
            .click();
    }
 
    // returns true if we are back on login page
    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().equals("https://www.saucedemo.com/");
    }
 
    // returns true if login button is visible (session cleared)
    public boolean isLoginButtonVisible() {
        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginBtn)
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
 
    // presses browser back button
    public void pressBackButton() {
        driver.navigate().back();
    }
 
}
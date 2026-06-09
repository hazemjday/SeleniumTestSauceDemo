package com.tests.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // these are the paths in the ui i need to check
    private final By usernameField   = By.id("user-name");
    private final By passwordField   = By.id("password");
    private final By loginButton     = By.id("login-button");
    private final By errorMessage    = By.cssSelector("[data-test='error']");

    // constructor — receives driver from test class
     //configure a wait to assert the default 
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- ACTIONS ---
// insert username in the field starting from its id 
    public void enterUsername(String username) {
        WebElement field = wait.until(
            ExpectedConditions.visibilityOfElementLocated(usernameField)
        );
        field.clear();
        field.sendKeys(username);
    }

    //insert password in the field starting from its id 
    public void enterPassword(String password) {
        WebElement field = wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordField)
        );
        field.clear();
        field.sendKeys(password);
    }

    //click on the login
    public void clickLogin() {
        wait.until(
            ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    // convenience method — does all 3 actions in one call
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // Get the url
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

  //  display the error message 
    public String getErrorMessage() {
        try {
            WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
            );
            return error.getText();
        } catch (Exception e) {
            return ""; // no error message found
        }
    }

    // verify error message 
    public boolean isErrorMessageDisplayed() {
        try {
            return driver.findElement(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // verify the path is correct 
    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("/inventory.html");
    }


    // hhh this is the login its static currenturl smart move
    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().equals("https://www.saucedemo.com/")
            || driver.getCurrentUrl().equals("https://www.saucedemo.com");
    }
}

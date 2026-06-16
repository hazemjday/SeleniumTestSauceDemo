package com.tests.pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.time.Duration;
 
public class CheckoutStepOnePage {
 
    private WebDriver driver;
    private WebDriverWait wait;
 
    // --- LOCATORS ---
    private final By firstNameField = By.id("first-name");
    private final By lastNameField  = By.id("last-name");
    private final By zipCodeField   = By.id("postal-code");
    private final By continueBtn    = By.id("continue");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");
    //constructor for the driver and the wait duration to get items by ids
    public CheckoutStepOnePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
 
    // types into first name field
    public void fillFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField))
            .sendKeys(firstName);
    }
 
    // types into last name field
    public void fillLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField))
            .sendKeys(lastName);
    }
 
    // types into zip code field
    public void fillZipCode(String zipCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipCodeField))
            .sendKeys(zipCode);
    }
 
    // clicks Continue → navigates to CheckoutStepTwoPage
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn))
            .click();
    }
 
    // returns true if we are on checkout step two after submitting
    public boolean isOnCheckoutStepTwo() {
        return driver.getCurrentUrl().contains("checkout-step-two");
    }

    public String getErrorMessage() {
    return driver.findElement(errorMessage).getText();
    }


}
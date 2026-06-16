package com.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutStepTwoPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // --- LOCATORS ---
    private final By itemTotalLabel  = By.className("summary_subtotal_label");
    private final By taxLabel        = By.className("summary_tax_label");
    private final By finalTotalLabel = By.className("summary_total_label");
    private final By finishBtn       = By.id("finish");

    public CheckoutStepTwoPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // reads Item total convrt it into double
    public double getItemTotal() {
        String raw = wait.until(ExpectedConditions.visibilityOfElementLocated(itemTotalLabel))
                        .getText()
                        .replace("Item total: $", "")
                        .trim();
        return Double.parseDouble(raw);
    }



    // get the tax and convert it into double
    public double getTax() {
        String raw = wait.until(ExpectedConditions.visibilityOfElementLocated(taxLabel))
                        .getText()
                        .replace("Tax: $", "")
                        .trim();
        return Double.parseDouble(raw);
    }

    // get the final total and convert it into double
    public double getFinalTotal() {
        String raw = wait.until(ExpectedConditions.visibilityOfElementLocated(finalTotalLabel))
                        .getText()
                        .replace("Total: $", "")
                        .trim();
        return Double.parseDouble(raw);
    }

    // clicks Finish → navigates to CheckoutCompletePage
    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn))
            .click();
    }

    // returns true if we are on checkout complete page
    public boolean isOnCheckoutComplete() {
        return driver.getCurrentUrl().contains("checkout-complete");
    }


}
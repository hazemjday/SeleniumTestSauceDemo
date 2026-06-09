package com.tests.base;

import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


//this is used to integrate the chromedriver for the workflow 
public class BaseTest {

    // shared driver instance — accessible to all test classes that extend this
    protected WebDriver driver;

    // base URL of te page to test
    protected static final String BASE_URL = "https://www.saucedemo.com";

    @BeforeEach
public void setUp() {
    ChromeOptions options = new ChromeOptions();
    
    // disable password breach detection popup
    options.addArguments("--disable-notifications");
    options.addArguments("--disable-save-password-bubble");
    options.setExperimentalOption("prefs", 
        Map.of(
            "credentials_enable_service", false,
            "profile.password_manager_enabled", false,
            "profile.password_manager_leak_detection", false
        )
    );

    options.addArguments("--start-maximized");

    driver = new ChromeDriver(options);
    driver.get(BASE_URL);
}

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

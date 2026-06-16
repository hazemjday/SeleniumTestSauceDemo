package com.tests.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

//hooks is to setup the driver for the cucumber because it does not support estend
public class Hooks {

    private static WebDriver driver;

    @Before
public static void setUp() {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--disable-save-password-bubble");
    
    // NEW — disable password breach/leak warnings
    Map<String, Object> prefs = new HashMap<>();
    prefs.put("credentials_enable_service", false);
    prefs.put("profile.password_manager_enabled", false);
    prefs.put("profile.password_manager_leak_detection", false);
    options.setExperimentalOption("prefs", prefs);

    driver = new ChromeDriver(options);
    driver.manage().window().maximize();
}

    @After
    public static void tearDown() {
        if (driver != null) driver.quit();
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
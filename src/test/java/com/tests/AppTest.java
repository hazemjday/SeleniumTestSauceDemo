package com.tests;

import com.tests.base.BaseTest;
import com.tests.tests.E2EFlowTest;

import io.qameta.allure.Description;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

@Epic("Swag Labs E2E Testing")
@Feature("Full Purchase Flow")
public class AppTest extends BaseTest {
    private E2EFlowTest e2eFlow = new E2EFlowTest();

    @ParameterizedTest(name = "E2E Flow [{index}] — {0}")
    @MethodSource("com.tests.data.UserDataProvider#allUsers")
    @Description("Full E2E flow: login → sort → cart → checkout → order → logout")
    public void fullE2EFlow(String username, 
                            String password, 
                            String expectedResult) {
        e2eFlow.step1_login(driver, username, password, expectedResult);
        if (expectedResult.equals("LOCKED")) {
            return;
        }
        double expectedTotal = e2eFlow.step2_inventory(driver, username);
        e2eFlow.step4_cart(driver, username, expectedTotal);
        boolean canContinue = e2eFlow.step5_checkoutStepOne(driver, username); // ← new
        if (!canContinue) return;
        boolean orderComplete = e2eFlow.step6_checkoutStepTwo(driver, username, expectedTotal);
        if (!orderComplete) return;
        e2eFlow.step8_checkoutComplete(driver, username);
        e2eFlow.step9_logout(driver, username);
    }

    
}

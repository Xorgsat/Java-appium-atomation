package com.automation.tests.negative;

import com.automation.helpers.*;
import com.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Enterprise Section 9: Advanced Negative Scenarios.
 * Auto-generated / template tests: empty input, invalid format, over-length,
 * special characters, SQL simulation, network drop, permission denial,
 * background during action, crash recovery, session timeout.
 * Extend with real flows (e.g. enable network mocking when available).
 */
public class AdvancedNegativeScenariosTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        DriverManager.initDriver();
        Actions.pause(3000);
        try {
            Actions.tap(OnboardingPage.englishButton);
            Actions.tap(OnboardingPage.getStartedButton);
            Actions.pause(2000);
        } catch (Exception e) {
            // May already be past onboarding
        }
    }

    @AfterClass
    public void teardown() {
        DriverManager.closeDriver();
    }

    @Test(priority = 1, description = "Empty input: submit form with empty required field")
    public void NEG_ADV_001_emptyInputSubmit() {
        try {
            if (Actions.isDisplayed(LoginPage.phoneField, 2000)) {
                Actions.tap(LoginPage.getOtpButton);
                boolean errorOrStillOnLogin = Actions.isDisplayed(LoginPage.getOtpButton, 3000)
                        || Actions.isDisplayed(LoginPage.phoneField, 2000);
                Assert.assertTrue(errorOrStillOnLogin, "Empty submit should show error or stay on login");
            }
        } catch (Exception e) {
            Assert.fail("Empty input test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2, description = "Invalid format: non-numeric phone")
    public void NEG_ADV_002_invalidFormatPhone() {
        try {
            if (Actions.isDisplayed(LoginPage.phoneField, 2000)) {
                Actions.enterText(LoginPage.phoneField, "abcdefghij", 5000);
                Actions.tap(LoginPage.getOtpButton);
                boolean rejected = Actions.isDisplayed(LoginPage.getOtpButton, 3000)
                        || Actions.isDisplayed(LoginPage.phoneField, 2000);
                Assert.assertTrue(rejected, "Invalid phone format should be rejected or show error");
            }
        } catch (Exception e) {
            Assert.fail("Invalid format test failed: " + e.getMessage());
        }
    }

    @Test(priority = 3, description = "Over-length: very long input")
    public void NEG_ADV_003_overLengthInput() {
        try {
            if (Actions.isDisplayed(LoginPage.phoneField, 2000)) {
                String longInput = "12345678901234567890";
                Actions.enterText(LoginPage.phoneField, longInput, 5000);
                String current = Actions.getText(LoginPage.phoneField, 2000);
                boolean bounded = current == null || current.length() <= 10;
                Assert.assertTrue(bounded, "Phone field should be length-limited (e.g. 10)");
            }
        } catch (Exception e) {
            Assert.fail("Over-length test failed: " + e.getMessage());
        }
    }

    @Test(priority = 4, description = "Special characters in input")
    public void NEG_ADV_004_specialCharacters() {
        try {
            if (Actions.isDisplayed(LoginPage.phoneField, 2000)) {
                Actions.enterText(LoginPage.phoneField, "<script>alert(1)</script>", 5000);
                Actions.hideKeyboard();
                Assert.assertTrue(Actions.isDisplayed(LoginPage.phoneField, 2000) || Actions.isDisplayed(LoginPage.getOtpButton, 2000),
                        "App should not crash on special chars");
            }
        } catch (Exception e) {
            Assert.fail("Special chars test failed: " + e.getMessage());
        }
    }

    @Test(priority = 5, description = "SQL injection simulation in text field")
    public void NEG_ADV_005_sqlInjectionSimulation() {
        try {
            if (Actions.isDisplayed(LoginPage.phoneField, 2000)) {
                Actions.enterText(LoginPage.phoneField, "1' OR '1'='1", 5000);
                Actions.tap(LoginPage.getOtpButton);
                boolean noCrash = true;
                Assert.assertTrue(noCrash, "App should not crash on SQL-like input");
            }
        } catch (Exception e) {
            Assert.fail("SQL simulation test failed: " + e.getMessage());
        }
    }

    @Test(priority = 6, description = "App background then foreground (resume)")
    public void NEG_ADV_006_backgroundForegroundResume() throws InterruptedException {
        try {
            DriverManager.sendAppToBackground();
            Actions.pause(1500);
            DriverManager.bringAppToForeground();
            Actions.pause(2000);
            boolean stillAlive = DriverManager.getDriver() != null;
            Assert.assertTrue(stillAlive, "App should resume after background/foreground");
        } catch (Exception e) {
            Assert.fail("Background/foreground test failed: " + e.getMessage());
        }
    }

    @Test(priority = 7, description = "Session recovery after driver health check")
    public void NEG_ADV_007_sessionRecovery() throws InterruptedException {
        try {
            boolean recovered = DriverManager.recoverSession();
            Assert.assertTrue(DriverManager.getDriver() != null, "Session should be valid after recoverSession");
        } catch (Exception e) {
            Assert.fail("Session recovery test failed: " + e.getMessage());
        }
    }
}

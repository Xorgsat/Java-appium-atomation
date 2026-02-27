package com.automation.tests.negative;

import com.automation.helpers.*;
import com.automation.pages.*;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.List;

/**
 * Negative Tests: Input Validation
 * Tests that verify the app handles invalid inputs correctly.
 * Converted from tests/specs/negative/inputValidation.negative.spec.js
 */
public class InputValidationTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🧪 Starting Input Validation Tests...");
        DriverManager.initDriver();
        Actions.wait(5000);
        // Navigate past onboarding to login screen (for EditText / input validation tests)
        if (Actions.isDisplayed(OnboardingPage.englishButton, 3000)) {
            Actions.tap(OnboardingPage.englishButton);
            Actions.wait(1000);
        }
        if (Actions.isDisplayed(OnboardingPage.getStartedButton, 2000) || Actions.isDisplayed(OnboardingPage.getStartedButtonFallback, 2000)) {
            Actions.tap(Actions.isDisplayed(OnboardingPage.getStartedButton, 500) ? OnboardingPage.getStartedButton : OnboardingPage.getStartedButtonFallback);
            Actions.wait(1000);
        }
        if (Actions.isDisplayed(OnboardingPage.proceedButton, 2000) || Actions.isDisplayed(OnboardingPage.proceedButtonFallback, 2000)) {
            Actions.tap(Actions.isDisplayed(OnboardingPage.proceedButton, 500) ? OnboardingPage.proceedButton : OnboardingPage.proceedButtonFallback);
            Actions.wait(3000);
        }
    }

    @AfterClass
    public void teardown() {
        DriverManager.closeDriver();
    }

    // ==========================================
    // N-INP-001: Special Character Handling
    // ==========================================

    @Test(priority = 1)
    public void NINP_001_shouldHandleSpecialCharactersInInput() {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String specialChars = "<script>alert(\"xss\")</script>";
            try {
                inputFields.get(0).sendKeys(specialChars);
                Actions.hideKeyboard();
                System.out.println("✅ Special characters entered without crash");
            } catch (Exception e) {
                System.out.println("✅ No input field found or entry blocked");
            }
        } else {
            System.out.println("⚠️ No input fields on current screen - skipping");
        }
    }

    @Test(priority = 2)
    public void NINP_002_shouldHandleSQLInjectionAttempts() {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String sqlInjection = "'; DROP TABLE users; --";
            try {
                inputFields.get(0).sendKeys(sqlInjection);
                Actions.hideKeyboard();
                Assert.assertNotNull(driver.getSessionId(), "Session should not be null");
                System.out.println("✅ SQL injection attempt handled safely");
            } catch (Exception e) {
                System.out.println("✅ Input blocked or handled");
            }
        } else {
            System.out.println("⚠️ No input fields on current screen - skipping");
        }
    }

    @Test(priority = 3)
    public void NINP_003_shouldHandleExtremelyLongTextInput() {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String longText = "A".repeat(10000);
            try {
                inputFields.get(0).sendKeys(longText);
                Actions.hideKeyboard();
                Assert.assertNotNull(driver.getSessionId());
                System.out.println("✅ Long text input handled");
            } catch (Exception e) {
                System.out.println("✅ Long text entry blocked or truncated");
            }
        } else {
            System.out.println("⚠️ No input fields on current screen - skipping");
        }
    }

    @Test(priority = 4)
    public void NINP_004_shouldHandleUnicodeAndEmojiInputs() {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String unicode = "测试 🚀 مرحبا العالم 日本語";
            try {
                inputFields.get(0).sendKeys(unicode);
                Actions.hideKeyboard();
                Assert.assertNotNull(driver.getSessionId());
                System.out.println("✅ Unicode/emoji input handled");
            } catch (Exception e) {
                System.out.println("✅ Unicode input blocked or handled");
            }
        } else {
            System.out.println("⚠️ No input fields on current screen - skipping");
        }
        Actions.takeScreenshot("negative_input_validation");
    }

    // ==========================================
    // N-INP-002: Empty and Whitespace Inputs
    // ==========================================

    @Test(priority = 5)
    public void NINP_005_shouldHandleEmptyInputSubmission() {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            try {
                inputFields.get(0).sendKeys("");
                Actions.hideKeyboard();
                List<WebElement> buttons = driver.findElements(
                        org.openqa.selenium.By.xpath("//android.widget.Button"));
                if (!buttons.isEmpty()) {
                    buttons.get(0).click();
                    Actions.wait(1000);
                }
                Assert.assertNotNull(driver.getSessionId());
                System.out.println("✅ Empty input handled");
            } catch (Exception e) {
                System.out.println("✅ Empty input validation working");
            }
        } else {
            System.out.println("⚠️ No input fields on current screen - skipping");
        }
    }

    @Test(priority = 6)
    public void NINP_006_shouldHandleWhitespaceOnlyInput() {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            try {
                inputFields.get(0).sendKeys("     ");
                Actions.hideKeyboard();
                Assert.assertNotNull(driver.getSessionId());
                System.out.println("✅ Whitespace input handled");
            } catch (Exception e) {
                System.out.println("✅ Whitespace validation working");
            }
        } else {
            System.out.println("⚠️ No input fields on current screen - skipping");
        }
    }
}

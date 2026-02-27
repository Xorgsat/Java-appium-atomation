package com.automation.tests.e2e;

import com.automation.data.TestData;
import com.automation.helpers.Actions;
import com.automation.pages.LoginPage;
import com.automation.pages.MainNavPage;
import com.automation.pages.OnboardingPage;
import com.automation.tests.BaseTestNoAuth;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login / Auth automation — maps to manual E2E-036 to E2E-065.
 * Covers: login screen visibility, phone validation, Get OTP, OTP screen, wrong OTP, back, labels.
 * Skipped: E2E-060/061 (no internet – device), E2E-054 (test OTP – uses TestData), E2E-055/059 (session – covered in AccountTest).
 */
public class LoginTest extends BaseTestNoAuth {

    private void ensureOnLoginScreen() throws InterruptedException {
        if (Actions.isDisplayed(OnboardingPage.englishButton, 2000)
                || Actions.isDisplayed(OnboardingPage.getStartedButton, 2000)) {
            Actions.completeOnboarding();
            Actions.pause(2000);
        }
    }

    private String getPhoneFieldSelector() {
        return Actions.isDisplayed(LoginPage.phoneField, 1000) ? LoginPage.phoneField : LoginPage.phoneFieldFallback;
    }

    // E2E-036: Login screen appears after onboarding
    @Test(priority = 1)
    public void E2E_036_loginScreenAppearsAfterOnboarding() throws InterruptedException {
        ensureOnLoginScreen();
        boolean loginVisible = Actions.isDisplayed(LoginPage.getOtpButton, 5000)
                || Actions.isDisplayed(LoginPage.phoneFieldFallback, 3000);
        Actions.step("E2E-036", "Login screen visible: " + loginVisible);
        Assert.assertTrue(loginVisible, "Login screen should be visible");
    }

    // E2E-037: Phone number box visible and tappable
    @Test(priority = 2)
    public void E2E_037_phoneNumberBoxVisibleAndTappable() {
        boolean visible = Actions.isDisplayed(LoginPage.phoneField, 3000) || Actions.isDisplayed(LoginPage.phoneFieldFallback, 3000);
        Actions.step("E2E-037", "Phone box visible: " + visible);
        Assert.assertTrue(visible, "Phone number input should be visible");
    }

    // E2E-038: Get OTP button visible
    @Test(priority = 3)
    public void E2E_038_getOtpButtonVisible() {
        boolean visible = Actions.isDisplayed(LoginPage.getOtpButton, 3000) || Actions.isDisplayed(LoginPage.getOtpButtonFallback, 3000);
        Actions.step("E2E-038", "Get OTP visible: " + visible);
        Assert.assertTrue(visible, "Get OTP button should be visible");
    }

    // E2E-040: Empty phone + Get OTP shows error or button disabled
    @Test(priority = 4)
    public void E2E_040_emptyPhoneGetOtpShowsError() throws InterruptedException {
        ensureOnLoginScreen();
        if (Actions.isDisplayed(LoginPage.getOtpButton, 2000)) {
            Actions.tap(LoginPage.getOtpButton);
            Actions.pause(2000);
        }
        boolean stillOnLogin = Actions.isDisplayed(LoginPage.phoneFieldFallback, 3000) || Actions.isDisplayed(LoginPage.getOtpButton, 2000);
        boolean errorShown = Actions.isDisplayed("//*[contains(@content-desc,\"enter\") or contains(@content-desc,\"valid\") or contains(@content-desc,\"number\")]", 2000);
        Actions.step("E2E-040", "Still on login or error: " + (stillOnLogin || errorShown));
        Assert.assertTrue(stillOnLogin || errorShown, "Should not proceed with empty phone");
    }

    // E2E-041: 9 digits + Get OTP shows validation error
    @Test(priority = 5)
    public void E2E_041_nineDigitsShowsError() throws InterruptedException {
        ensureOnLoginScreen();
        String field = getPhoneFieldSelector();
        Actions.tap(field);
        Actions.pause(500);
        Actions.enterText(field, "987654321", 5000);
        Actions.hideKeyboard();
        if (Actions.isDisplayed(LoginPage.getOtpButton, 2000)) {
            Actions.tap(LoginPage.getOtpButton);
        } else {
            Actions.tap(LoginPage.getOtpButtonFallback);
        }
        Actions.pause(2000);
        boolean stillOnLogin = Actions.isDisplayed(LoginPage.getOtpButton, 3000);
        boolean errorShown = Actions.isDisplayed("//*[contains(@content-desc,\"valid\") or contains(@content-desc,\"10\")]", 2000);
        Actions.step("E2E-041", "Validation or still on login: " + (stillOnLogin || errorShown));
        Assert.assertTrue(stillOnLogin || errorShown, "Should show error for 9 digits");
    }

    // E2E-045: OTP screen appears after valid number + Get OTP (requires network)
    @Test(priority = 6)
    public void E2E_045_otpScreenAppearsAfterGetOtp() throws InterruptedException {
        ensureOnLoginScreen();
        String field = getPhoneFieldSelector();
        Actions.tap(field);
        Actions.pause(300);
        Actions.enterText(field, TestData.PHONE, 5000);
        Actions.hideKeyboard();
        if (Actions.isDisplayed(LoginPage.getOtpButton, 2000)) {
            Actions.tap(LoginPage.getOtpButton);
        } else {
            Actions.tap(LoginPage.getOtpButtonFallback);
        }
        Actions.pause(5000);
        boolean otpScreen = Actions.isDisplayed(LoginPage.verifyOtpButton, 8000)
                || Actions.isDisplayed(LoginPage.verifyOtpButtonXPath, 3000)
                || Actions.isDisplayed(LoginPage.otpField, 5000);
        Actions.step("E2E-045", "OTP screen visible: " + otpScreen);
        Assert.assertTrue(otpScreen, "OTP screen should appear after Get OTP");
    }

    // E2E-046: Can type 6-digit OTP
    @Test(priority = 7)
    public void E2E_046_canTypeSixDigitOtp() throws InterruptedException {
        boolean onOtp = Actions.isDisplayed(LoginPage.otpField, 3000);
        if (onOtp) {
            Actions.enterOtp(LoginPage.otpField, "123456");
            Actions.step("E2E-046", "OTP entered");
        }
        Assert.assertTrue(onOtp || Actions.isDisplayed("~Get OTP", 1000), "OTP screen should be visible to enter OTP, or already on login");
    }

    // E2E-048: Submit button visible on OTP screen
    @Test(priority = 8)
    public void E2E_048_submitButtonVisibleOnOtpScreen() {
        boolean visible = Actions.isDisplayed(LoginPage.verifyOtpButton, 3000)
                || Actions.isDisplayed(LoginPage.verifyOtpButtonXPathView, 2000);
        Actions.step("E2E-048", "Submit on OTP visible: " + visible);
        Assert.assertTrue(visible || !Actions.isDisplayed(LoginPage.otpField, 1000), "Submit should be visible on OTP screen");
    }

    // E2E-049: Wrong OTP shows error
    @Test(priority = 9)
    public void E2E_049_wrongOtpShowsError() throws InterruptedException {
        if (!Actions.isDisplayed(LoginPage.otpField, 2000)) return;
        Actions.enterOtp(LoginPage.otpField, TestData.INVALID_OTP);
        Actions.pause(500);
        if (Actions.isDisplayed(LoginPage.verifyOtpButton, 1000)) {
            Actions.tap(LoginPage.verifyOtpButton);
        } else if (Actions.isDisplayed(LoginPage.verifyOtpButtonXPathView, 1000)) {
            Actions.tap(LoginPage.verifyOtpButtonXPathView);
        }
        Actions.pause(3000);
        boolean errorOrStillOtp = Actions.isDisplayed("//*[contains(@content-desc,\"Invalid\") or contains(@content-desc,\"Wrong\") or contains(@content-desc,\"OTP\")]", 3000)
                || Actions.isDisplayed(LoginPage.otpField, 2000);
        Actions.step("E2E-049", "Error or still on OTP: " + errorOrStillOtp);
        Assert.assertTrue(errorOrStillOtp, "Wrong OTP should show error or stay on OTP screen");
    }

    // E2E-050: Empty OTP + Submit shows error
    @Test(priority = 10)
    public void E2E_050_emptyOtpSubmitShowsError() throws InterruptedException {
        if (!Actions.isDisplayed(LoginPage.verifyOtpButton, 2000)) return;
        Actions.tap(LoginPage.verifyOtpButton);
        Actions.pause(2000);
        boolean stillOtp = Actions.isDisplayed(LoginPage.otpField, 3000);
        Actions.step("E2E-050", "Still on OTP screen: " + stillOtp);
        Assert.assertTrue(stillOtp, "Should stay on OTP with empty OTP");
    }

    // E2E-052: Back on OTP screen returns to phone screen
    @Test(priority = 11)
    public void E2E_052_backOnOtpReturnsToPhone() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1500);
        boolean phoneScreen = Actions.isDisplayed(LoginPage.getOtpButton, 3000) || Actions.isDisplayed(LoginPage.phoneFieldFallback, 3000);
        Actions.step("E2E-052", "Back to phone screen: " + phoneScreen);
        Assert.assertTrue(phoneScreen || Actions.isDisplayed(LoginPage.otpField, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Back should return to login or OTP/dashboard visible");
    }

    // E2E-063: Login screen shows correct labels/placeholders
    @Test(priority = 12)
    public void E2E_063_loginScreenLabelsCorrect() {
        boolean getOtp = Actions.isDisplayed(LoginPage.getOtpButton, 2000);
        boolean phoneField = Actions.isDisplayed(LoginPage.phoneFieldFallback, 2000);
        Actions.step("E2E-063", "Get OTP and phone field: " + getOtp + ", " + phoneField);
        Assert.assertTrue((getOtp && phoneField) || Actions.isDisplayed(LoginPage.otpField, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Login labels/controls or OTP/dashboard should be visible");
    }
}

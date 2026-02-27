package com.automation.helpers;

import com.automation.data.TestData;
import com.automation.pages.*;

/**
 * Shared Setup Helper
 * Handles complete authentication flow for test specs:
 * Onboarding → Login → OTP → Profile Setup → Dashboard Verify
 * Converted from tests/helpers/sharedSetup.js
 */
public class SharedSetup {

    /**
     * Common setup for all tests:
     * 1. Initializes driver
     * 2. Handles Onboarding (Language/Welcome)
     * 3. Logs in (Fresh session every time)
     * 4. Handles Profile Setup (new user)
     * 5. Verifies Dashboard
     */
    public static void setupWithAuth() throws InterruptedException {
        System.out.println("🚀 Initializing driver (Fresh Session)...");

        // Ensure app is running (initDriver when null)
        try {
            DriverManager.ensureAppRunning();
        } catch (Exception e) {
            System.err.println("❌ Driver initialization failed: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }

        // Wait for splash to finish: poll until onboarding, login, or dashboard appears (max 30s after suite start)
        System.out.println("⏳ Waiting for app to leave splash screen... (polling every 1s, max 30s)");
        int splashWaitMs = 30_000;
        int pollIntervalMs = 1000;
        boolean pastSplash = false;
        for (int elapsed = 0; elapsed < splashWaitMs && !pastSplash; elapsed += pollIntervalMs) {
            if (elapsed > 0 && elapsed % 5000 == 0) {
                System.out.println("   ... still waiting for splash to finish (" + (elapsed / 1000) + "s)");
            }
            pastSplash = Actions.isDisplayed(OnboardingPage.englishButton, 500)
                    || Actions.isDisplayed(OnboardingPage.englishButtonFallback, 500)
                    || Actions.isDisplayed(OnboardingPage.getStartedButton, 500)
                    || Actions.isDisplayed(OnboardingPage.getStartedButtonFallback, 500)
                    || Actions.isDisplayed(OnboardingPage.welcomeText, 500)
                    || Actions.isDisplayed(LoginPage.phoneField, 500)
                    || Actions.isDisplayed(LoginPage.getOtpButton, 500)
                    || Actions.isDisplayed(MainNavPage.tradesTab, 500)
                    || Actions.isDisplayed(MainNavPage.tradesTabFallback, 500)
                    || Actions.isDisplayed(MainNavPage.anyMainTab, 500);
            if (!pastSplash && elapsed + pollIntervalMs < splashWaitMs) {
                Thread.sleep(pollIntervalMs);
            }
        }
        if (pastSplash) {
            System.out.println("✅ Splash finished, first screen visible.");
        } else {
            System.out.println("⚠️ Splash may still be visible after " + (splashWaitMs / 1000) + "s — continuing anyway.");
        }

        // ---------------------------------------------------------
        // 1. Handle Onboarding / Language Selection (wait for each element before next step)
        // ---------------------------------------------------------
        if (Actions.waitForVisible(OnboardingPage.englishButton, 15000)
                || Actions.waitForVisible(OnboardingPage.englishButtonFallback, 15000)
                || Actions.waitForVisible(OnboardingPage.getStartedButton, 15000)
                || Actions.waitForVisible(OnboardingPage.getStartedButtonFallback, 15000)
                || Actions.waitForVisible(OnboardingPage.welcomeText, 15000)) {
            System.out.println("🆕 Onboarding/Language screen detected. Completing onboarding...");
            // Let Flutter / UiAutomator2 settle to reduce "instrumentation process is not running" crashes
            Actions.wait(1500);
            Actions.completeOnboarding();
            // Explicit wait for login screen after navigation (stability: avoid race where we check too early)
            Actions.waitForVisibleAny(
                    new String[] { LoginPage.getOtpButton, LoginPage.phoneFieldById, LoginPage.phoneFieldFallback },
                    TestData.TIMEOUT_MEDIUM);
            Actions.wait(TestData.TIMEOUT_NAVIGATION / 2);
        }

        // ---------------------------------------------------------
        // 2. Perform Login (mirrors working sharedSetup.js flow)
        // ---------------------------------------------------------
        // Only treat as login screen when Get OTP or login-specific phone field is visible.
        // Do NOT use phoneFieldFallback (//android.widget.EditText[1]) to detect login — it matches
        // the first EditText on any screen (e.g. Trade Alerts search bar) and causes phone to be typed there.
        boolean isLoginPhoneFieldVisible = Actions.isDisplayed(LoginPage.phoneFieldById, 2000)
                || Actions.isDisplayed(LoginPage.phoneField, 2000);
        boolean isOtpButtonVisible = Actions.isDisplayed(LoginPage.getOtpButton, 2000)
                || Actions.isDisplayed(LoginPage.getOtpButtonFallback, 2000);
        boolean isOnLogin = isLoginPhoneFieldVisible || isOtpButtonVisible;

        if (isOnLogin) {
            System.out.println("🔒 Login Screen detected. Performing login...");
            System.out.println("   Entering Phone: " + TestData.PHONE);

            // Use only login-specific selectors; fallback to EditText[1] only when Get OTP is visible (so we're definitely on login).
            String fieldToUse = Actions.isDisplayed(LoginPage.phoneFieldById, 1000)
                    ? LoginPage.phoneFieldById
                    : Actions.isDisplayed(LoginPage.phoneField, 1000)
                            ? LoginPage.phoneField
                            : (isOtpButtonVisible ? LoginPage.phoneFieldFallback : LoginPage.phoneFieldById);

            // Enter phone: prefer ADB (avoids stylus/IME) then fallback to enterText
            System.out.println("   Interacting with phone field: " + fieldToUse);
            Actions.tryDismissOverlay();
            Actions.wait(300);
            try {
                Actions.tap(fieldToUse);
                Actions.wait(500);
                try {
                    Actions.enterPhoneForFlutter(fieldToUse, TestData.PHONE, 8000);
                } catch (Exception e) {
                    System.out.println("   ⚠️ enterPhoneForFlutter failed, using enterText: " + e.getMessage());
                    Actions.enterText(fieldToUse, TestData.PHONE, 8000);
                }
            } catch (Exception e) {
                System.out.println("   ❌ Phone field interaction failed: " + e.getMessage());
                Actions.takeScreenshot("DEBUG_PHONE_FIELD_FAILED");
                throw e;
            }

            Actions.hideKeyboard();
            Actions.wait(500); // Allow Get OTP button to become enabled after phone entry

            // Always wait for and tap Get OTP — never skip (tries multiple locators with retry)
            System.out.println("   Tapping Get OTP...");
            boolean getOtpTapped = Actions.waitForVisibleThenTapAny(
                    new String[] {
                            LoginPage.getOtpButton,
                            LoginPage.getOtpButtonFallback,
                            "//android.widget.Button[contains(@text,\"Get OTP\")]",
                            "//*[contains(@content-desc,\"Get OTP\")]"
                    },
                    TestData.TIMEOUT_NAVIGATION);

            if (!getOtpTapped) {
                System.out.println("❌ Get OTP button not found or not tappable after " + TestData.TIMEOUT_NAVIGATION + "ms");
                Actions.takeScreenshot("DEBUG_GET_OTP_NOT_TAPPED");
                throw new RuntimeException("Get OTP button was not pressed — login stuck at mobile number screen");
            }
            System.out.println("   ✅ Get OTP tapped.");

            // Explicit wait for OTP screen after navigation (network + UI transition).
            Actions.safeSleep(2000);
            int otpScreenWaitMs = Math.max(TestData.TIMEOUT_MEDIUM, TestData.TIMEOUT_NAVIGATION);
            boolean onOtpScreen = Actions.isDisplayed(LoginPage.verifyOtpButton, otpScreenWaitMs)
                    || Actions.isDisplayed(LoginPage.verifyOtpButtonXPath, 5000);

            if (!onOtpScreen) {
                System.out.println("❌ Failed to reach OTP screen");
                Actions.takeScreenshot("DEBUG_OTP_SCREEN_MISSING");
                throw new RuntimeException("Failed to reach OTP screen");
            }

            System.out.println("   Entering OTP: " + TestData.OTP);
            Actions.enterOtp(LoginPage.otpField, TestData.OTP);
            Actions.hideKeyboard();

            if (Actions.isDisplayed(LoginPage.verifyOtpButton, 2000)) {
                Actions.tap(LoginPage.verifyOtpButton);
            } else if (Actions.isDisplayed(LoginPage.verifyOtpButtonXPath, 2000)) {
                Actions.tap(LoginPage.verifyOtpButtonXPath);
            } else {
                Actions.waitForVisibleThenTap(LoginPage.verifyOtpButtonXPathView, 5000);
            }
            Actions.safeSleep(3500);
            try {
                Actions.takeScreenshot("setup_02_after_login");
            } catch (Exception e) {
                System.out.println("   ⚠️ Post-login screenshot skipped: " + e.getMessage());
            }
        } else {
            // Check if already on Dashboard
            if (Actions.waitForVisible(MainNavPage.tradesTab, 10000)
                    || Actions.waitForVisible(MainNavPage.tradesTabFallback, 10000)
                    || Actions.waitForVisible(MainNavPage.anyMainTab, 10000)) {
                System.out.println("ℹ️ Already on Dashboard (Login skipped).");
            } else {
                System.out.println("⚠️ Login screen NOT found and NOT on Dashboard. Unknown state.");
                Actions.takeScreenshot("debug_unknown_state");
                // Give app a bit more time (e.g. slow cold start after suite transition) then re-check
                try {
                    Thread.sleep(5000);
                    if (Actions.isDisplayed(MainNavPage.tradesTab, 3000) || Actions.isDisplayed(MainNavPage.tradesTabFallback, 3000) || Actions.isDisplayed(MainNavPage.anyMainTab, 3000)) {
                        System.out.println("✅ Dashboard appeared after extra wait.");
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        // ---------------------------------------------------------
        // 3. Handle Profile Setup (mirrors JS: 3000 / 1000 timeouts)
        // ---------------------------------------------------------
        boolean onProfileSetup = Actions.isDisplayed(ProfileSetupPage.screenIndicator, 3000);
        if (onProfileSetup) {
            System.out.println("📝 Profile Setup detected");
            try {
                String nameField = null;
                if (Actions.isDisplayed(ProfileSetupPage.nameField, 1000)) nameField = ProfileSetupPage.nameField;
                else if (Actions.isDisplayed(ProfileSetupPage.nameFieldFallback, 1000)) nameField = ProfileSetupPage.nameFieldFallback;
                else if (Actions.isDisplayed("//android.widget.EditText", 1000)) nameField = "//android.widget.EditText";

                if (nameField != null) {
                    Actions.enterText(nameField, "Automation User");
                    Actions.hideKeyboard();
                }

                if (Actions.isDisplayed(ProfileSetupPage.submitButton, 1000)) Actions.tap(ProfileSetupPage.submitButton);
                else if (Actions.isDisplayed(ProfileSetupPage.continueButton, 1000)) Actions.tap(ProfileSetupPage.continueButton);
                else if (Actions.isDisplayed(ProfileSetupPage.nextButton, 1000)) Actions.tap(ProfileSetupPage.nextButton);

                Actions.wait(2000);
                Actions.takeScreenshot("setup_03_profile_complete");
            } catch (Exception e) {
                System.out.println("⚠️ Profile setup issue (non-fatal): " + e.getMessage());
            }
        }

        // ---------------------------------------------------------
        // 4. Verify Dashboard (JS: isDisplayed tradesTab 10000)
        // ---------------------------------------------------------
        boolean dashboardFound = Actions.isDisplayed(MainNavPage.tradesTab, 10000)
                || Actions.isDisplayed(MainNavPage.tradesTabFallback, 5000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 5000);
        if (!dashboardFound) {
            System.out.println("⚠️ Dashboard (Trades Tab) not found after login/setup.");
            try {
                Actions.takeScreenshot("debug_dashboard_missing");
                Thread.sleep(5000);
                dashboardFound = Actions.isDisplayed(MainNavPage.tradesTab, 5000)
                        || Actions.isDisplayed(MainNavPage.tradesTabFallback, 3000)
                        || Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
                if (dashboardFound) {
                    System.out.println("✅ Dashboard appeared after extra wait.");
                }
            } catch (Exception e) {
                System.out.println("   ⚠️ Screenshot/wait skipped: " + e.getMessage());
            }
        }

        DriverManager.ensureAppRunning(); // Final sanity check; re-creates session if dead
        System.out.println("✅ Setup Complete - Ready for Test");
    }

    /**
     * Teardown - End Session Completely
     * Called from each test class's @AfterClass when that suite finishes.
     *
     * <p>Order matters for the next suite:
     * 1. Terminate the app (so the app is closed on the device; driver.quit() alone often leaves the process running).
     * 2. Close the driver session (quit + set driver = null).
     *
     * <p>When the next suite's @BeforeClass runs, setupWithAuth() → ensureAppRunning() sees driver == null,
     * creates a new session via initDriver(), then activateApp() so the app launches fresh for the new suite.
     */
    public static void teardown() {
        try {
            Actions.takeScreenshot("teardown_final_state");
        } catch (Exception e) {
            System.out.println("⚠️ Could not take teardown screenshot");
        }

        System.out.println("🛑 Teardown: Closing app and destroying session (next suite will start clean)...");
        DriverManager.terminateApp();
        DriverManager.closeDriver();
    }
}

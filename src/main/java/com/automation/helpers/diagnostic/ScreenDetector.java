package com.automation.helpers.diagnostic;

import com.automation.helpers.DriverManager;
import com.automation.pages.*;
import io.appium.java_client.android.AndroidDriver;

/**
 * Attempts to identify current screen using page isAt() checks.
 * Returns UNKNOWN_SCREEN if none match.
 */
public final class ScreenDetector {

    public static final String UNKNOWN_SCREEN = "UNKNOWN_SCREEN";

    public static String detect(AndroidDriver driver) {
        if (driver == null) return UNKNOWN_SCREEN;
        try {
            if (MainNavPage.isAt(driver)) return "MainNav";
            if (LoginPage.isAt(driver)) return "Login";
            if (OnboardingPage.isAt(driver)) return "Onboarding";
            if (ProfileSetupPage.isAt(driver)) return "ProfileSetup";
            if (AccountPage.isAt(driver)) return "Account";
            if (StockDetailsPage.isAt(driver)) return "StockDetails";
            if (HomePage.isAt(driver)) return "Home";
        } catch (Exception e) {
            return UNKNOWN_SCREEN;
        }
        return UNKNOWN_SCREEN;
    }
}

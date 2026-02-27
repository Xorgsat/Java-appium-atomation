package com.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import com.automation.helpers.Actions;

/**
 * Onboarding Page Object
 * Covers Language Selection and Introduction screens
 * Converted from tests/pages/onboardingPage.js
 */
public class OnboardingPage {

    // Welcome
    public static final String welcomeText = "//android.view.View[contains(@content-desc, \"Welcome\")]";
    public static final String finosaurasLogo = "//android.widget.ImageView[contains(@content-desc, \"Finosauras\") or @class=\"android.widget.ImageView\"]";

    // Language Selection
    public static final String englishButton = "~English";
    public static final String englishButtonFallback = "//android.view.View[contains(@content-desc, \"English\")]";
    public static final String hindiButton = "~हिंदी (Hindi)";

    // Get Started (prefer accessibility id for MCP and stability)
    public static final String getStartedButton = "~Get Started →";
    public static final String getStartedButtonXPath = "//android.widget.Button[contains(@content-desc, \"Get Started\") and not(@resource-id=\"onboarding_screen\")]";
    public static final String getStartedButtonFallback = "//android.view.View[contains(@content-desc, \"Get Started\")]";

    // Proceed
    public static final String proceedButton = "~Proceed →";
    public static final String proceedButtonFallback = "//android.view.View[contains(@content-desc, \"Proceed\")]";

    /** Screen identity — Section 3. True when welcome or language/get started is visible. */
    public static boolean isAt(AndroidDriver driver) {
        if (driver == null) return false;
        return Actions.isDisplayed(welcomeText, 2000) || Actions.isDisplayed(englishButton, 1500) || Actions.isDisplayed(getStartedButton, 1500) || Actions.isDisplayed(proceedButton, 1500);
    }
}

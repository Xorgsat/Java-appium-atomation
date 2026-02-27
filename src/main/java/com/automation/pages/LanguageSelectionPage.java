package com.automation.pages;

/**
 * Language Selection Page Object
 * Alias for OnboardingPage — used by performance and security tests.
 * Converted from tests/pages/languageSelectionPage.js (alias for
 * onboardingPage)
 */
public class LanguageSelectionPage {

    public static final String englishButton = OnboardingPage.englishButton;
    public static final String getStartedButton = OnboardingPage.getStartedButton;
    public static final String proceedButton = OnboardingPage.proceedButton;

    /** Screen identity — delegates to Onboarding (language is part of onboarding). */
    public static boolean isAt(io.appium.java_client.android.AndroidDriver driver) {
        return OnboardingPage.isAt(driver);
    }
}

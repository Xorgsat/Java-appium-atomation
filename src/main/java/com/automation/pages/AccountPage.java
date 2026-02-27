package com.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import com.automation.helpers.Actions;

/**
 * Account Page Object
 * Handles Account Created confirmation and settings screens
 * Converted from tests/pages/accountPage.js
 */
public class AccountPage {

    // Account Created Screen
    public static final String accountCreatedMessage = "//android.view.View[contains(@content-desc, \"Account Created\") or contains(@content-desc, \"Success\")]";
    public static final String welcomeMessage = "//android.view.View[contains(@content-desc, \"Welcome\")]";
    public static final String getStartedButton = "~Get Started";
    public static final String continueButton = "~Continue";
    public static final String doneButton = "~Done";

    // Account Settings Screen
    public static final String accountHeader = "~Account";
    public static final String personalInfoSection = "~Personal Information";
    public static final String editProfileButton = "~Edit Profile";
    public static final String logoutButton = "~Logout";
    public static final String deleteAccountButton = "~Delete Account";

    // Settings Options
    public static final String notificationSettings = "~Notifications";
    public static final String privacySettings = "~Privacy";
    public static final String helpSupport = "~Help & Support";
    public static final String aboutApp = "~About";

    // Screen Indicator
    public static final String screenIndicator = accountHeader;

    /** Screen identity — Section 3. True when account screen (header or edit/logout) is visible. */
    public static boolean isAt(AndroidDriver driver) {
        if (driver == null) return false;
        return Actions.isDisplayed(accountHeader, 2000) || Actions.isDisplayed(editProfileButton, 1500) || Actions.isDisplayed(logoutButton, 1500) || Actions.isDisplayed(accountCreatedMessage, 1500);
    }
}

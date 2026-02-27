package com.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import com.automation.helpers.Actions;

/**
 * Profile Setup Page Object
 * Handles profile completion during signup flow
 * Converted from tests/pages/profileSetupPage.js
 */
public class ProfileSetupPage {

    // Profile Form Fields
    public static final String nameField = "~name_input";
    public static final String nameFieldFallback = "//android.widget.EditText[contains(@content-desc, \"name\") or contains(@content-desc, \"Name\")]";
    public static final String emailField = "~email_input";
    public static final String emailFieldFallback = "//android.widget.EditText[contains(@content-desc, \"email\") or contains(@content-desc, \"Email\")]";
    public static final String dobField = "~dob_input";
    public static final String genderDropdown = "~gender_input";

    // Submit/Next Button
    public static final String submitButton = "~Submit";
    public static final String nextButton = "~Next";
    public static final String continueButton = "~Continue";

    // Profile Picture
    public static final String profilePicture = "~profile_picture";
    public static final String addPhotoButton = "~add_photo";

    // Screen Indicator
    public static final String screenIndicator = "//android.view.View[(contains(@content-desc, \"Profile\") or contains(@content-desc, \"profile\")) and not(contains(@content-desc, \"later\"))]";

    /** Screen identity — Section 3. True when profile form (name/email/submit) is visible. */
    public static boolean isAt(AndroidDriver driver) {
        if (driver == null) return false;
        return Actions.isDisplayed(nameField, 2000) || Actions.isDisplayed(submitButton, 2000) || Actions.isDisplayed(screenIndicator, 2000);
    }
}

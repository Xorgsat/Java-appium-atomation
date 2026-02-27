package com.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import com.automation.helpers.Actions;

/**
 * Login Page Object
 * Selectors match tests/pages/loginPage.js (working JS version) exactly.
 */
public class LoginPage {

    // Phone Number Input — prefer accessibility id / resource-id for stability (MCP and Flutter)
    /** Outer container by resource-id; use when focusable. */
    public static final String phoneFieldById = "//android.widget.EditText[@resource-id=\"login_input_phone\"]";
    /** Nested inner EditText (Flutter often has outer + inner). */
    public static final String phoneField = "//android.widget.EditText[@resource-id=\"login_input_phone\"]/android.widget.EditText";
    /** First EditText on screen (works when overlay blocks or Flutter tree differs). */
    public static final String phoneFieldFallback = "//android.widget.EditText[1]";
    /** Flutter semantics / content-desc for "Mobile Number" or similar. */
    public static final String phoneFieldByDesc = "//*[contains(@content-desc,\"Mobile\") or contains(@content-desc,\"Phone\") or contains(@text,\"Mobile\")]";

    // Get OTP Button - same as JS
    public static final String getOtpButton = "~Get OTP";
    public static final String getOtpButtonFallback = "//android.widget.Button[contains(@content-desc, \"Get OTP\")]";

    // Login Screen Indicator
    public static final String loginScreenIndicator = getOtpButton;
    public static final String loginScreenIndicatorFallback = getOtpButtonFallback;

    // OTP Screen Elements - same as JS
    public static final String otpField = "//android.widget.EditText";

    // Verify OTP Button - same as JS (~Submit and Button content-desc)
    public static final String verifyOtpButton = "~Submit";
    public static final String verifyOtpButtonXPath = "//android.widget.Button[@content-desc=\"Submit\"]";
    /** Flutter may render as View */
    public static final String verifyOtpButtonXPathView = "//android.view.View[@content-desc=\"Submit\"]";

    /** Screen identity — Section 3. True when login or OTP screen is visible. */
    public static boolean isAt(AndroidDriver driver) {
        if (driver == null) return false;
        return Actions.isDisplayed(loginScreenIndicator, 2000) || Actions.isDisplayed(verifyOtpButton, 1500);
    }
}

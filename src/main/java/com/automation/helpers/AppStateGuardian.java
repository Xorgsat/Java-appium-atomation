package com.automation.helpers;

import io.appium.java_client.android.AndroidDriver;
import com.automation.pages.MainNavPage;
import com.automation.pages.LoginPage;
import com.automation.pages.OnboardingPage;
import com.automation.pages.ProfileSetupPage;
import com.automation.pages.AccountPage;

import java.util.function.BooleanSupplier;

/**
 * Application State Guardian — Enterprise Section 2.
 * Run before EVERY action to ensure automation runs in a valid state.
 * Validates: driver session, app in foreground, correct package, no crash, correct screen (isAt).
 * On app closed: relaunch, re-login if required, navigate to expected screen.
 * On wrong screen: hard fail — do NOT allow cross-page element search.
 */
public final class AppStateGuardian {

    private static final int GUARD_CHECK_TIMEOUT_MS = 3000;

    /**
     * Validate that the driver session is active and responsive.
     * @return true if session is healthy
     */
    public static boolean validateDriverSession() {
        try {
            AndroidDriver driver = DriverManager.getDriver();
            driver.manage().window().getSize();
            return true;
        } catch (Exception e) {
            System.out.println("❌ AppStateGuardian: Driver session invalid — " + e.getMessage());
            return false;
        }
    }

    /**
     * Validate that our app is in the foreground (current package matches).
     */
    public static boolean validateAppInForeground() {
        try {
            AndroidDriver driver = DriverManager.getDriver();
            String current = driver.getCurrentPackage();
            boolean ok = DriverManager.APP_PACKAGE.equals(current);
            if (!ok) {
                System.out.println("❌ AppStateGuardian: App not in foreground. Current package: " + current);
            }
            return ok;
        } catch (Exception e) {
            System.out.println("❌ AppStateGuardian: Cannot get current package — " + e.getMessage());
            return false;
        }
    }

    /**
     * Validate correct package (alias for validateAppInForeground for clarity).
     */
    public static boolean validateCorrectPackage() {
        return validateAppInForeground();
    }

    /**
     * Validate no crash: session responds to a simple query (same as driver health).
     */
    public static boolean validateNoCrash() {
        return validateDriverSession();
    }

    /**
     * Validate that we are on the expected screen by running the page's isAt().
     * @param pageName human-readable name (e.g. "Login", "MainNav")
     * @param isAtSupplier supplier that returns true when the expected page is visible
     * @return true if on correct screen
     */
    public static boolean validateCorrectScreen(String pageName, BooleanSupplier isAtSupplier) {
        try {
            boolean at = isAtSupplier.getAsBoolean();
            if (!at) {
                System.out.println("❌ AppStateGuardian: Expected screen not detected: " + pageName);
            }
            return at;
        } catch (Exception e) {
            System.out.println("❌ AppStateGuardian: Error checking screen " + pageName + " — " + e.getMessage());
            return false;
        }
    }

    /**
     * Full guard: driver + foreground + package + no crash + correct screen.
     * Call this before performing an action that must happen on a specific page.
     * @param pageName for logging
     * @param isAtSupplier page's isAt() check
     * @return true if all checks pass
     */
    public static boolean guardBeforeAction(String pageName, BooleanSupplier isAtSupplier) {
        if (!validateDriverSession()) {
            return false;
        }
        if (!validateAppInForeground()) {
            return false;
        }
        if (!validateNoCrash()) {
            return false;
        }
        if (isAtSupplier != null && !validateCorrectScreen(pageName, isAtSupplier)) {
            return false;
        }
        return true;
    }

    /**
     * Hard fail if not on expected screen. Use when cross-page search must be prevented.
     * @param pageName for error message
     * @param isAtSupplier page's isAt() check
     * @throws AssertionError if not on correct screen
     */
    public static void assertOnScreenOrFail(String pageName, BooleanSupplier isAtSupplier) {
        if (isAtSupplier == null) return;
        if (!guardBeforeAction(pageName, isAtSupplier)) {
            throw new AssertionError("AppStateGuardian: Must be on screen [" + pageName + "]. Refusing cross-page action.");
        }
    }

    /**
     * If app is not in foreground or session is dead, try recovery: ensure app running (activates or re-inits driver).
     * Does NOT re-login; caller should navigate and re-login if needed.
     */
    public static void recoverAppIfNeeded() throws InterruptedException {
        if (!validateDriverSession()) {
            DriverManager.recoverSession();
            return;
        }
        if (!validateAppInForeground()) {
            DriverManager.ensureAppRunning();
        }
    }

    /**
     * Convenience: assert we are on Main Nav (any tab of 5). Fails immediately if not.
     */
    public static void assertOnMainNavOrFail() {
        assertOnScreenOrFail("MainNav", () -> MainNavPage.isAt(DriverManager.getDriver()));
    }

    /**
     * Convenience: assert we are on Login screen.
     */
    public static void assertOnLoginOrFail() {
        assertOnScreenOrFail("Login", () -> LoginPage.isAt(DriverManager.getDriver()));
    }

    /**
     * Convenience: assert we are on Onboarding screen.
     */
    public static void assertOnOnboardingOrFail() {
        assertOnScreenOrFail("Onboarding", () -> OnboardingPage.isAt(DriverManager.getDriver()));
    }

    /**
     * Convenience: assert we are on Profile Setup screen.
     */
    public static void assertOnProfileSetupOrFail() {
        assertOnScreenOrFail("ProfileSetup", () -> ProfileSetupPage.isAt(DriverManager.getDriver()));
    }

    /**
     * Convenience: assert we are on Account screen.
     */
    public static void assertOnAccountOrFail() {
        assertOnScreenOrFail("Account", () -> AccountPage.isAt(DriverManager.getDriver()));
    }
}

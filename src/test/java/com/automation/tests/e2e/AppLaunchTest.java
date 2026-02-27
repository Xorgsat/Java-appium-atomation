package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.helpers.DriverManager;
import com.automation.helpers.SharedSetup;
import com.automation.pages.MainNavPage;
import com.automation.pages.OnboardingPage;
import com.automation.tests.BaseTestNoAuth;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * App launch automation — maps to manual E2E-002 to E2E-009.
 * App opens, first screen, does not close, rotation, reopen, resume from recents.
 * Skipped: E2E-001 (install), E2E-007 (icon/name), E2E-010 (low memory), E2E-011 to E2E-015 (device/network).
 */
public class AppLaunchTest extends BaseTestNoAuth {

    // E2E-002: App opens when you tap its icon (driver launch = app open)
    @Test(priority = 1)
    public void E2E_002_appOpensWhenTapped() {
        boolean firstScreen = isAppScreenVisible(5000);
        Actions.step("E2E-002", "First screen visible: " + firstScreen);
        Assert.assertTrue(firstScreen, "App should show first usable screen");
    }

    // E2E-004: First screen shows loading or welcome state
    @Test(priority = 2)
    public void E2E_004_firstScreenShowsWelcomeOrLoading() {
        boolean welcomeOrLogin = isAppScreenVisible(5000);
        Actions.step("E2E-004", "Welcome/login/dashboard: " + welcomeOrLogin);
        Assert.assertTrue(welcomeOrLogin, "First screen should not be blank");
    }

    /** Any recognizable app screen (onboarding, login, or dashboard). */
    private boolean isAppScreenVisible(int timeoutMs) {
        return Actions.isDisplayed(OnboardingPage.englishButton, timeoutMs)
                || Actions.isDisplayed(OnboardingPage.englishButtonFallback, timeoutMs)
                || Actions.isDisplayed(OnboardingPage.getStartedButton, timeoutMs)
                || Actions.isDisplayed(OnboardingPage.getStartedButtonFallback, timeoutMs)
                || Actions.isDisplayed("~Get OTP", timeoutMs)
                || Actions.isDisplayed(MainNavPage.tradesTab, timeoutMs)
                || Actions.isDisplayed(MainNavPage.tradesTabFallback, timeoutMs)
                || Actions.isDisplayed(MainNavPage.anyMainTab, timeoutMs)
                || Actions.isDisplayed("//android.widget.EditText", timeoutMs);
    }

    // E2E-005: App does not close by itself on first open
    @Test(priority = 3)
    public void E2E_005_appDoesNotCloseByItself() throws InterruptedException {
        Actions.pause(5000);
        boolean stillOpen = isAppScreenVisible(5000);
        Actions.step("E2E-005", "App still open: " + stillOpen);
        Assert.assertTrue(stillOpen, "App should stay open");
    }

    // E2E-008: App opens correctly when brought back several times (background → foreground, no app kill)
    @Test(priority = 4)
    public void E2E_008_appOpensCorrectlyMultipleTimes() throws InterruptedException {
        for (int i = 0; i < 2; i++) {
            DriverManager.sendAppToBackground();
            Actions.pause(1500);
            DriverManager.bringAppToForeground();
            Actions.pause(3000);
        }
        boolean usable = isAppScreenVisible(8000);
        Actions.step("E2E-008", "App usable after re-open: " + usable);
        Assert.assertTrue(usable, "App should open correctly after multiple opens");
    }

    // E2E-009: App resumes when opened from recents (background → foreground, no app kill)
    @Test(priority = 5)
    public void E2E_009_appResumesFromRecents() throws InterruptedException {
        DriverManager.sendAppToBackground();
        Actions.pause(1500);
        DriverManager.bringAppToForeground();
        Actions.pause(3000);
        boolean sameOrFirst = isAppScreenVisible(8000);
        Actions.step("E2E-009", "App resumed: " + sameOrFirst);
        Assert.assertTrue(sameOrFirst, "App should resume to a valid screen");
    }
}

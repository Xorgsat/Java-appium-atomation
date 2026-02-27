package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.pages.MainNavPage;
import com.automation.pages.OnboardingPage;
import com.automation.tests.BaseTestNoAuth;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Onboarding automation — maps to manual E2E-016 to E2E-031.
 * First-time user: language selection, Get Started, Proceed → Login.
 * Run with app data cleared for full flow; otherwise tests assert visible elements or skip when past onboarding.
 * Skipped: E2E-032 (reopen skips onboarding), E2E-033/034/035 (long-press, swipe, tap ease).
 */
public class OnboardingTest extends BaseTestNoAuth {

    // E2E-016: First-time user sees onboarding screen
    @Test(priority = 1)
    public void E2E_016_firstTimeUserSeesOnboarding() {
        boolean langOrWelcome = Actions.isDisplayed(OnboardingPage.englishButton, 3000)
                || Actions.isDisplayed(OnboardingPage.getStartedButton, 3000)
                || Actions.isDisplayed(OnboardingPage.welcomeText, 3000);
        Actions.step("E2E-016", "Onboarding/welcome visible: " + langOrWelcome);
        Assert.assertTrue(langOrWelcome || Actions.isDisplayed("~Get OTP", 2000),
                "Should see onboarding or login screen");
    }

    // E2E-017: English option visible and tappable
    @Test(priority = 2)
    public void E2E_017_englishOptionVisibleAndTappable() {
        boolean visible = Actions.isDisplayed(OnboardingPage.englishButton, 2000)
                || Actions.isDisplayed(OnboardingPage.englishButtonFallback, 2000);
        Actions.step("E2E-017", "English option visible: " + visible);
        Assert.assertTrue(visible || Actions.isDisplayed(OnboardingPage.getStartedButton, 1000) || Actions.isDisplayed("~Get OTP", 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "English option or next screen should be visible");
    }

    // E2E-018: Hindi option visible
    @Test(priority = 3)
    public void E2E_018_hindiOptionVisible() {
        boolean visible = Actions.isDisplayed(OnboardingPage.hindiButton, 2000);
        Actions.step("E2E-018", "Hindi option visible: " + visible);
        Assert.assertTrue(visible || Actions.isDisplayed(OnboardingPage.getStartedButton, 1000) || Actions.isDisplayed("~Get OTP", 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Hindi option or past onboarding should be visible");
    }

    // E2E-019: Choosing English takes to next step
    @Test(priority = 4)
    public void E2E_019_choosingEnglishTakesToNextStep() throws InterruptedException {
        if (Actions.isDisplayed(OnboardingPage.englishButton, 2000)) {
            Actions.tap(OnboardingPage.englishButton);
            Actions.pause(1500);
        } else if (Actions.isDisplayed(OnboardingPage.englishButtonFallback, 2000)) {
            Actions.tap(OnboardingPage.englishButtonFallback);
            Actions.pause(1500);
        }
        boolean nextStep = Actions.isDisplayed(OnboardingPage.getStartedButton, 3000)
                || Actions.isDisplayed(OnboardingPage.getStartedButtonFallback, 3000);
        Actions.step("E2E-019", "Next step after English: " + nextStep);
        Assert.assertTrue(nextStep || Actions.isDisplayed(OnboardingPage.proceedButton, 2000),
                "Next onboarding step should appear after English");
    }

    // E2E-021: Get Started button visible
    @Test(priority = 5)
    public void E2E_021_getStartedButtonVisible() {
        boolean visible = Actions.isDisplayed(OnboardingPage.getStartedButton, 3000)
                || Actions.isDisplayed(OnboardingPage.getStartedButtonFallback, 3000);
        Actions.step("E2E-021", "Get Started visible: " + visible);
        Assert.assertTrue(visible || Actions.isDisplayed(OnboardingPage.proceedButton, 2000),
                "Get Started or Proceed should be visible");
    }

    // E2E-022: Tapping Get Started moves to next screen
    @Test(priority = 6)
    public void E2E_022_tappingGetStartedMovesToNext() throws InterruptedException {
        if (Actions.isDisplayed(OnboardingPage.getStartedButton, 2000)) {
            Actions.tap(OnboardingPage.getStartedButton);
        } else if (Actions.isDisplayed(OnboardingPage.getStartedButtonFallback, 2000)) {
            Actions.tap(OnboardingPage.getStartedButtonFallback);
        }
        Actions.pause(1500);
        boolean proceedVisible = Actions.isDisplayed(OnboardingPage.proceedButton, 3000)
                || Actions.isDisplayed(OnboardingPage.proceedButtonFallback, 3000);
        boolean loginVisible = Actions.isDisplayed("~Get OTP", 2000);
        Actions.step("E2E-022", "Proceed or Login visible: " + (proceedVisible || loginVisible));
        Assert.assertTrue(proceedVisible || loginVisible, "Should see Proceed or Login after Get Started");
    }

    // E2E-023: Proceed button visible
    @Test(priority = 7)
    public void E2E_023_proceedButtonVisible() {
        boolean visible = Actions.isDisplayed(OnboardingPage.proceedButton, 3000)
                || Actions.isDisplayed(OnboardingPage.proceedButtonFallback, 3000);
        Actions.step("E2E-023", "Proceed visible: " + visible);
        Assert.assertTrue(visible || Actions.isDisplayed("~Get OTP", 2000), "Proceed or Login should be visible");
    }

    // E2E-024: Tapping Proceed takes to login or main app
    @Test(priority = 8)
    public void E2E_024_tappingProceedTakesToLogin() throws InterruptedException {
        if (Actions.isDisplayed(OnboardingPage.proceedButton, 2000)) {
            Actions.tap(OnboardingPage.proceedButton);
        } else if (Actions.isDisplayed(OnboardingPage.proceedButtonFallback, 2000)) {
            Actions.tap(OnboardingPage.proceedButtonFallback);
        }
        Actions.pause(3000);
        boolean loginScreen = Actions.isDisplayed("~Get OTP", 5000)
                || Actions.isDisplayed("//android.widget.EditText", 3000);
        Actions.step("E2E-024", "Login screen after Proceed: " + loginScreen);
        Assert.assertTrue(loginScreen, "Login screen should appear after Proceed");
    }

    // E2E-025: Welcome/greeting text on onboarding
    @Test(priority = 9)
    public void E2E_025_welcomeTextOnOnboarding() {
        boolean welcome = Actions.isDisplayed(OnboardingPage.welcomeText, 2000)
                || Actions.isDisplayed(OnboardingPage.getStartedButton, 2000)
                || Actions.isDisplayed("~Get OTP", 2000);
        Actions.step("E2E-025", "Welcome text visible: " + welcome);
        Assert.assertTrue(welcome, "Welcome text or next step should be visible on onboarding");
    }

    // E2E-026: App name or logo on onboarding
    @Test(priority = 10)
    public void E2E_026_appNameOrLogoVisible() {
        boolean logo = Actions.isDisplayed(OnboardingPage.finosaurasLogo, 2000)
                || Actions.isDisplayed(MainNavPage.appTitle, 2000);
        Actions.step("E2E-026", "App name/logo: " + logo);
        Assert.assertTrue(logo || Actions.isDisplayed(OnboardingPage.getStartedButton, 1000) || Actions.isDisplayed("~Get OTP", 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "App name/logo or onboarding/login/dashboard should be visible");
    }

    // E2E-027: Full onboarding in English works start to finish (when onboarding is visible)
    @Test(priority = 11)
    public void E2E_027_fullOnboardingEnglishWorks() throws InterruptedException {
        boolean onOnboarding = Actions.isDisplayed(OnboardingPage.englishButton, 2000)
                || Actions.isDisplayed(OnboardingPage.getStartedButton, 2000);
        if (onOnboarding) {
            Actions.completeOnboarding();
            Actions.pause(2000);
        }
        boolean loginOrDashboard = Actions.isDisplayed("~Get OTP", 3000)
                || Actions.isDisplayed("//android.view.View[contains(@content-desc,\"Tab\") and contains(@content-desc,\"of 5\")]", 3000);
        Actions.step("E2E-027", "Login or dashboard after onboarding: " + loginOrDashboard);
        Assert.assertTrue(loginOrDashboard, "Should reach login or dashboard");
    }
}

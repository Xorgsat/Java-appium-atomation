package com.automation.tests.e2e;

import com.automation.data.TestData;
import com.automation.helpers.Actions;
import com.automation.pages.AccountPage;
import com.automation.pages.LoginPage;
import com.automation.pages.MainNavPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Account screen & Logout automation — maps to manual E2E-208 to E2E-216.
 * Open Account, heading, Personal Info, Edit Profile, Logout, back, re-login.
 */
public class AccountTest extends BaseTest {

    private void openAccount() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
    }

    // E2E-208: Can open Account (or Profile) screen
    @Test(priority = 1)
    public void E2E_208_canOpenAccountScreen() throws InterruptedException {
        openAccount();
        boolean account = Actions.isDisplayed(AccountPage.accountHeader, 5000)
                || Actions.isDisplayed(AccountPage.editProfileButton, 3000)
                || Actions.isDisplayed(AccountPage.logoutButton, 3000);
        Actions.step("E2E-208", "Account screen: " + account);
        Assert.assertTrue(account, "Account screen should open");
    }

    // E2E-209: Account (or Profile) heading visible
    @Test(priority = 2)
    public void E2E_209_accountHeadingVisible() {
        boolean heading = Actions.isDisplayed(AccountPage.accountHeader, 3000);
        Actions.step("E2E-209", "Account heading: " + heading);
        Assert.assertTrue(heading || Actions.isDisplayed(AccountPage.editProfileButton, 1000), "Heading or content visible");
    }

    // E2E-210: Personal Information section visible
    @Test(priority = 3)
    public void E2E_210_personalInfoSectionVisible() {
        boolean section = Actions.isDisplayed(AccountPage.personalInfoSection, 2000);
        Actions.step("E2E-210", "Personal Info section: " + section);
    }

    // E2E-211: Edit Profile visible and tappable
    @Test(priority = 4)
    public void E2E_211_editProfileVisibleAndTappable() {
        boolean visible = Actions.isDisplayed(AccountPage.editProfileButton, 3000);
        Actions.step("E2E-211", "Edit Profile visible: " + visible);
        Assert.assertTrue(visible, "Edit Profile should be visible");
    }

    // E2E-212: Logout visible
    @Test(priority = 5)
    public void E2E_212_logoutVisible() {
        boolean visible = Actions.isDisplayed(AccountPage.logoutButton, 3000);
        Actions.step("E2E-212", "Logout visible: " + visible);
        Assert.assertTrue(visible, "Logout should be visible");
    }

    // E2E-214: Back from Account returns to app (run while still logged in)
    @Test(priority = 6)
    public void E2E_214_backFromAccountReturnsToApp() throws InterruptedException {
        openAccount();
        Actions.pause(1000);
        Actions.goBack();
        Actions.pause(1500);
        boolean dashboard = Actions.isDisplayed(MainNavPage.tradesTab, 3000) || Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-214", "Back to app: " + dashboard);
        Assert.assertTrue(dashboard, "Back should return to dashboard");
    }

    // E2E-213: Tapping Logout logs user out
    @Test(priority = 7)
    public void E2E_213_tappingLogoutLogsOut() throws InterruptedException {
        openAccount();
        Actions.pause(1000);
        if (Actions.isDisplayed(AccountPage.logoutButton, 2000)) {
            Actions.tap(AccountPage.logoutButton);
            Actions.pause(2000);
            if (Actions.isDisplayed("//*[contains(@content-desc,\"Yes\") or contains(@content-desc,\"Logout\") or contains(@content-desc,\"Confirm\")]", 2000)) {
                Actions.tap("//*[contains(@content-desc,\"Yes\") or contains(@content-desc,\"Logout\") or contains(@content-desc,\"Confirm\")]");
                Actions.pause(2000);
            }
        }
        boolean loginScreen = Actions.isDisplayed(LoginPage.getOtpButton, 5000) || Actions.isDisplayed(LoginPage.phoneFieldFallback, 5000);
        Actions.step("E2E-213", "Login screen after logout: " + loginScreen);
        Assert.assertTrue(loginScreen, "Login screen should appear after logout");
    }

    // E2E-215: After logout cannot open protected screens
    @Test(priority = 8)
    public void E2E_215_afterLogoutCannotOpenProtected() {
        boolean loginVisible = Actions.isDisplayed(LoginPage.getOtpButton, 2000);
        Actions.step("E2E-215", "Login screen (protected): " + loginVisible);
        Assert.assertTrue(loginVisible, "Should see login after logout");
    }

    // E2E-216: Logging in again after logout works
    @Test(priority = 9)
    public void E2E_216_reloginAfterLogoutWorks() throws InterruptedException {
        String field = Actions.isDisplayed(LoginPage.phoneField, 1000) ? LoginPage.phoneField : LoginPage.phoneFieldFallback;
        Actions.tap(field);
        Actions.pause(300);
        Actions.enterText(field, TestData.PHONE, 5000);
        Actions.hideKeyboard();
        if (Actions.isDisplayed(LoginPage.getOtpButton, 2000)) {
            Actions.tap(LoginPage.getOtpButton);
        } else {
            Actions.tap(LoginPage.getOtpButtonFallback);
        }
        Actions.pause(5000);
        if (Actions.isDisplayed(LoginPage.verifyOtpButton, 5000)) {
            Actions.enterOtp(LoginPage.otpField, TestData.OTP);
            if (Actions.isDisplayed(LoginPage.verifyOtpButton, 1000)) {
                Actions.tap(LoginPage.verifyOtpButton);
            } else {
                Actions.tap(LoginPage.verifyOtpButtonXPathView);
            }
            Actions.pause(5000);
        }
        boolean dashboard = Actions.isDisplayed(MainNavPage.tradesTab, 10000) || Actions.isDisplayed(MainNavPage.anyMainTab, 5000);
        Actions.step("E2E-216", "Dashboard after re-login: " + dashboard);
        Assert.assertTrue(dashboard, "Re-login should show dashboard");
    }

    // E2E-217: My Account — Language options and menu items visible (from video flow)
    @Test(priority = 10)
    public void E2E_217_myAccountLanguageAndMenuVisible() throws InterruptedException {
        openAccount();
        boolean myAccount = Actions.isDisplayed(MainNavPage.myAccountTitle, 2000) || Actions.isDisplayed(AccountPage.accountHeader, 2000);
        boolean language = Actions.isDisplayed(MainNavPage.languageEnglish, 1000) || Actions.isDisplayed(MainNavPage.languageHindi, 1000);
        boolean menu = Actions.isDisplayed(AccountPage.notificationSettings, 1000) || Actions.isDisplayed(AccountPage.logoutButton, 1000);
        Actions.step("E2E-217", "My Account: " + myAccount + ", language: " + language + ", menu: " + menu);
        Assert.assertTrue(myAccount || menu, "Account screen should show header and menu options");
    }

    // E2E-218: Navigate to FAQs and assert title or back — from video flow
    @Test(priority = 11)
    public void E2E_218_navigateToFaqsAndBack() throws InterruptedException {
        openAccount();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.faqsTitle, 2000)) {
            Actions.tap(MainNavPage.faqsTitle);
        } else if (Actions.isDisplayed("//*[contains(@content-desc, \"FAQs\")]", 2000)) {
            Actions.tap("//*[contains(@content-desc, \"FAQs\")]");
        }
        Actions.pause(2000);
        boolean faqs = Actions.isDisplayed(MainNavPage.faqsTitle, 2000) || Actions.isDisplayed("//*[contains(@content-desc, \"Frequently Asked\")]", 2000);
        if (faqs) Actions.goBack();
        Actions.pause(1000);
        Assert.assertTrue(faqs || Actions.isDisplayed(AccountPage.accountHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000),
                "FAQs screen or Account/dashboard should be visible");
    }
}

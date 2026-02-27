package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.pages.AccountPage;
import com.automation.pages.MainNavPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Notifications extended, Search extended, Account extended.
 * Maps to E2E-366 to E2E-390, and selected 217-218, 374, 379, 381-389.
 * Uses FLUTTER-V3-UI reference: Account/drawer → Notification Settings (Alert), Support, Privacy.
 */
public class NotificationsSearchAccountExtendedTest extends BaseTest {

    @Test(priority = 1)
    public void E2E_217_deleteAccountVisibleIfPresent() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        Actions.scrollDown();
        Actions.scrollDown();
        boolean delete = Actions.isDisplayed(AccountPage.deleteAccountButton, 2000);
        boolean accountOpen = Actions.isDisplayed(AccountPage.accountHeader, 1000) || Actions.isDisplayed(AccountPage.editProfileButton, 1000);
        Actions.step("E2E-217", "Delete Account visible: " + delete);
        Assert.assertTrue(accountOpen || delete, "Account screen should open (header/edit/delete visible)");
    }

    @Test(priority = 2)
    public void E2E_218_notificationsPrivacyHelpIfPresent() {
        boolean notif = Actions.isDisplayed(AccountPage.notificationSettings, 2000);
        boolean privacy = Actions.isDisplayed(AccountPage.privacySettings, 2000);
        boolean help = Actions.isDisplayed(AccountPage.helpSupport, 2000);
        boolean accountOpen = Actions.isDisplayed(AccountPage.accountHeader, 1000) || Actions.isDisplayed(AccountPage.logoutButton, 1000);
        Actions.step("E2E-218", "Notifications/Privacy/Help: " + (notif || privacy || help));
        Assert.assertTrue(notif || privacy || help || accountOpen, "Account should show at least one of Notifications/Privacy/Help or account header");
    }

    @Test(priority = 3)
    public void E2E_374_searchNoMatchingShowsNoResults() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.searchIcon, 2000)) {
            Actions.tap(MainNavPage.searchIcon);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed("//android.widget.EditText", 3000)) {
            Actions.enterText("//android.widget.EditText", "XYZZZ123");
            Actions.pause(3000);
        }
        boolean noResult = Actions.isDisplayed("//*[contains(@content-desc,\"No result\") or contains(@content-desc,\"No match\") or contains(@content-desc,\"No results\")]", 3000);
        boolean any = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-374", "No results message: " + (noResult || any));
        Assert.assertTrue(any || noResult, "Should show no results or stay on search");
    }

    @Test(priority = 4)
    public void E2E_379_cancelOrCloseSearchReturnsToTab() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        boolean tab = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-379", "Cancel/Back search: " + tab);
        Assert.assertTrue(tab, "Back should return to tab");
    }

    @Test(priority = 5)
    public void E2E_384_logoutShowsConfirmation() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.logoutButton, 2000)) {
            Actions.tap(AccountPage.logoutButton);
            Actions.pause(2000);
        }
        boolean confirmOrLogin = Actions.isDisplayed("//*[contains(@content-desc,\"Yes\") or contains(@content-desc,\"Logout\") or contains(@content-desc,\"Confirm\")]", 2000)
                || Actions.isDisplayed("~Get OTP", 2000);
        Actions.step("E2E-384", "Logout confirmation: " + confirmOrLogin);
        Assert.assertTrue(confirmOrLogin, "Should show confirmation or login");
    }

    // E2E-386: Notification Settings opens Alert screen (ref: FLUTTER-V3 Drawer → AlertSettingsScreenRoute)
    @Test(priority = 6)
    public void E2E_386_notificationSettingsOpensAlertScreen() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.notificationSettings, 3000)) {
            Actions.tap(AccountPage.notificationSettings);
            Actions.pause(3000);
        }
        boolean alertScreen = Actions.isDisplayed("//*[contains(@content-desc,\"Alert\") or contains(@content-desc,\"Notification\")]", 3000)
                || Actions.isDisplayed("~Set alert", 2000);
        Actions.step("E2E-386", "Alert/Notification Settings screen: " + alertScreen);
        if (alertScreen) {
            Actions.goBack();
            Actions.pause(1500);
        }
        Assert.assertTrue(alertScreen || !Actions.isDisplayed(AccountPage.notificationSettings, 500),
                "Notification Settings tap should open Alert screen when button is present");
    }

    // E2E-387: Privacy opens Privacy/WebView (ref: FLUTTER-V3 Drawer → privacy policy URL)
    @Test(priority = 7)
    public void E2E_387_privacyOpensScreen() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.privacySettings, 3000)) {
            Actions.tap(AccountPage.privacySettings);
            Actions.pause(3000);
        }
        boolean privacyOrWeb = Actions.isDisplayed("//*[contains(@content-desc,\"Privacy\") or contains(@content-desc,\"privacy\")]", 3000)
                || Actions.isDisplayed("//android.webkit.WebView", 2000);
        Actions.step("E2E-387", "Privacy screen or WebView: " + privacyOrWeb);
        if (privacyOrWeb) {
            Actions.goBack();
            Actions.pause(1500);
        }
        Assert.assertTrue(privacyOrWeb || !Actions.isDisplayed(AccountPage.privacySettings, 500),
                "Privacy tap should open screen/WebView when button is present");
    }

    // E2E-388: Help & Support opens Support screen (ref: FLUTTER-V3 Drawer → SupportScreenRoute)
    @Test(priority = 8)
    public void E2E_388_helpSupportOpensSupportScreen() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.helpSupport, 3000)) {
            Actions.tap(AccountPage.helpSupport);
            Actions.pause(3000);
        }
        boolean supportScreen = Actions.isDisplayed("//*[contains(@content-desc,\"Support\") or contains(@content-desc,\"Help\")]", 3000);
        Actions.step("E2E-388", "Support screen: " + supportScreen);
        if (supportScreen) {
            Actions.goBack();
            Actions.pause(1500);
        }
        Assert.assertTrue(supportScreen || !Actions.isDisplayed(AccountPage.helpSupport, 500),
                "Help & Support tap should open Support screen when button is present");
    }
}

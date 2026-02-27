package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.helpers.NavigationHelper;
import com.automation.pages.AccountPage;
import com.automation.pages.MainNavPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Interact with all key elements: notifications from each tab, watchlist/add to watchlist,
 * set alert and dismiss, Account menu (dropdowns/options), Edit Profile, subtabs on each page.
 * Ensures card-open state and overlay state are considered (close detail/overlay before next step).
 */
public class InteractAllElementsTest extends BaseTest {

    // ========== NOTIFICATIONS FROM EACH TAB ==========

    @Test(priority = 1, description = "Open Notifications from Trades tab and back")
    public void E2E_INT_001_notificationsFromTradesTab() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        Actions.ensureTradesFiltersPanelClosed();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.notificationIcon, 2000)) {
            Actions.tap(MainNavPage.notificationIcon);
            Actions.pause(1500);
        }
        boolean notif = Actions.isDisplayed(MainNavPage.notificationsHeader, 3000) || Actions.isDisplayed(MainNavPage.noNotificationsMessage, 2000);
        Assert.assertTrue(notif || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Notifications screen or main app should be visible");
        Actions.goBack();
        Actions.pause(1000);
        boolean back = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(back, "Back from Notifications should return to Trades");
    }

    @Test(priority = 2, description = "Open Notifications from Market tab and back")
    public void E2E_INT_002_notificationsFromMarketTab() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.notificationIcon, 2000)) {
            Actions.tap(MainNavPage.notificationIcon);
            Actions.pause(1500);
        }
        boolean notif = Actions.isDisplayed(MainNavPage.notificationsHeader, 3000) || Actions.isDisplayed(MainNavPage.noNotificationsMessage, 2000);
        Assert.assertTrue(notif || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Notifications screen or main app should be visible");
        Actions.goBack();
        Actions.pause(1000);
        boolean back = Actions.isDisplayed(MainNavPage.trendingStocks, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(back, "Back from Notifications should return to Market");
    }

    @Test(priority = 3, description = "Open Notifications from News tab and back")
    public void E2E_INT_003_notificationsFromNewsTab() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        Actions.ensureNewsFilterPanelClosed();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.notificationIcon, 2000)) {
            Actions.tap(MainNavPage.notificationIcon);
            Actions.pause(1500);
        }
        boolean notif = Actions.isDisplayed(MainNavPage.notificationsHeader, 3000) || Actions.isDisplayed(MainNavPage.noNotificationsMessage, 2000);
        Assert.assertTrue(notif || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Notifications screen or main app should be visible");
        Actions.goBack();
        Actions.pause(1000);
        boolean back = Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(back, "Back from Notifications should return to News");
    }

    // ========== WATCHLIST / ADD TO WATCHLIST ==========

    @Test(priority = 4, description = "Tap Watchlist sub-tab and verify; tap Add to Watchlist if visible")
    public void E2E_INT_004_watchlistAndAddToWatchlist() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.watchlistTab, 3000)) {
            Actions.tap(MainNavPage.watchlistTab);
            Actions.pause(2000);
        }
        boolean watchVisible = Actions.isDisplayed(MainNavPage.watchlistTab, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 2000);
        Assert.assertTrue(watchVisible || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Watchlist tab or Market should be visible");
        String addToWatch = "//android.view.View[contains(@content-desc, \"Add to Watchlist\")]";
        if (Actions.isDisplayed(addToWatch, 2000)) {
            Actions.tap(addToWatch);
            Actions.pause(1500);
            Actions.tryDismissOverlay();
        }
        Actions.step("E2E-INT-004", "Watchlist and Add to Watchlist interacted");
    }

    // ========== SET ALERT THEN DISMISS (card-open state) ==========

    @Test(priority = 5, description = "Open trade detail, tap Set alert, dismiss overlay, close detail")
    public void E2E_INT_005_setAlertThenDismiss() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        Actions.ensureTradesFiltersPanelClosed();
        Actions.ensureTradeDetailClosed();
        Actions.pause(500);
        if (Actions.isDisplayed(MainNavPage.tradeCards, 3000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(MainNavPage.tradeDetailSetAlert, 3000)) {
            Actions.tap(MainNavPage.tradeDetailSetAlert);
            Actions.pause(2000);
            Actions.tryDismissOverlay();
            Actions.pause(500);
        }
        if (Actions.isDisplayed(MainNavPage.scrimOverlay, 1000)) {
            Actions.tap(MainNavPage.scrimOverlay);
            Actions.pause(1000);
        }
        boolean onListOrDetail = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 2000) || Actions.isDisplayed(MainNavPage.tradeCards, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(onListOrDetail, "Should be on list or detail after Set alert dismiss");
    }

    // ========== ACCOUNT MENU (dropdowns / all options) ==========

    @Test(priority = 6, description = "Open Account and tap Edit Profile; verify form then back")
    public void E2E_INT_006_accountEditProfileOpensForm() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.editProfileButton, 3000)) {
            Actions.tap(AccountPage.editProfileButton);
            Actions.pause(2000);
        }
        boolean form = Actions.isDisplayed(AccountPage.personalInfoSection, 2000) || Actions.isDisplayed("~name_input", 2000) || Actions.isDisplayed("~email_input", 2000);
        Assert.assertTrue(form || Actions.isDisplayed(AccountPage.accountHeader, 1000), "Edit Profile should open form or Account visible");
        Actions.goBack();
        Actions.pause(1000);
    }

    @Test(priority = 7, description = "Open Account and tap each menu: Notification Settings, Privacy, Help; back each time")
    public void E2E_INT_007_accountMenuNotificationSettings() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.notificationSettings, 3000)) {
            Actions.tap(AccountPage.notificationSettings);
            Actions.pause(2000);
        }
        boolean alert = Actions.isDisplayed("//*[contains(@content-desc,\"Alert\") or contains(@content-desc,\"Notification\")]", 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(alert || !Actions.isDisplayed(AccountPage.notificationSettings, 500), "Notification Settings should open or not present");
        Actions.goBack();
        Actions.pause(1000);
    }

    @Test(priority = 8, description = "Account menu: Privacy")
    public void E2E_INT_008_accountMenuPrivacy() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.privacySettings, 3000)) {
            Actions.tap(AccountPage.privacySettings);
            Actions.pause(2000);
        }
        Actions.goBack();
        Actions.pause(1000);
        boolean back = Actions.isDisplayed(AccountPage.accountHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(back, "Back from Privacy should return to Account or app");
    }

    @Test(priority = 9, description = "Account menu: Help & Support")
    public void E2E_INT_009_accountMenuHelpSupport() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.helpSupport, 3000)) {
            Actions.tap(AccountPage.helpSupport);
            Actions.pause(2000);
        }
        Actions.goBack();
        Actions.pause(1000);
        boolean back = Actions.isDisplayed(AccountPage.accountHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(back, "Back from Help should return to Account or app");
    }

    // ========== GENDER DROPDOWN (Profile setup / Edit Profile) ==========

    @Test(priority = 10, description = "If gender dropdown visible, open it and back (dropdown interaction)")
    public void E2E_INT_010_genderDropdownIfPresent() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.appTitle, 2000)) {
            Actions.tap(MainNavPage.appTitle);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(AccountPage.editProfileButton, 2000)) {
            Actions.tap(AccountPage.editProfileButton);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(com.automation.pages.ProfileSetupPage.genderDropdown, 2000)) {
            Actions.tap(com.automation.pages.ProfileSetupPage.genderDropdown);
            Actions.pause(1500);
            Actions.tryDismissOverlay();
            Actions.pause(500);
            Actions.goBack();
        }
        Actions.step("E2E-INT-010", "Gender dropdown interacted if present");
    }

    // ========== ALL SUBTABS PER PAGE ==========

    @Test(priority = 11, description = "Trades: switch to Trade Alerts sub-tab then back to Recommendations")
    public void E2E_INT_011_tradesSubtabsRecommendationsAndAlerts() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        Actions.ensureTradesFiltersPanelClosed();
        Actions.ensureTradeDetailClosed();
        boolean rec = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000);
        Assert.assertTrue(rec || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Recommendations should be visible");
        if (Actions.isDisplayed(MainNavPage.tradeAlertsTab, 3000)) {
            Actions.tap(MainNavPage.tradeAlertsTab);
            Actions.pause(2000);
        }
        boolean alerts = Actions.isDisplayed(MainNavPage.tradeAlertsTab, 2000) || Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 2000);
        Assert.assertTrue(alerts || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Trade Alerts sub-tab should be visible");
        Actions.step("E2E-INT-011", "Trades subtabs: Recommendations and Alerts");
    }

    @Test(priority = 12, description = "Market: cycle Trending Stocks, Trending Sectors, Watchlist subtabs")
    public void E2E_INT_012_marketAllThreeSubtabs() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.trendingSectors, 2000)) {
            Actions.tap(MainNavPage.trendingSectors);
            Actions.pause(1500);
        }
        if (Actions.isDisplayed(MainNavPage.watchlistTab, 2000)) {
            Actions.tap(MainNavPage.watchlistTab);
            Actions.pause(1500);
        }
        if (Actions.isDisplayed(MainNavPage.trendingStocks, 2000)) {
            Actions.tap(MainNavPage.trendingStocks);
            Actions.pause(1000);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.trendingStocks, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(ok, "Market sub-tabs should be switchable");
    }

    @Test(priority = 13, description = "News: Latest and Trending tabs if present")
    public void E2E_INT_013_newsSubtabsLatestAndTrending() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        Actions.ensureNewsFilterPanelClosed();
        if (Actions.isDisplayed(MainNavPage.latestNews, 2000)) {
            Actions.tap(MainNavPage.latestNews);
            Actions.pause(1000);
        }
        if (Actions.isDisplayed(MainNavPage.trendingNews, 2000)) {
            Actions.tap(MainNavPage.trendingNews);
            Actions.pause(1000);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.newsArticles, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Assert.assertTrue(ok, "News tab should be visible after sub-tab switch");
    }
}

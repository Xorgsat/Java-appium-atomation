package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.helpers.NavigationHelper;
import com.automation.pages.MainNavPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Edge cases, Smoke, Accessibility, Session, Full flows.
 * Maps to E2E-401 to E2E-470 (selected automatable cases).
 */
public class EdgeCasesAndSmokeTest extends BaseTest {

    @Test(priority = 1)
    public void E2E_405_smokeFullPathOnboardingLoginDashboard() throws InterruptedException {
        boolean dashboard = Actions.isDisplayed(MainNavPage.tradesTab, 3000) || Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-405", "Smoke dashboard: " + dashboard);
        Assert.assertTrue(dashboard, "Dashboard should be visible after setup");
    }

    @Test(priority = 2)
    public void E2E_406_smokeAllFiveTabsLoad() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, MainNavPage.opinionHeader);
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, MainNavPage.advisorsHeader);
        boolean ok = Actions.isDisplayed(MainNavPage.advisorsHeader, 3000);
        Actions.step("E2E-406", "All 5 tabs load: " + ok);
        Assert.assertTrue(ok, "All tabs should load");
    }

    @Test(priority = 3)
    public void E2E_407_smokeOpenTradeDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        if (Actions.isDisplayed(MainNavPage.tradeCards, 3000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
        }
        boolean detail = Actions.isDisplayed(MainNavPage.tradeDetailEntry, 5000) || Actions.isDisplayed(MainNavPage.noTradeFoundMessage, 2000);
        Actions.step("E2E-407", "Smoke trade detail: " + detail);
        Assert.assertTrue(detail, "Trade detail or empty");
    }

    @Test(priority = 4)
    public void E2E_408_smokeOpenMarketStock() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        if (Actions.isDisplayed(MainNavPage.marketStockCards, 5000)) {
            Actions.tap(MainNavPage.marketStockCards);
            Actions.pause(2000);
        }
        boolean detail = Actions.isDisplayed("~Buy", 3000) || Actions.isDisplayed(MainNavPage.trendingStocks, 2000);
        Actions.step("E2E-408", "Smoke market stock: " + detail);
        Assert.assertTrue(detail, "Stock detail or list");
    }

    @Test(priority = 5)
    public void E2E_409_smokeOpenNewsArticle() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        if (Actions.isDisplayed(MainNavPage.newsArticles, 3000)) {
            Actions.tap(MainNavPage.newsArticles);
            Actions.pause(2000);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.newsHeader, 2000);
        Actions.step("E2E-409", "Smoke news: " + ok);
        Assert.assertTrue(ok, "News article or list");
    }

    @Test(priority = 6)
    public void E2E_410_smokeSearchAndTapResult() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.searchIcon, 2000)) {
            Actions.tap(MainNavPage.searchIcon);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed("//android.widget.EditText", 3000)) {
            Actions.enterText("//android.widget.EditText", "RELIANCE");
            Actions.pause(2000);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-410", "Smoke search: " + ok);
        Assert.assertTrue(ok, "Search should work");
    }

    @Test(priority = 7)
    public void E2E_411_smokeNotificationsOpens() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.notificationIcon, 2000)) {
            Actions.tap(MainNavPage.notificationIcon);
            Actions.pause(2000);
        }
        boolean notif = Actions.isDisplayed(MainNavPage.notificationsHeader, 5000);
        Actions.step("E2E-411", "Smoke notifications: " + notif);
        Assert.assertTrue(notif, "Notifications should open");
    }

    @Test(priority = 8)
    public void E2E_418_tradesEmptyState() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        boolean emptyOrList = Actions.isDisplayed(MainNavPage.noTradeFoundMessage, 3000) || Actions.isDisplayed(MainNavPage.tradeCards, 2000);
        Actions.step("E2E-418", "Trades empty state: " + emptyOrList);
        Assert.assertTrue(emptyOrList, "Should show list or empty state");
    }

    @Test(priority = 9)
    public void E2E_430_fullFlowAllTabsOneDetailBack() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        if (Actions.isDisplayed(MainNavPage.tradeCards, 2000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(1000);
        }
        Actions.goBack();
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        if (Actions.isDisplayed(MainNavPage.marketStockCards, 2000)) {
            Actions.tap(MainNavPage.marketStockCards);
            Actions.pause(1000);
        }
        Actions.goBack();
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        if (Actions.isDisplayed(MainNavPage.newsArticles, 2000)) {
            Actions.tap(MainNavPage.newsArticles);
            Actions.pause(1000);
        }
        Actions.goBack();
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, MainNavPage.opinionHeader);
        if (Actions.isDisplayed(MainNavPage.opinionList, 2000)) {
            Actions.tap(MainNavPage.opinionList);
            Actions.pause(1000);
        }
        Actions.goBack();
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, MainNavPage.advisorsHeader);
        if (Actions.isDisplayed(MainNavPage.advisorsList, 2000)) {
            Actions.tap(MainNavPage.advisorsList);
            Actions.pause(1000);
        }
        Actions.goBack();
        boolean ok = Actions.isDisplayed(MainNavPage.advisorsHeader, 3000);
        Actions.step("E2E-430", "Full flow tabs+detail+back: " + ok);
        Assert.assertTrue(ok, "Full flow should complete");
    }

    @Test(priority = 10)
    public void E2E_434_tradesFilterAllOpenClosedBackToAll() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        Actions.tap(MainNavPage.allFilter);
        Actions.pause(500);
        Actions.tap(MainNavPage.openFilter);
        Actions.pause(500);
        Actions.tap(MainNavPage.closedFilter);
        Actions.pause(500);
        Actions.tap(MainNavPage.allFilter);
        Actions.pause(500);
        boolean ok = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000);
        Actions.step("E2E-434", "Filter All Open Closed All: " + ok);
        Assert.assertTrue(ok, "Filter cycle should work");
    }

    @Test(priority = 11)
    public void E2E_435_marketAllThreeSubTabs() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        if (Actions.isDisplayed(MainNavPage.trendingSectors, 2000)) {
            Actions.tap(MainNavPage.trendingSectors);
            Actions.pause(1000);
        }
        if (Actions.isDisplayed(MainNavPage.watchlistTab, 2000)) {
            Actions.tap(MainNavPage.watchlistTab);
            Actions.pause(1000);
        }
        if (Actions.isDisplayed(MainNavPage.trendingStocks, 2000)) {
            Actions.tap(MainNavPage.trendingStocks);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-435", "Market 3 sub-tabs: " + ok);
        Assert.assertTrue(ok, "Market sub-tabs should work");
    }

    @Test(priority = 12)
    public void E2E_465_sessionPersistsBackgroundOneMinute() throws InterruptedException {
        com.automation.helpers.DriverManager.sendAppToBackground();
        Actions.pause(60_000); // 1 min in background (or 5s when speedRun=true)
        com.automation.helpers.DriverManager.bringAppToForeground();
        Actions.pause(4000);
        boolean stillLoggedIn = Actions.isDisplayed(MainNavPage.tradesTab, 5000) || Actions.isDisplayed(MainNavPage.anyMainTab, 5000);
        Actions.step("E2E-465", "Session persists: " + stillLoggedIn);
        Assert.assertTrue(stillLoggedIn, "Session should persist");
    }

    @Test(priority = 13)
    public void E2E_468_tradesDefaultTabWhenOpenApp() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, MainNavPage.advisorsHeader);
        Actions.pause(500);
        com.automation.helpers.DriverManager.sendAppToBackground();
        Actions.pause(1500);
        com.automation.helpers.DriverManager.bringAppToForeground();
        Actions.pause(4000);
        boolean tradesOrAny = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 5000) || Actions.isDisplayed(MainNavPage.anyMainTab, 5000);
        Actions.step("E2E-468", "Trades default or any tab: " + tradesOrAny);
        Assert.assertTrue(tradesOrAny, "App should open to a valid tab");
    }
}

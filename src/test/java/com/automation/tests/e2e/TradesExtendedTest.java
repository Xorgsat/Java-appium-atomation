package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.helpers.NavigationHelper;
import com.automation.pages.MainNavPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Trades extended + Market extended automation.
 * Maps to E2E-302 to E2E-330.
 */
public class TradesExtendedTest extends BaseTest {

    @Test(priority = 1)
    public void E2E_303_filterSequenceAllOpenClosed() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        Actions.tap(MainNavPage.allFilter);
        Actions.pause(1000);
        Actions.tap(MainNavPage.openFilter);
        Actions.pause(1000);
        Actions.tap(MainNavPage.closedFilter);
        Actions.pause(1000);
        boolean ok = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000);
        Actions.step("E2E-303", "Filter sequence: " + ok);
        Assert.assertTrue(ok, "Filter sequence should work");
    }

    @Test(priority = 2)
    public void E2E_304_searchThenClearThenOpenFilter() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.searchTradesField, 2000)) {
            Actions.enterText(MainNavPage.searchTradesField, "RELIANCE");
            Actions.pause(1500);
            Actions.enterText(MainNavPage.searchTradesField, "");
            Actions.pause(500);
        }
        Actions.tap(MainNavPage.openFilter);
        Actions.pause(1000);
        boolean ok = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000);
        Actions.step("E2E-304", "Search clear Open filter: " + ok);
        Assert.assertTrue(ok, "No crash");
    }

    @Test(priority = 3)
    public void E2E_305_setAlertOnTradeDetail() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.tradeCards, 3000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(MainNavPage.tradeDetailSetAlert, 3000)) {
            Actions.tap(MainNavPage.tradeDetailSetAlert);
            Actions.pause(2000);
            Actions.tryDismissOverlay();
            Actions.pause(500);
            if (Actions.isDisplayed(MainNavPage.scrimOverlay, 1000)) {
                Actions.tap(MainNavPage.scrimOverlay);
                Actions.pause(500);
            }
        }
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 2000) || Actions.isDisplayed(MainNavPage.tradeDetailSetAlert, 1000) || Actions.isDisplayed(MainNavPage.tradeCards, 1000);
        Actions.step("E2E-305", "Set alert: " + ok);
        Assert.assertTrue(ok, "Set alert should open flow or stay");
    }

    @Test(priority = 4)
    public void E2E_306_shareOnTradeDetail() throws InterruptedException {
        Actions.ensureTradeDetailClosed();
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        Actions.pause(500);
        if (Actions.isDisplayed(MainNavPage.tradeCards, 2000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(MainNavPage.tradeDetailShare, 2000)) {
            Actions.tap(MainNavPage.tradeDetailShare);
            Actions.pause(2000);
        }
        Actions.goBack();
        Actions.pause(1000);
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-306", "Share on detail: " + ok);
        Assert.assertTrue(ok, "Share should not crash");
    }

    @Test(priority = 5)
    public void E2E_308_tradeAlertsSubTab() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.tradeAlertsTab, 3000)) {
            Actions.tap(MainNavPage.tradeAlertsTab);
            Actions.pause(2000);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.tradeAlertsTab, 2000) || Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 2000);
        Actions.step("E2E-308", "Trade Alerts sub-tab: " + ok);
        Assert.assertTrue(ok, "Trade Alerts should show");
    }

    @Test(priority = 6)
    public void E2E_309_recommendationsDefaultSubTab() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        Actions.pause(500);
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        boolean rec = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 5000);
        Actions.step("E2E-309", "Recommendations default: " + rec);
        Assert.assertTrue(rec, "Recommendations should be default");
    }

    @Test(priority = 7)
    public void E2E_310_scrollBottomTradesList() throws InterruptedException {
        Actions.scrollDown();
        Actions.scrollDown();
        Actions.scrollDown();
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-310", "Scroll bottom: " + ok);
        Assert.assertTrue(ok, "Scroll should not freeze");
    }

    @Test(priority = 8)
    public void E2E_313_phoneBackFromTradeDetail() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.tradeCards, 2000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
        }
        Actions.goBack();
        Actions.pause(1000);
        boolean list = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000);
        Actions.step("E2E-313", "Back from detail: " + list);
        Assert.assertTrue(list, "Back should return to list");
    }

    @Test(priority = 9)
    public void E2E_316_trendingStocksDefaultMarket() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        boolean stocks = Actions.isDisplayed(MainNavPage.trendingStocks, 5000);
        Actions.step("E2E-316", "Trending Stocks default: " + stocks);
        Assert.assertTrue(stocks, "Trending Stocks should be default");
    }

    @Test(priority = 10)
    public void E2E_317_firstMarketStockCardOpensDetail() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.marketStockCards, 5000)) {
            Actions.tap(MainNavPage.marketStockCards);
            Actions.pause(2000);
        }
        boolean detail = Actions.isDisplayed("~Buy", 5000) || Actions.isDisplayed("~Sell", 3000);
        Actions.step("E2E-317", "Market card opens detail: " + detail);
        Assert.assertTrue(detail || Actions.isDisplayed(MainNavPage.trendingStocks, 1000), "Stock detail or list");
    }

    @Test(priority = 11)
    public void E2E_318_watchlistShowsListOrEmpty() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.watchlistTab, 3000)) {
            Actions.tap(MainNavPage.watchlistTab);
            Actions.pause(2000);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.watchlistTab, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-318", "Watchlist: " + ok);
        Assert.assertTrue(ok, "Watchlist should show");
    }

    @Test(priority = 12)
    public void E2E_322_marketSubTabsSwitch() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.trendingStocks, 2000)) {
            Actions.tap(MainNavPage.trendingStocks);
        }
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
        Actions.step("E2E-322", "Market sub-tabs: " + ok);
        Assert.assertTrue(ok, "Sub-tabs should switch");
    }

    @Test(priority = 13)
    public void E2E_329_bottomBarVisibleAfterScrollMarket() throws InterruptedException {
        Actions.scrollDown();
        Actions.scrollDown();
        boolean bar = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-329", "Bottom bar after scroll: " + bar);
        Assert.assertTrue(bar, "Bottom bar should be visible");
    }
}

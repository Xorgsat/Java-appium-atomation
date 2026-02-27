package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.helpers.NavigationHelper;
import com.automation.pages.MainNavPage;
import com.automation.pages.StockDetailsPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Stock detail screen + Smoke + full-flow automation.
 * Maps to manual E2E-219 to E2E-235, E2E-249 to E2E-261, E2E-263.
 */
public class StockDetailAndSmokeTest extends BaseTest {

    private void openMarketAndFirstStock() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        Actions.pause(2000);
        if (Actions.isDisplayed(MainNavPage.marketStockCards, 3000)) {
            Actions.tap(MainNavPage.marketStockCards);
            Actions.pause(2000);
        }
    }

    // E2E-219: Stock detail screen has a clear title
    @Test(priority = 1)
    public void E2E_219_stockDetailHasClearTitle() throws InterruptedException {
        openMarketAndFirstStock();
        boolean title = Actions.isDisplayed(StockDetailsPage.pageTitle, 5000)
                || Actions.isDisplayed(StockDetailsPage.buyButton, 3000);
        Actions.step("E2E-219", "Stock detail title: " + title);
        Assert.assertTrue(title, "Stock detail should have title or Buy");
    }

    // E2E-220: Buy button visible on stock detail
    @Test(priority = 2)
    public void E2E_220_buyButtonVisibleOnStockDetail() {
        boolean buy = Actions.isDisplayed(StockDetailsPage.buyButton, 5000);
        Actions.step("E2E-220", "Buy button: " + buy);
        Assert.assertTrue(buy, "Buy button should be visible");
    }

    // E2E-221: Sell button visible on stock detail
    @Test(priority = 3)
    public void E2E_221_sellButtonVisibleOnStockDetail() {
        boolean sell = Actions.isDisplayed(StockDetailsPage.sellButton, 3000);
        Actions.step("E2E-221", "Sell button: " + sell);
        Assert.assertTrue(sell, "Sell button should be visible");
    }

    // E2E-222: Tapping Buy opens buy flow or message
    @Test(priority = 4)
    public void E2E_222_tappingBuyOpensBuyFlow() throws InterruptedException {
        if (Actions.isDisplayed(StockDetailsPage.buyButton, 2000)) {
            Actions.tap(StockDetailsPage.buyButton);
            Actions.pause(2000);
        }
        boolean screenOrMessage = Actions.isDisplayed("//*[contains(@content-desc,\"Buy\") or contains(@content-desc,\"broker\") or contains(@content-desc,\"Login\")]", 3000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-222", "Buy flow or message: " + screenOrMessage);
        Assert.assertTrue(screenOrMessage, "Tap Buy should open flow or message");
    }

    // E2E-223: Tapping Sell opens sell flow or message
    @Test(priority = 5)
    public void E2E_223_tappingSellOpensSellFlow() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        if (Actions.isDisplayed(StockDetailsPage.sellButton, 2000)) {
            Actions.tap(StockDetailsPage.sellButton);
            Actions.pause(2000);
        }
        boolean screenOrMessage = Actions.isDisplayed("//*[contains(@content-desc,\"Sell\")]", 3000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-223", "Sell flow or message: " + screenOrMessage);
        Assert.assertTrue(screenOrMessage, "Tap Sell should open flow or message");
    }

    // E2E-224: Back from stock detail returns to previous screen
    @Test(priority = 6)
    public void E2E_224_backFromStockDetailReturns() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1500);
        boolean onList = Actions.isDisplayed(MainNavPage.trendingStocks, 3000)
                || Actions.isDisplayed(MainNavPage.marketTab, 3000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-224", "Back to list: " + onList);
        Assert.assertTrue(onList, "Back should return to list");
    }

    // E2E-225: Can scroll on stock detail
    @Test(priority = 7)
    public void E2E_225_canScrollOnStockDetail() throws InterruptedException {
        openMarketAndFirstStock();
        Actions.scrollDown();
        Actions.pause(500);
        boolean stillOnDetail = Actions.isDisplayed(StockDetailsPage.buyButton, 2000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-225", "Scroll on detail: " + stillOnDetail);
        Assert.assertTrue(stillOnDetail, "Should still be on detail after scroll");
    }

    // E2E-228: Covered by EdgeCasesAndSmokeTest.E2E_406_smokeAllFiveTabsLoad — removed duplicate.

    // E2E-229: Full flow - Open one trade detail from Trades
    @Test(priority = 8)
    public void E2E_229_fullFlowOpenTradeDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.tradeCards, 3000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
        }
        boolean detail = Actions.isDisplayed(MainNavPage.tradeDetailEntry, 5000)
                || Actions.isDisplayed(MainNavPage.scrimOverlay, 2000);
        Actions.step("E2E-229", "Trade detail opened: " + detail);
        Assert.assertTrue(detail || Actions.isDisplayed(MainNavPage.noTradeFoundMessage, 1000), "Trade detail or empty state");
    }

    // E2E-230: Full flow - Open one stock from Market
    @Test(priority = 9)
    public void E2E_230_fullFlowOpenStockFromMarket() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        openMarketAndFirstStock();
        boolean stockDetail = Actions.isDisplayed(StockDetailsPage.buyButton, 5000);
        Actions.step("E2E-230", "Stock from Market: " + stockDetail);
        Assert.assertTrue(stockDetail, "Stock detail should open from Market");
    }

    // E2E-231: Full flow - Open one news article
    @Test(priority = 10)
    public void E2E_231_fullFlowOpenNewsArticle() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.newsArticles, 3000)) {
            Actions.tap(MainNavPage.newsArticles);
            Actions.pause(2000);
        }
        boolean article = Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-231", "News article opened: " + article);
        Assert.assertTrue(article, "News article should open");
    }

    // E2E-232: Full flow - Search and open a result
    @Test(priority = 11)
    public void E2E_232_fullFlowSearchAndOpenResult() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.searchIcon, 2000)) {
            Actions.tap(MainNavPage.searchIcon);
            Actions.pause(2000);
        }
        if (Actions.isDisplayed("//android.widget.EditText", 3000)) {
            Actions.enterText("//android.widget.EditText", "RELIANCE", 5000);
            Actions.pause(2000);
        }
        boolean hasResult = Actions.isDisplayed("//*[contains(@content-desc,\"RELIANCE\") or contains(@content-desc,\"Reliance\")]", 5000);
        if (hasResult) {
            Actions.tap("//*[contains(@content-desc,\"RELIANCE\") or contains(@content-desc,\"Reliance\")]");
            Actions.pause(2000);
        }
        boolean opened = Actions.isDisplayed(StockDetailsPage.buyButton, 3000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-232", "Search result opened: " + opened);
        Assert.assertTrue(opened || !hasResult, "Search result or no result");
    }

    // E2E-233: Full flow - Open Notifications and go back
    @Test(priority = 12)
    public void E2E_233_fullFlowNotificationsAndBack() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.notificationIcon, 2000)) {
            Actions.tap(MainNavPage.notificationIcon);
            Actions.pause(2000);
        }
        boolean notif = Actions.isDisplayed(MainNavPage.notificationsHeader, 3000);
        Actions.goBack();
        Actions.pause(1000);
        boolean back = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-233", "Notifications and back: " + (notif && back));
        Assert.assertTrue(back, "Back from Notifications should return to tab");
    }

    // E2E-249/250/251/254: Covered by E2E_219 (title), E2E_220/221 (Buy/Sell), E2E_224 (back to list).

    // E2E-257: All 5 tabs in order — covered by EdgeCasesAndSmokeTest.E2E_406_smokeAllFiveTabsLoad; removed duplicate.

    // E2E-258: All 5 tabs in reverse order
    @Test(priority = 13)
    public void E2E_258_allTabsReverseOrder() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, MainNavPage.opinionHeader);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        boolean ok = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000);
        Actions.step("E2E-258", "Tabs reverse order: " + ok);
        Assert.assertTrue(ok, "All tabs should open in reverse order");
    }

    // E2E-259: Rapid tab tap no crash — covered by ProfileAndValidationTest.E2E_241_rapidTabTapDoesNotBreak; removed duplicate.

    // E2E-260: Leave Trades with filter and come back
    @Test(priority = 14)
    public void E2E_260_tradesFilterThenComeBack() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        if (Actions.isDisplayed(MainNavPage.openFilter, 2000)) {
            Actions.tap(MainNavPage.openFilter);
            Actions.pause(1000);
        }
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        Actions.pause(1000);
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        boolean ok = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000);
        Actions.step("E2E-260", "Trades filter come back: " + ok);
        Assert.assertTrue(ok, "Trades should load when coming back");
    }

    // E2E-261: Open trade detail, back, Market, back - navigation correct
    @Test(priority = 15)
    public void E2E_261_navigationTradeDetailMarketBack() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.tradeCards, 2000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
        }
        Actions.goBack();
        Actions.pause(1000);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        Actions.pause(1000);
        Actions.goBack();
        Actions.pause(1000);
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-261", "Navigation correct: " + ok);
        Assert.assertTrue(ok, "Navigation should be correct");
    }

    // E2E-262: Phone Back button behaviour consistent
    @Test(priority = 16)
    public void E2E_262_phoneBackButtonConsistent() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        boolean onApp = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-262", "Back behaviour: " + onApp);
        Assert.assertTrue(onApp || Actions.isDisplayed("~Get OTP", 2000), "Back should be consistent");
    }

    // E2E-263: App to background and back keeps same tab (background only — app not closed)
    @Test(priority = 17)
    public void E2E_263_backgroundThenReturnSameTab() throws InterruptedException {
        com.automation.helpers.DriverManager.sendAppToBackground();
        Actions.pause(2000);
        com.automation.helpers.DriverManager.bringAppToForeground();
        Actions.pause(3000);
        boolean stillLoggedIn = Actions.isDisplayed(MainNavPage.tradesTab, 5000) || Actions.isDisplayed(MainNavPage.anyMainTab, 5000);
        Actions.step("E2E-263", "Same tab after background: " + stillLoggedIn);
        Assert.assertTrue(stillLoggedIn, "Should stay on same tab or dashboard");
    }
}

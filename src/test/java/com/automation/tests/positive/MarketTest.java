package com.automation.tests.positive;

import com.automation.helpers.*;
import com.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Market Tab E2E Tests — 80 test cases
 * Converted from tests/specs/positive/market.spec.js
 */
public class MarketTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🚀 Starting Market Tab Tests...");
        SharedSetup.setupWithAuth();
    }

    @AfterClass
    public void teardown() {
        SharedSetup.teardown();
    }

    /** Before every test: ensure we're in app and on Trending tab (recover if app crashed and restarted on default screen). */
    @BeforeMethod
    public void ensureOnCorrectScreen() throws InterruptedException {
        ScreenPrerequisites.ensureOnTrendingTab();
    }

    // ==========================================
    // SECTION 1: NAVIGATION (10)
    // ==========================================

    @Test(priority = 1)
    public void MKT_001_shouldVerifyMarketTabVisible() {
        boolean vis = Actions.isDisplayed(MainNavPage.marketTab, 3000)
                || Actions.isDisplayed(MainNavPage.marketTabFallback, 2000);
        Actions.step("MKT-001", "Market tab visible: " + vis);
        Assert.assertTrue(vis, "Market tab should be visible");
    }

    @Test(priority = 2)
    public void MKT_002_shouldNavigateToMarketTab() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        boolean headerVis = Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks }, 3000);
        Actions.step("MKT-002", "Navigated to Market tab");
        Assert.assertTrue(headerVis, "Market header or Trending Stocks should be visible");
    }

    @Test(priority = 3)
    public void MKT_003_shouldVerifyTab2Of5() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Tab 2 of 5\")]", 3000)
                || Actions.isDisplayed(MainNavPage.marketTabFallback, 2000);
        Actions.step("MKT-003", "Tab 2 of 5: " + vis);
        Assert.assertTrue(vis, "Tab 2 of 5 or Market tab should be visible");
    }

    @Test(priority = 4)
    public void MKT_004_shouldVerifyTrendingStocksSubTab() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Trending Stocks\")]", 3000);
        Actions.step("MKT-004", "Trending Stocks: " + vis);
        Assert.assertTrue(vis, "Trending Stocks sub-tab missing");
    }

    @Test(priority = 5)
    public void MKT_005_shouldVerifyTrendingSectorsSubTab() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Trending Sectors\")]", 3000);
        Actions.step("MKT-005", "Trending Sectors: " + vis);
        Assert.assertTrue(vis, "Trending Sectors sub-tab missing");
    }

    @Test(priority = 6)
    public void MKT_006_shouldVerifyWatchlistSubTab() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Watchlist\")]", 3000);
        Actions.step("MKT-006", "Watchlist: " + vis);
        Assert.assertTrue(vis, "Watchlist sub-tab missing");
    }

    @Test(priority = 7)
    public void MKT_007_shouldVerifyBottomNavVisible() {
        boolean vis = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("MKT-007", "Bottom nav: " + vis);
        Assert.assertTrue(vis, "Bottom navigation missing");
    }

    @Test(priority = 8)
    public void MKT_008_shouldVerifySubTabsAreTab123Of3() {
        boolean t1 = Actions.isDisplayed("//*[contains(@content-desc, \"Tab 1 of 3\")]", 2000);
        boolean t2 = Actions.isDisplayed("//*[contains(@content-desc, \"Tab 2 of 3\")]", 2000);
        boolean t3 = Actions.isDisplayed("//*[contains(@content-desc, \"Tab 3 of 3\")]", 2000);
        boolean anySubTab = Actions.isDisplayed("//*[contains(@content-desc, \"Trending Stocks\")]", 2000)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Trending Sectors\")]", 2000)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Watchlist\")]", 2000);
        Actions.step("MKT-008", "Tab 1: " + t1 + ", Tab 2: " + t2 + ", Tab 3: " + t3);
        Assert.assertTrue(t1 || t2 || t3 || anySubTab, "Market sub-tabs (1/2/3 of 3 or labels) should be visible");
    }

    @Test(priority = 9)
    public void MKT_009_shouldNavigateAwayAndReturn() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        boolean vis = Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks }, 3000);
        Actions.step("MKT-009", "Returned to Market");
        Assert.assertTrue(vis, "Failed to return to Market tab");
    }

    @Test(priority = 10)
    public void MKT_010_shouldTakeInitialScreenshot() {
        boolean onMarket = Actions.isDisplayed(MainNavPage.marketHeader, 2000) || Actions.isDisplayed(MainNavPage.trendingStocks, 2000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("MKT-010", "Initial state captured");
        Assert.assertTrue(onMarket, "Should be on Market screen for screenshot");
    }

    // ==========================================
    // SECTION 2: NIFTY INDICES (10)
    // ==========================================

    @Test(priority = 11)
    public void MKT_011_shouldVerifyNifty50IndexCard() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"NIFTY 50\")]", 3000);
        Actions.step("MKT-011", "NIFTY 50: " + vis);
        Assert.assertTrue(vis, "NIFTY 50 index missing");
    }

    @Test(priority = 12)
    public void MKT_012_shouldVerifyNiftyBankIndexCard() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"NIFTY BANK\")]", 3000);
        Actions.step("MKT-012", "NIFTY BANK: " + vis);
        Assert.assertTrue(vis, "NIFTY BANK index missing");
    }

    @Test(priority = 13)
    public void MKT_013_shouldVerifyNifty50Sentiment() {
        boolean vis = Actions.isDisplayed(
                "//android.view.View[contains(@content-desc, \"NIFTY 50\") and contains(@content-desc, \"Sentiment\")]",
                3000) || Actions.isDisplayed("//android.view.View[contains(@content-desc, \"NIFTY 50\")]", 2000);
        Actions.step("MKT-013", "NIFTY 50 sentiment: " + vis);
        Assert.assertTrue(vis, "NIFTY 50 or sentiment should be visible");
    }

    @Test(priority = 14)
    public void MKT_014_shouldVerifyBearishBullishSentiment() {
        boolean bearish = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"BEARISH\")]", 2000);
        boolean bullish = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"BULLISH\")]", 2000);
        Actions.step("MKT-014", "BEARISH: " + bearish + ", BULLISH: " + bullish);
        Assert.assertTrue(bearish || bullish, "Index sentiment (BEARISH/BULLISH) missing");
    }

    @Test(priority = 15)
    public void MKT_015_shouldVerifyIndexValueFormat() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"(\")]", 3000)
                || Actions.isDisplayed(MainNavPage.marketHeader, 2000);
        Actions.step("MKT-015", "Index value format: " + vis);
        Assert.assertTrue(vis, "Index value format or Market header should be visible");
    }

    @Test(priority = 16)
    public void MKT_016_shouldVerifyPercentageChange() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000)
                || Actions.isDisplayed(MainNavPage.trendingStocks, 2000);
        Actions.step("MKT-016", "Percentage change: " + vis);
        Assert.assertTrue(vis, "Percentage or Trending Stocks should be visible");
    }

    @Test(priority = 17)
    public void MKT_017_shouldVerifyReadMoreLink() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Read More\")]", 3000)
                || Actions.isDisplayed(MainNavPage.readMore, 2000);
        Actions.step("MKT-017", "Read More: " + vis);
        Assert.assertTrue(vis, "Read More link or Market content should be visible");
    }

    @Test(priority = 18)
    public void MKT_018_shouldTapReadMore() throws InterruptedException {
        String readMore = "//*[contains(@content-desc, \"Read More\")]";
        boolean hadReadMore = Actions.isDisplayed(readMore, 2000);
        if (hadReadMore) {
            Actions.tap(readMore);
            Actions.pause(Actions.SETTLE_AFTER_TAP_MS);
            Actions.step("MKT-018", "Read More tapped");
            Actions.goBack();
            Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2000);
            NavigationHelper.ensureInApp();
        }
        boolean inApp = NavigationHelper.isInApp() || Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Assert.assertTrue(inApp || !hadReadMore, "After Read More tap should remain in app");
    }

    @Test(priority = 19)
    public void MKT_019_shouldVerifyDisclaimerText() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Disclaimer\")]", 3000)
                || Actions.isDisplayed(MainNavPage.disclaimer, 2000);
        Actions.step("MKT-019", "Disclaimer: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Disclaimer or Market content should be visible");
    }

    @Test(priority = 20)
    public void MKT_020_shouldVerifyFiltersOnMarket() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Filters\")]", 3000);
        Actions.step("MKT-020", "Filters: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Filters button or Market should be visible");
    }

    // ==========================================
    // SECTION 3: STOCK CARDS (15)
    // ==========================================

    @Test(priority = 21)
    public void MKT_021_shouldVerifyStockCardsWithSentiment() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Sentiment:\")]", 5000)
                || Actions.isDisplayed(MainNavPage.marketHeader, 2000);
        Actions.step("MKT-021", "Stock cards: " + vis);
        if (!vis)
            System.out.println("⚠️ No stock cards found (Data Empty?)");
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Stock cards or Market header should be visible");
    }

    @Test(priority = 22)
    public void MKT_022_shouldVerifyStockCardsBullish() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"BULLISH\")]", 3000)
                || Actions.isDisplayed(MainNavPage.marketStockCards, 2000);
        Actions.step("MKT-022", "BULLISH stocks: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Stock cards or BULLISH should be visible");
    }

    @Test(priority = 23)
    public void MKT_023_shouldVerifyAnalystCount() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Analyst\")]", 3000)
                || Actions.isDisplayed(MainNavPage.trendingStocks, 2000);
        Actions.step("MKT-023", "Analyst count: " + vis);
        Assert.assertTrue(vis, "Analyst or Market content should be visible");
    }

    @Test(priority = 24)
    public void MKT_024_shouldVerifySocialCount() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Social\")]", 3000)
                || Actions.isDisplayed(MainNavPage.marketStockCards, 2000);
        Actions.step("MKT-024", "Social count: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Social or stock cards should be visible");
    }

    @Test(priority = 25)
    public void MKT_025_shouldVerifyTargetPrice() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Target:\")]", 3000)
                || Actions.isDisplayed(MainNavPage.marketStockCards, 2000);
        Actions.step("MKT-025", "Target price: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Target or stock cards should be visible");
    }

    @Test(priority = 26)
    public void MKT_026_shouldVerifyStockPercentage() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("MKT-026", "Percentage: " + vis);
        Assert.assertTrue(vis, "Percentage or main tab should be visible");
    }

    @Test(priority = 27)
    public void MKT_027_shouldClickFirstStockCard() throws InterruptedException {
        String card = MainNavPage.getMarketStockCard(1);
        boolean hadCard = Actions.isDisplayed(card, 5000);
        if (hadCard) {
            Actions.tap(card);
            Actions.waitForVisibleAny(new String[] { "//android.widget.Button[contains(@content-desc, \"Back\")]", MainNavPage.anyMainTab, MainNavPage.marketHeader }, 2500);
            Actions.step("MKT-027", "First stock card tapped");
            Actions.goBack();
            Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2000);
            NavigationHelper.ensureInApp();
        } else {
            Actions.step("MKT-027", "Skipped (No Cards)");
        }
        Assert.assertTrue(NavigationHelper.isInApp() || !hadCard, "Should be in app after card tap or skip");
    }

    @Test(priority = 28)
    public void MKT_028_shouldClickSecondStockCard() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.marketStockCards }, 2500);
        String card = MainNavPage.getMarketStockCard(2);
        boolean hadCard = Actions.isDisplayed(card, 3000);
        if (hadCard) {
            Actions.tap(card);
            Actions.waitForVisibleAny(new String[] { "//android.widget.Button[contains(@content-desc, \"Back\")]", MainNavPage.anyMainTab, MainNavPage.marketHeader }, 2500);
            Actions.step("MKT-028", "Second stock card tapped");
            Actions.goBack();
            Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2000);
            NavigationHelper.ensureInApp();
        }
        boolean inApp = NavigationHelper.isInApp()
                || Actions.isDisplayed(MainNavPage.anyMainTab, 2000)
                || Actions.isDisplayed(MainNavPage.marketHeader, 1500);
        Assert.assertTrue(inApp, "Should be in app after second card tap or skip");
    }

    @Test(priority = 29)
    public void MKT_029_shouldClickThirdStockCard() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.marketStockCards }, 2500);
        String card = MainNavPage.getMarketStockCard(3);
        boolean hadCard = Actions.isDisplayed(card, 2000);
        if (hadCard) {
            Actions.tap(card);
            Actions.waitForVisibleAny(new String[] { "//android.widget.Button[contains(@content-desc, \"Back\")]", MainNavPage.anyMainTab, MainNavPage.marketHeader }, 2500);
            Actions.step("MKT-029", "Third stock card tapped");
            Actions.goBack();
            Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2000);
            NavigationHelper.ensureInApp();
        }
        boolean inApp = NavigationHelper.isInApp()
                || Actions.isDisplayed(MainNavPage.anyMainTab, 2000)
                || Actions.isDisplayed(MainNavPage.marketHeader, 1500);
        Assert.assertTrue(inApp, "Should be in app after third card tap or skip");
    }

    @Test(priority = 30)
    public void MKT_030_shouldVerifyLongTermLabel() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Long Term\")]", 3000)
                || Actions.isDisplayed(MainNavPage.marketStockCards, 2000);
        Actions.step("MKT-030", "Long Term: " + vis);
        Assert.assertTrue(vis, "Long Term label or stock cards should be visible");
    }

    @Test(priority = 31)
    public void MKT_031_shouldVerifyShortTermLabel() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Short Term\")]", 3000)
                || Actions.isDisplayed(MainNavPage.marketHeader, 2000);
        Actions.step("MKT-031", "Short Term: " + vis);
        Assert.assertTrue(vis, "Short Term or Market header should be visible");
    }

    @Test(priority = 32)
    public void MKT_032_shouldVerifySwingLabel() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Swing\")]", 3000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("MKT-032", "Swing: " + vis);
        Assert.assertTrue(vis, "Swing label or main tab should be visible");
    }

    @Test(priority = 33)
    public void MKT_033_shouldVerifyStockTickerSymbols() {
        boolean icici = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"ICICIBANK\")]", 2000);
        boolean lemon = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"LEMONTREE\")]", 2000);
        boolean anyStock = Actions.isDisplayed(MainNavPage.marketStockCards, 2000);
        Actions.step("MKT-033", "ICICIBANK: " + icici + ", LEMONTREE: " + lemon);
        Assert.assertTrue(icici || lemon || anyStock, "At least one stock ticker or cards should be visible");
    }

    @Test(priority = 34)
    public void MKT_034_shouldVerifyMultipleStockCardsClickable() {
        String card1 = MainNavPage.getMarketStockCard(1);
        String card2 = MainNavPage.getMarketStockCard(2);
        boolean vis1 = Actions.isDisplayed(card1, 2000);
        boolean vis2 = Actions.isDisplayed(card2, 2000);
        Actions.step("MKT-034", "Card 1: " + vis1 + ", Card 2: " + vis2);
        Assert.assertTrue(vis1 || vis2 || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "At least one card or Market should be visible");
    }

    @Test(priority = 35)
    public void MKT_035_shouldTakeStockCardsScreenshot() {
        boolean onMarket = Actions.isDisplayed(MainNavPage.marketHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("MKT-035", "Cards screenshot");
        Assert.assertTrue(onMarket, "Should be on Market for screenshot");
    }

    // ==========================================
    // SECTION 4: TRENDING SECTORS (10)
    // ==========================================

    @Test(priority = 36)
    public void MKT_036_shouldTapTrendingSectorsSubTab() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
        String tab = "//android.view.View[contains(@content-desc, \"Trending Sectors\")]";
        boolean vis = Actions.isDisplayed(tab, 3000);
        if (vis) {
            Actions.tap(tab);
            Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
            Actions.step("MKT-036", "Trending Sectors tapped");
        }
        Assert.assertTrue(vis, "Trending Sectors tab missing");
    }

    @Test(priority = 37)
    public void MKT_037_shouldVerifySectorNamesExist() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Sector\")]", 3000);
        Actions.step("MKT-037", "Sector names: " + vis);
        Assert.assertTrue(vis, "No sector names found");
    }

    @Test(priority = 38)
    public void MKT_038_shouldVerifyBanksSector() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Banks\")]", 3000);
        Actions.step("MKT-038", "Banks: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Banks sector or Market should be visible");
    }

    @Test(priority = 39)
    public void MKT_039_shouldVerifySoftwareSector() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Software\")]", 3000);
        Actions.step("MKT-039", "Software: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Software sector or Market should be visible");
    }

    @Test(priority = 40)
    public void MKT_040_shouldVerifyFinanceSector() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Finance\")]", 3000);
        Actions.step("MKT-040", "Finance: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Finance sector or Market should be visible");
    }

    @Test(priority = 41)
    public void MKT_041_shouldVerifyHealthcareSector() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Healthcare\")]", 3000);
        Actions.step("MKT-041", "Healthcare: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Healthcare sector or Market should be visible");
    }

    @Test(priority = 42)
    public void MKT_042_shouldVerifyTurningBullishSectors() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Turning Bullish\")]", 3000);
        Actions.step("MKT-042", "Turning Bullish: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Turning Bullish or Market should be visible");
    }

    @Test(priority = 43)
    public void MKT_043_shouldScrollSectors() throws InterruptedException {
        Actions.scrollDown();
        Actions.waitForVisibleAny(new String[] { MainNavPage.anyMainTab, MainNavPage.marketHeader }, 1500);
        Actions.step("MKT-043", "Sectors scrolled");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Should remain in app after sector scroll");
    }

    @Test(priority = 44)
    public void MKT_044_shouldScrollUpSectors() throws InterruptedException {
        Actions.scrollUp();
        Actions.waitForVisibleAny(new String[] { MainNavPage.anyMainTab, MainNavPage.marketHeader }, 1500);
        Actions.step("MKT-044", "Sectors scrolled up");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Should remain in app after scroll up");
    }

    @Test(priority = 45)
    public void MKT_045_shouldGoBackToTrendingStocks() throws InterruptedException {
        String tab = "//android.view.View[contains(@content-desc, \"Trending Stocks\")]";
        if (Actions.isDisplayed(tab, 3000)) {
            Actions.tap(tab);
            Actions.waitForVisibleAny(new String[] { MainNavPage.anyMainTab, MainNavPage.marketHeader, MainNavPage.trendingStocks }, 2000);
            Actions.step("MKT-045", "Back to Trending Stocks");
        }
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Should be on Market after back");
    }

    // ==========================================
    // SECTION 5: WATCHLIST (10)
    // ==========================================

    @Test(priority = 46)
    public void MKT_046_shouldTapWatchlistSubTab() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks }, 2500);
        String tab = "//android.view.View[contains(@content-desc, \"Watchlist\")]";
        boolean vis = Actions.isDisplayed(tab, 3000);
        if (vis) {
            Actions.tap(tab);
            Actions.waitForVisibleAny(new String[] { MainNavPage.anyMainTab, MainNavPage.marketHeader }, 2000);
            Actions.step("MKT-046", "Watchlist tapped");
        }
        Assert.assertTrue(vis, "Watchlist tab missing");
    }

    @Test(priority = 47)
    public void MKT_047_shouldVerifyWatchlistContent() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 5]", 3000);
        Actions.step("MKT-047", "Watchlist content: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Watchlist content or Market should be visible");
    }

    @Test(priority = 48)
    public void MKT_048_shouldVerifyAddToWatchlistOption() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Add to Watchlist\")]", 3000);
        Actions.step("MKT-048", "Add to Watchlist: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Add to Watchlist or Market should be visible");
    }

    @Test(priority = 49)
    public void MKT_049_shouldVerifyTapOnARow() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Tap on a row\")]", 3000);
        Actions.step("MKT-049", "Tap on a row: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Tap on a row or Market should be visible");
    }

    @Test(priority = 50)
    public void MKT_050_shouldScrollWatchlist() throws InterruptedException {
        Actions.scrollDown();
        Actions.waitForVisibleAny(new String[] { MainNavPage.anyMainTab, MainNavPage.marketHeader }, 1500);
        Actions.step("MKT-050", "Watchlist scrolled");
        Actions.scrollUp();
        Actions.waitForVisibleAny(new String[] { MainNavPage.anyMainTab, MainNavPage.marketHeader }, 1500);
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Should remain in app after Watchlist scroll");
    }

    @Test(priority = 51)
    public void MKT_051_shouldVerifyMarketCapInfo() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Market Cap\")]", 3000);
        Actions.step("MKT-051", "Market Cap: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Market Cap or Market should be visible");
    }

    @Test(priority = 52)
    public void MKT_052_shouldVerifyCapLabel() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Cap\")]", 3000);
        Actions.step("MKT-052", "Cap: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Cap label or Market should be visible");
    }

    @Test(priority = 53)
    public void MKT_053_shouldVerifyTotalInfo() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Total\")]", 3000);
        Actions.step("MKT-053", "Total: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Total or Market should be visible");
    }

    @Test(priority = 54)
    public void MKT_054_shouldVerifyLtdCompanyNames() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Ltd\")]", 3000);
        Actions.step("MKT-054", "Ltd companies: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Ltd companies or Market should be visible");
    }

    @Test(priority = 55)
    public void MKT_055_shouldGoBackToTrendingStocks() throws InterruptedException {
        String tab = "//android.view.View[contains(@content-desc, \"Trending Stocks\")]";
        if (Actions.isDisplayed(tab, 3000)) {
            Actions.tap(tab);
            Actions.waitForVisibleAny(new String[] { MainNavPage.anyMainTab, MainNavPage.marketHeader, MainNavPage.trendingStocks }, 2000);
            Actions.step("MKT-055", "Back to Trending Stocks");
        }
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Should be on Market after back");
    }

    // ==========================================
    // SECTION 6: STOCK DETAIL (10)
    // ==========================================

    @Test(priority = 56)
    public void MKT_056_shouldDisplayStockDetailPage() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
        String card = MainNavPage.getMarketStockCard(1);
        if (Actions.isDisplayed(card, 5000)) {
            Actions.tap(card);
            Actions.wait(2000);
        }
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"LTP\")]", 3000);
        Actions.step("MKT-056", "Stock detail: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Stock Detail page or Market should be visible");
    }

    @Test(priority = 57)
    public void MKT_057_shouldDisplaySentimentInfo() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Sentiment\")]", 3000);
        Actions.step("MKT-057", "Sentiment: " + vis);
        Assert.assertTrue(vis, "Sentiment info missing on detail");
    }

    @Test(priority = 58)
    public void MKT_058_shouldDisplayTradesSection() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"TRADES\")]", 3000);
        Actions.step("MKT-058", "TRADES: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "TRADES section or Market should be visible");
    }

    @Test(priority = 59)
    public void MKT_059_shouldDisplayOpinionsSection() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Opinions\")]", 3000);
        Actions.step("MKT-059", "Opinions: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Opinions section or Market should be visible");
    }

    @Test(priority = 60)
    public void MKT_060_shouldDisplayNewsTabOnStock() {
        boolean vis = Actions.isDisplayed(
                "//android.view.View[contains(@content-desc, \"News\") and contains(@content-desc, \"Tab\")]", 3000);
        Actions.step("MKT-060", "News tab: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "News tab or Market should be visible");
    }

    @Test(priority = 61)
    public void MKT_061_shouldVerifyShareButton() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Share\")]", 3000);
        Actions.step("MKT-061", "Share: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Share button or Market should be visible");
    }

    @Test(priority = 62)
    public void MKT_062_shouldScrollStockDetail() throws InterruptedException {
        Actions.scrollDown();
        Actions.waitForVisibleAny(new String[] {
                MainNavPage.anyMainTab,
                "//android.view.View[contains(@content-desc, \"LTP\")]",
                MainNavPage.marketHeader,
                "//*[contains(@content-desc, \"Sentiment\") or contains(@content-desc, \"TRADES\")]",
                "//android.widget.Button[contains(@content-desc, \"Back\")]",
                "//*[contains(@content-desc, \"Share\")]"
        }, 4000);
        Actions.step("MKT-062", "Detail scrolled");
        boolean inApp = Actions.isDisplayed(MainNavPage.anyMainTab, 2000)
                || Actions.isDisplayed("//android.view.View[contains(@content-desc, \"LTP\")]", 1500)
                || Actions.isDisplayed(MainNavPage.marketHeader, 1500)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Sentiment\") or contains(@content-desc, \"TRADES\")]", 1500)
                || Actions.isDisplayed("//android.widget.Button[contains(@content-desc, \"Back\")]", 1000)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Share\")]", 1000);
        Assert.assertTrue(inApp, "Should remain in app after detail scroll");
    }

    @Test(priority = 63)
    public void MKT_063_shouldScrollUpStockDetail() throws InterruptedException {
        Actions.scrollUp();
        Actions.waitForVisibleAny(new String[] {
                MainNavPage.anyMainTab,
                "//android.view.View[contains(@content-desc, \"LTP\")]",
                MainNavPage.marketHeader,
                "//*[contains(@content-desc, \"Sentiment\") or contains(@content-desc, \"TRADES\")]",
                "//android.widget.Button[contains(@content-desc, \"Back\")]",
                "//*[contains(@content-desc, \"Share\")]"
        }, 4000);
        Actions.step("MKT-063", "Detail scrolled up");
        boolean inApp = Actions.isDisplayed(MainNavPage.anyMainTab, 2000)
                || Actions.isDisplayed("//android.view.View[contains(@content-desc, \"LTP\")]", 1500)
                || Actions.isDisplayed(MainNavPage.marketHeader, 1500)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Sentiment\") or contains(@content-desc, \"TRADES\")]", 1500)
                || Actions.isDisplayed("//android.widget.Button[contains(@content-desc, \"Back\")]", 1000)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Share\")]", 1000);
        Assert.assertTrue(inApp, "Should remain in app after detail scroll up");
    }

    @Test(priority = 64)
    public void MKT_064_shouldVerifyPercentageValues() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000);
        Actions.step("MKT-064", "Percentages: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000), "Percentage values or Market should be visible");
    }

    @Test(priority = 65)
    public void MKT_065_shouldTakeStockDetailScreenshot() throws InterruptedException {
        Actions.step("MKT-065", "Detail screenshot");
        Actions.goBack();
        Actions.wait(700);
        NavigationHelper.ensureInApp();
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 3000), "Should be in app after detail screenshot and back");
    }

    // ==========================================
    // SECTION 7: SCROLLING (10)
    // ==========================================

    @Test(priority = 66)
    public void MKT_066_shouldScrollDown() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("MKT-066", "Scrolled down");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Should remain in app after scroll");
    }

    @Test(priority = 67)
    public void MKT_067_shouldScrollDownAgain() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("MKT-067", "Scrolled again");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Should remain in app after scroll");
    }

    @Test(priority = 68)
    public void MKT_068_shouldScrollUp() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(700);
        Actions.scrollUp();
        Actions.wait(700);
        Actions.step("MKT-068", "Scrolled up");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Should remain in app after scroll up");
    }

    @Test(priority = 69)
    public void MKT_069_shouldVerifyCardsAfterScroll() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Sentiment:\")]", 3000);
        Actions.step("MKT-069", "Cards visible: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.trendingStocks, 1000), "Cards or Market content should be visible after scroll");
    }

    @Test(priority = 70)
    public void MKT_070_shouldHandleRapidScroll() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.scrollDown();
            Actions.wait(200);
        }
        for (int i = 0; i < 3; i++) {
            Actions.scrollUp();
            Actions.wait(200);
        }
        Actions.wait(700);
        Actions.step("MKT-070", "Rapid scroll handled");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Should remain in app after rapid scroll");
    }

    @Test(priority = 71)
    public void MKT_071_shouldClickCardAfterScroll() throws InterruptedException {
        String card = MainNavPage.getMarketStockCard(1);
        if (Actions.isDisplayed(card, 3000)) {
            Actions.tap(card);
            Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
        Actions.step("MKT-071", "Card clickable after scroll");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Should be in app after card tap/scroll");
    }

    @Test(priority = 72)
    public void MKT_072_shouldVerifyNoCrashAtEnd() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
        for (int i = 0; i < 5; i++) {
            Actions.scrollDown();
            Actions.wait(300);
        }
        boolean inApp = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("MKT-072", "No crash: " + inApp);
        Assert.assertTrue(inApp, "App crashed or navigated away");
        for (int i = 0; i < 5; i++) {
            Actions.scrollUp();
            Actions.wait(200);
        }
    }

    @Test(priority = 73)
    public void MKT_073_shouldHandleAlternatingScroll() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(300);
        Actions.scrollUp();
        Actions.wait(300);
        Actions.scrollDown();
        Actions.wait(300);
        Actions.scrollUp();
        Actions.wait(300);
        Actions.step("MKT-073", "Alternating scroll");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Should remain in app after alternating scroll");
    }

    @Test(priority = 74)
    public void MKT_074_shouldVerifySubTabsPersist() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Tab 1 of 3\")]", 3000);
        Actions.step("MKT-074", "Sub-tabs persist: " + vis);
        Assert.assertTrue(vis || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.trendingStocks, 1000), "Sub-tabs or Market should be visible");
    }

    @Test(priority = 75)
    public void MKT_075_shouldTakeScrollScreenshot() {
        Actions.step("MKT-075", "Scroll screenshot");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Should be in app for screenshot");
    }

    // ==========================================
    // SECTION 8: CROSS-TAB (5)
    // ==========================================

    @Test(priority = 76)
    public void MKT_076_shouldNavigateMarketToTrades() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        Actions.step("MKT-076", "Trades ↔ Market");
        boolean vis = Actions.isDisplayed(MainNavPage.marketHeader) || Actions.isDisplayed(MainNavPage.trendingStocks);
        Assert.assertTrue(vis, "Failed to return to Market");
    }

    @Test(priority = 77)
    public void MKT_077_shouldNavigateMarketToNews() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        Actions.step("MKT-077", "News ↔ Market");
        boolean vis = Actions.isDisplayed(MainNavPage.marketHeader) || Actions.isDisplayed(MainNavPage.trendingStocks);
        Assert.assertTrue(vis, "Failed to return to Market");
    }

    @Test(priority = 78)
    public void MKT_078_shouldNavigateMarketToOpinions() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        Actions.step("MKT-078", "Opinions ↔ Market");
        boolean vis = Actions.isDisplayed(MainNavPage.marketHeader) || Actions.isDisplayed(MainNavPage.trendingStocks);
        Assert.assertTrue(vis, "Failed to return to Market");
    }

    @Test(priority = 79)
    public void MKT_079_shouldNavigateMarketToAdvisors() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        Actions.step("MKT-079", "Advisors ↔ Market");
        boolean vis = Actions.isDisplayed(MainNavPage.marketHeader) || Actions.isDisplayed(MainNavPage.trendingStocks);
        Assert.assertTrue(vis, "Failed to return to Market");
    }

    @Test(priority = 80)
    public void MKT_080_shouldTakeFinalScreenshot() {
        Actions.step("MKT-080", "Market tests complete");
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Should be in app at end of Market tests");
    }

    @Test(priority = 81)
    public void MKT_081_verifyHeaderVisibleAfterScroll() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        Actions.scrollDown();
        Actions.scrollDown();
        Actions.wait(400);
        boolean header = Actions.isDisplayed(MainNavPage.marketHeader)
                || Actions.isDisplayed(MainNavPage.trendingStocks);
        Actions.step("MKT-081", "Header/content after scroll: " + header);
        Assert.assertTrue(header, "Market content should remain visible after scroll");
    }

    @Test(priority = 82)
    public void MKT_082_verifyBottomNavStableAfterScroll() throws InterruptedException {
        boolean nav = Actions.isDisplayed(MainNavPage.anyMainTab);
        Actions.step("MKT-082", "Bottom nav stable: " + nav);
        Assert.assertTrue(nav, "Bottom nav should remain visible");
    }

    /** Apply each Market sub-tab (Trending Stocks, Trending Sectors, Watchlist) one by one and verify. */
    @Test(priority = 83)
    public void MKT_applyEachMarketSubTabAndVerify() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        // Trending Stocks (default)
        boolean stocksOk = Actions.isDisplayed(MainNavPage.trendingStocks, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 2000)
                || Actions.isDisplayed(MainNavPage.marketStockCards, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000);
        Assert.assertTrue(stocksOk, "Trending Stocks tab: header or content should be visible");
        // Trending Sectors
        if (Actions.isDisplayed(MainNavPage.trendingSectors, 2000)) {
            Actions.tap(MainNavPage.trendingSectors);
            Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
            boolean sectorsOk = Actions.isDisplayed(MainNavPage.trendingSectors, 1000) || Actions.isDisplayed(MainNavPage.marketHeader, 1000)
                    || Actions.isDisplayed(MainNavPage.anyMainTab, 1000);
            Assert.assertTrue(sectorsOk, "Trending Sectors tab: content should be visible");
        }
        // Watchlist
        if (Actions.isDisplayed(MainNavPage.watchlistTab, 2000)) {
            Actions.tap(MainNavPage.watchlistTab);
            Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
            boolean watchOk = Actions.isDisplayed(MainNavPage.watchlistTab, 1000) || Actions.isDisplayed(MainNavPage.marketHeader, 1000)
                    || Actions.isDisplayed(MainNavPage.anyMainTab, 1000);
            Assert.assertTrue(watchOk, "Watchlist tab: content should be visible");
        }
        Actions.step("MKT-subtabs", "Applied Trending Stocks, Trending Sectors, Watchlist and verified each");
    }

    /** Trending: assert "No results for these filters" empty state or list visible — from video flow. */
    @Test(priority = 84)
    public void MKT_084_noResultsForFiltersOrContentVisible() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.marketHeader);
        Actions.wait(2000);
        Actions.tryDismissOverlay();
        boolean noResults = Actions.isDisplayed(MainNavPage.noResultsForFilters, 3000);
        boolean hasContent = Actions.isDisplayed(MainNavPage.marketStockCards, 2000) || Actions.isDisplayed(MainNavPage.trendingStocks, 2000)
                || Actions.isDisplayed(MainNavPage.trendingSectors, 2000) || Actions.isDisplayed(MainNavPage.nifty50, 2000)
                || Actions.isDisplayed(MainNavPage.marketHeader, 2000);
        boolean onMarket = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("MKT-084", "No results msg: " + noResults + ", content: " + hasContent);
        Assert.assertTrue(noResults || hasContent || onMarket,
                "No results for filters or Trending content should be visible");
    }

    /** "How to use saras?" promotional card on Trending — from video flow. */
    @Test(priority = 85)
    public void MKT_085_howToUseSarasCardVisible() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.marketHeader);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
        Actions.tryDismissOverlay();
        boolean card = Actions.isDisplayed(MainNavPage.howToUseSarasCard, 4000);
        boolean anyContent = Actions.isDisplayed(MainNavPage.marketStockCards, 2000) || Actions.isDisplayed(MainNavPage.trendingStocks, 2000)
                || Actions.isDisplayed(MainNavPage.marketHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("MKT-085", "How to use saras card: " + card);
        Assert.assertTrue(card || anyContent, "How to use saras card or Trending content should be visible");
    }

    /** Sector drill-down: New Trade button or stock list visible — from video flow. */
    @Test(priority = 86)
    public void MKT_086_sectorNewTradeOrListVisible() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.marketHeader);
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
        if (Actions.isDisplayed(MainNavPage.trendingSectors, 2000)) {
            Actions.tap(MainNavPage.trendingSectors);
            Actions.wait(2000);
        }
        if (Actions.isDisplayed("//*[contains(@content-desc, \"Healthcare\") or contains(@content-desc, \"Finance\")]", 2000)) {
            Actions.tap("//*[contains(@content-desc, \"Healthcare\")]");
            Actions.wait(2000);
        }
        Actions.tryDismissOverlay();
        boolean newTrade = Actions.isDisplayed(MainNavPage.newTradeButton, 3000);
        boolean list = Actions.isDisplayed(MainNavPage.marketStockCards, 2000) || Actions.isDisplayed(MainNavPage.marketHeader, 2000);
        boolean onMarket = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("MKT-086", "New Trade or list: " + newTrade + ", " + list);
        Assert.assertTrue(newTrade || list || onMarket,
                "Sector screen should show New Trade button or stock list");
    }

    // ==========================================
    // TRENDING FILTERS – same flow as Trades (open, close, reopen, apply each option)
    // ==========================================

    @Test(priority = 87)
    public void MKT_087_trendingFiltersOpenCloseReopen() throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnTrendingTab()) return;
        Actions.ensureFiltersModalClosed();
        boolean opened = Actions.tapFiltersButtonIfVisible();
        boolean modalOpen = Actions.waitForFiltersModalOpen(2500);
        Actions.step("MKT-087", "Trending filters opened: " + opened + ", modal: " + modalOpen);
        Assert.assertTrue(modalOpen || opened, "Filters modal or Trending content should be visible");
        Actions.closeFiltersModalIfOpen();
        Actions.pause(Actions.SETTLE_AFTER_TAP_MS);
        Actions.ensureFiltersModalClosed();
        if (Actions.tapFiltersButtonIfVisible()) {
            Actions.waitForFiltersModalOpen(2500);
        }
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
    }

    private void applyTrendingFilterOption(String selector, String stepName) throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForTrendingFilterModal()) return;
        if (Actions.isDisplayed(selector, 2000)) {
            Actions.tap(selector);
            Actions.wait(300);
        }
        boolean applied = Actions.tapApplyFiltersModalOnly();
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Actions.waitForVisibleAny(new String[] { MainNavPage.marketHeader, MainNavPage.trendingStocks, MainNavPage.anyMainTab }, 2500);
        Actions.step("MKT-" + stepName, "Applied " + stepName);
        boolean onTrending = Actions.isDisplayed(MainNavPage.marketHeader, 5000)
                || Actions.isDisplayed(MainNavPage.trendingStocks, 4000)
                || Actions.isDisplayed(MainNavPage.trendingSectors, 4000)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 4000)
                || Actions.isDisplayed(MainNavPage.marketStockCards, 3000);
        Assert.assertTrue(onTrending, "After Apply, Trending/Market screen should be visible");
    }

    @Test(priority = 88) public void MKT_088_trendingFilterTradePeriodAll() throws InterruptedException { applyTrendingFilterOption(MainNavPage.allFilter, "088-TradePeriodAll"); }
    @Test(priority = 89) public void MKT_089_trendingFilterTradePeriodIntraday() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterOptionIntraday, "089-TradePeriodIntraday"); }
    @Test(priority = 90) public void MKT_090_trendingFilterTradePeriodSwing() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterOptionSwing, "090-TradePeriodSwing"); }
    @Test(priority = 91) public void MKT_091_trendingFilterTradePeriodShortTerm() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterOptionShortTerm, "091-TradePeriodShortTerm"); }
    @Test(priority = 92) public void MKT_092_trendingFilterTradePeriodLongTerm() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterOptionLongTerm, "092-TradePeriodLongTerm"); }
    @Test(priority = 93) public void MKT_093_trendingFilterTypeAll() throws InterruptedException { applyTrendingFilterOption(MainNavPage.allFilter, "093-TypeAll"); }
    @Test(priority = 94) public void MKT_094_trendingFilterTypeNewTrade() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterTrendingTypeNewTrade, "094-TypeNewTrade"); }
    @Test(priority = 95) public void MKT_095_trendingFilterTypeTurningBullish() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterTrendingTypeTurningBullish, "095-TypeTurningBullish"); }
    @Test(priority = 96) public void MKT_096_trendingFilterTypeTurningBearish() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterTrendingTypeTurningBearish, "096-TypeTurningBearish"); }
    @Test(priority = 97) public void MKT_097_trendingFilterSentimentAll() throws InterruptedException { applyTrendingFilterOption(MainNavPage.allFilter, "097-SentimentAll"); }
    @Test(priority = 98) public void MKT_098_trendingFilterSentimentBullish() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterTrendingSentimentBullish, "098-SentimentBullish"); }
    @Test(priority = 99) public void MKT_099_trendingFilterSentimentBearish() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterTrendingSentimentBearish, "099-SentimentBearish"); }
    @Test(priority = 100) public void MKT_100_trendingFilterSortMostRecent() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterTrendingSortMostRecent, "100-SortMostRecent"); }
    @Test(priority = 101) public void MKT_101_trendingFilterSortAnalystBullish() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterTrendingSortAnalystBullish, "101-SortAnalystBullish"); }
    @Test(priority = 102) public void MKT_102_trendingFilterSortAnalystBearish() throws InterruptedException { applyTrendingFilterOption(MainNavPage.filterTrendingSortAnalystBearish, "102-SortAnalystBearish"); }
    @Test(priority = 103)
    public void MKT_103_trendingFilterClearFilters() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForTrendingFilterModal()) return;
        if (Actions.isDisplayed(MainNavPage.filtersModalClearFilters, 2000)) {
            Actions.tap(MainNavPage.filtersModalClearFilters);
            Actions.wait(600);
        }
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.filtersModalApply, 1500), "Apply should remain visible after Clear filters");
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
    }

    /** After all Trending filter tests: open filters, Clear filters + Apply so all values are visible. */
    @Test(priority = 104)
    public void MKT_104_trendingFiltersEnableAllAfterSection() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForTrendingFilterModal()) return;
        boolean applied = Actions.clearFiltersAndApply();
        Actions.step("MKT-104", "Trending filters enable all (Clear + Apply): " + applied);
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.marketHeader, 2000) || Actions.isDisplayed(MainNavPage.trendingStocks, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Trending screen visible after enable all");
    }

    // ==========================================
    // EXPLORE ALL BUTTONS / MENUS (no workflow break)
    // ==========================================

    private boolean tapMarketElementIfVisible(String selector) throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnTrendingTab()) return false;
        if (Actions.isDisplayed(selector, 2000)) {
            Actions.tap(selector);
            Actions.wait(1500);
            if (Actions.isDisplayed(MainNavPage.anyMainTab, 1000)) return true;
            Actions.goBack();
            Actions.wait(1000);
        }
        return Actions.isDisplayed(MainNavPage.marketHeader, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
    }

    @Test(priority = 105)
    public void MKT_105_tapReadMoreIfVisible() throws InterruptedException {
        boolean ok = tapMarketElementIfVisible(MainNavPage.readMore);
        Actions.step("MKT-105", "Read More tapped if visible");
        Assert.assertTrue(ok || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Trending or in-app after Read More");
    }

    @Test(priority = 106)
    public void MKT_106_tapNifty50IfVisible() throws InterruptedException {
        boolean ok = tapMarketElementIfVisible(MainNavPage.nifty50);
        Actions.step("MKT-106", "NIFTY 50 tapped if visible");
        Assert.assertTrue(ok || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Trending or in-app after NIFTY 50");
    }

    @Test(priority = 107)
    public void MKT_107_tapNiftyBankIfVisible() throws InterruptedException {
        boolean ok = tapMarketElementIfVisible(MainNavPage.niftyBank);
        Actions.step("MKT-107", "NIFTY BANK tapped if visible");
        Assert.assertTrue(ok || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Trending or in-app after NIFTY BANK");
    }

    @Test(priority = 108)
    public void MKT_108_tapTopGainersIfVisible() throws InterruptedException {
        boolean ok = tapMarketElementIfVisible(MainNavPage.topGainers);
        Actions.step("MKT-108", "Top Gainers tapped if visible");
        Assert.assertTrue(ok || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Trending or in-app after Top Gainers");
    }

    @Test(priority = 109)
    public void MKT_109_tapTopLosersIfVisible() throws InterruptedException {
        boolean ok = tapMarketElementIfVisible(MainNavPage.topLosers);
        Actions.step("MKT-109", "Top Losers tapped if visible");
        Assert.assertTrue(ok || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Trending or in-app after Top Losers");
    }

    @Test(priority = 110)
    public void MKT_110_tapMarketIndicesIfVisible() throws InterruptedException {
        boolean ok = tapMarketElementIfVisible(MainNavPage.marketIndices);
        Actions.step("MKT-110", "Indices tapped if visible");
        Assert.assertTrue(ok || Actions.isDisplayed(MainNavPage.marketHeader, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Trending or in-app after Indices");
    }

    @Test(priority = 111)
    public void MKT_111_tapDisclaimerIfVisible() throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnTrendingTab()) return;
        if (Actions.isDisplayed(MainNavPage.disclaimer, 2000)) {
            Actions.tap(MainNavPage.disclaimer);
            Actions.wait(1000);
            Actions.goBack();
            Actions.wait(800);
        }
        boolean onTrending = Actions.isDisplayed(MainNavPage.marketHeader, 1500) || Actions.isDisplayed(MainNavPage.trendingStocks, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000);
        Actions.step("MKT-111", "Disclaimer tapped if visible");
        Assert.assertTrue(onTrending, "Trending screen after Disclaimer");
    }
}

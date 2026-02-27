package com.automation.tests.positive;

import com.automation.helpers.*;
import com.automation.pages.*;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.*;

import java.io.*;
import java.nio.file.*;

/**
 * Element Discovery Script — dumps page source XML and screenshots for each tab
 * Converted from tests/specs/positive/discover_elements.spec.js
 */
public class DiscoverElementsTest {

    private static final String OUTPUT_DIR = System.getProperty("user.dir") + File.separator + "element_dumps";

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🔍 Starting Element Discovery...");
        SharedSetup.setupWithAuth();
        File dir = new File(OUTPUT_DIR);
        if (!dir.exists())
            dir.mkdirs();
    }

    @AfterClass
    public void teardown() {
        SharedSetup.teardown();
    }

    private void dumpPageSource(String label) {
        try {
            AndroidDriver driver = DriverManager.getDriver();
            String source = driver.getPageSource();
            Path filePath = Paths.get(OUTPUT_DIR, label + ".xml");
            Files.writeString(filePath, source);
            System.out.println("📄 Page source dumped: " + filePath);
            Actions.takeScreenshot("discover_" + label);
        } catch (Exception e) {
            System.out.println("⚠️ Dump failed for " + label + ": " + e.getMessage());
        }
    }

    // ==========================================
    // TRADES TAB DISCOVERY
    // ==========================================

    @Test(priority = 1)
    public void DISC_001_tradesTabInitialView() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.tradesTab, 5000)) {
            Actions.tap(MainNavPage.tradesTab);
            Actions.wait(3000);
        }
        dumpPageSource("trades_01_initial");
    }

    @Test(priority = 2)
    public void DISC_002_tradesTabScrolledDown() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("trades_02_scrolled_down");
    }

    @Test(priority = 3)
    public void DISC_003_tradesTabScrolledDown2() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("trades_03_scrolled_down_2");
    }

    @Test(priority = 4)
    public void DISC_004_tradesTabScrollBackUp() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(1000);
        Actions.scrollUp();
        Actions.wait(1000);
        dumpPageSource("trades_04_scrolled_up");
    }

    @Test(priority = 5)
    public void DISC_005_tradesAlertsTab() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.tradeAlertsTab, 3000)) {
            Actions.tap(MainNavPage.tradeAlertsTab);
            Actions.wait(2000);
            dumpPageSource("trades_05_alerts_tab");
        } else {
            System.out.println("⚠️ Trade Alerts tab not found");
        }
    }

    @Test(priority = 6)
    public void DISC_006_tradesAlertsScrolled() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("trades_06_alerts_scrolled");
    }

    @Test(priority = 7)
    public void DISC_007_tradesBackToRecommendations() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 3000)) {
            Actions.tap(MainNavPage.tradeRecommendationsHeader);
            Actions.wait(2000);
        }
        dumpPageSource("trades_07_recommendations");
    }

    @Test(priority = 8)
    public void DISC_008_tradesOpenFilter() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.openFilter, 3000)) {
            Actions.tap(MainNavPage.openFilter);
            Actions.wait(2000);
            dumpPageSource("trades_08_open_filter");
        }
    }

    @Test(priority = 9)
    public void DISC_009_tradesClosedFilter() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.closedFilter, 3000)) {
            Actions.tap(MainNavPage.closedFilter);
            Actions.wait(2000);
            dumpPageSource("trades_09_closed_filter");
        }
    }

    @Test(priority = 10)
    public void DISC_010_tradesAllFilterReset() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.allFilter, 3000)) {
            Actions.tap(MainNavPage.allFilter);
            Actions.wait(2000);
            dumpPageSource("trades_10_all_filter");
        }
    }

    @Test(priority = 11)
    public void DISC_011_tradesClickFirstItem() throws InterruptedException {
        String firstItem = MainNavPage.getMarketStockCard(1);
        if (Actions.isDisplayed(firstItem, 3000)) {
            Actions.tap(firstItem);
            Actions.wait(3000);
            dumpPageSource("trades_11_trade_detail");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("trades_11b_trade_detail_scrolled");
            Actions.goBack();
            Actions.wait(2000);
        }
    }

    @Test(priority = 12)
    public void DISC_012_tradesNotifications() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.notificationIcon, 3000)) {
            Actions.tap(MainNavPage.notificationIcon);
            Actions.wait(3000);
            dumpPageSource("trades_12_notifications");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("trades_12b_notifications_scrolled");
            Actions.goBack();
            Actions.wait(2000);
        }
    }

    @Test(priority = 13)
    public void DISC_013_tradesSearch() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.searchTradesField, 3000)) {
            Actions.tap(MainNavPage.searchTradesField);
            Actions.wait(3000);
            dumpPageSource("trades_13_search");
            Actions.goBack();
            Actions.wait(2000);
        }
    }

    // ==========================================
    // MARKET TAB DISCOVERY
    // ==========================================

    @Test(priority = 20)
    public void DISC_020_marketTabNavigate() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.trendingStocks);
        Actions.wait(2000);
        dumpPageSource("market_01_initial");
    }

    @Test(priority = 21)
    public void DISC_021_marketScrolled() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("market_02_scrolled");
    }

    @Test(priority = 22)
    public void DISC_022_marketScrolledFurther() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("market_03_scrolled_2");
    }

    @Test(priority = 23)
    public void DISC_023_marketTrendingSectors() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(1000);
        Actions.scrollUp();
        Actions.wait(1000);
        if (Actions.isDisplayed(MainNavPage.trendingSectors, 3000)) {
            Actions.tap(MainNavPage.trendingSectors);
            Actions.wait(2000);
            dumpPageSource("market_04_sectors");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("market_04b_sectors_scrolled");
        }
    }

    @Test(priority = 24)
    public void DISC_024_marketClickStockItem() throws InterruptedException {
        String trendingStocks = "//android.view.View[contains(@content-desc, \"Trending Stocks\")]";
        if (Actions.isDisplayed(trendingStocks, 3000)) {
            Actions.tap(trendingStocks);
            Actions.wait(2000);
        }
        String firstStock = MainNavPage.getMarketStockCard(1);
        if (Actions.isDisplayed(firstStock, 3000)) {
            Actions.tap(firstStock);
            Actions.wait(3000);
            dumpPageSource("market_08_stock_detail");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("market_08b_stock_detail_scrolled");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("market_08c_stock_detail_scrolled_2");
            Actions.goBack();
            Actions.wait(2000);
        }
    }

    // ==========================================
    // NEWS TAB DISCOVERY
    // ==========================================

    @Test(priority = 30)
    public void DISC_030_newsTabNavigate() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(2000);
        dumpPageSource("news_01_initial");
    }

    @Test(priority = 31)
    public void DISC_031_newsScrolled() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("news_02_scrolled");
    }

    @Test(priority = 32)
    public void DISC_032_newsScrolledFurther() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("news_03_scrolled_2");
    }

    @Test(priority = 33)
    public void DISC_033_newsClickItem() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(1000);
        Actions.scrollUp();
        Actions.wait(1000);
        String firstNews = MainNavPage.getNewsArticle(1);
        if (Actions.isDisplayed(firstNews, 3000)) {
            Actions.tap(firstNews);
            Actions.wait(3000);
            dumpPageSource("news_06_detail");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("news_06b_detail_scrolled");
            Actions.goBack();
            Actions.wait(2000);
        }
    }

    // ==========================================
    // OPINION TAB DISCOVERY
    // ==========================================

    @Test(priority = 40)
    public void DISC_040_opinionTabNavigate() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(2000);
        dumpPageSource("opinion_01_initial");
    }

    @Test(priority = 41)
    public void DISC_041_opinionScrolled() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("opinion_02_scrolled");
    }

    @Test(priority = 42)
    public void DISC_042_opinionScrolledFurther() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("opinion_03_scrolled_2");
    }

    @Test(priority = 43)
    public void DISC_043_opinionClickFirstItem() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(1000);
        Actions.scrollUp();
        Actions.wait(1000);
        Actions.scrollUp();
        Actions.wait(1000);
        String firstItem = MainNavPage.getMarketStockCard(1);
        if (Actions.isDisplayed(firstItem, 3000)) {
            Actions.tap(firstItem);
            Actions.wait(3000);
            dumpPageSource("opinion_05_detail");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("opinion_05b_detail_scrolled");
            Actions.goBack();
            Actions.wait(2000);
        }
    }

    // ==========================================
    // ADVISORS TAB DISCOVERY
    // ==========================================

    @Test(priority = 50)
    public void DISC_050_advisorsTabNavigate() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(2000);
        dumpPageSource("advisors_01_initial");
    }

    @Test(priority = 51)
    public void DISC_051_advisorsScrolled() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("advisors_02_scrolled");
    }

    @Test(priority = 52)
    public void DISC_052_advisorsScrolledFurther() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(2000);
        dumpPageSource("advisors_03_scrolled_2");
    }

    @Test(priority = 53)
    public void DISC_053_advisorsClickFirst() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(1000);
        Actions.scrollUp();
        Actions.wait(1000);
        String firstAdvisor = MainNavPage.getAdvisorCard(1);
        if (Actions.isDisplayed(firstAdvisor, 3000)) {
            Actions.tap(firstAdvisor);
            Actions.wait(3000);
            dumpPageSource("advisors_04_detail");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("advisors_04b_detail_scrolled");
            Actions.scrollDown();
            Actions.wait(1000);
            dumpPageSource("advisors_04c_detail_scrolled_2");
            Actions.goBack();
            Actions.wait(2000);
        }
    }
}

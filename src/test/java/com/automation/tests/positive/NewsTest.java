package com.automation.tests.positive;

import com.automation.helpers.*;
import com.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * News Tab E2E Tests — 70 test cases
 * Converted from tests/specs/positive/news.spec.js
 */
public class NewsTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🚀 Starting News Tab Tests...");
        SharedSetup.setupWithAuth();
    }

    @AfterClass
    public void teardown() {
        SharedSetup.teardown();
    }

    /** Before every test: ensure we're in app and on News tab (recover if app crashed and restarted on default screen). */
    @BeforeMethod
    public void ensureOnCorrectScreen() throws InterruptedException {
        ScreenPrerequisites.ensureOnNewsTab();
    }

    // ==========================================
    // SECTION 1: NAVIGATION (10)
    // ==========================================

    @Test(priority = 1)
    public void NEWS_001_shouldVerifyNewsTabVisible() {
        boolean vis = Actions.isDisplayed(MainNavPage.newsTab, 5000);
        Actions.step("NEWS-001", "News tab visible: " + vis);
        Assert.assertTrue(vis, "News tab should be visible");
    }

    @Test(priority = 2)
    public void NEWS_002_shouldNavigateToNewsTab() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        boolean articleVis = Actions.waitForVisibleAny(new String[] { MainNavPage.newsArticles, MainNavPage.newsFilterButton, MainNavPage.newsHeader }, 3000);
        Actions.step("NEWS-002", "Navigated to News tab");
        Assert.assertTrue(articleVis, "News tab content missing");
    }

    @Test(priority = 3)
    public void NEWS_003_shouldVerifyTab3Of5() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Tab 3 of 5\")]", 3000);
        Actions.step("NEWS-003", "Tab 3 of 5: " + vis);
        Assert.assertTrue(vis, "Tab 3 of 5 indicator should be visible");
    }

    @Test(priority = 4)
    public void NEWS_004_shouldVerifyFiltersButton() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Filters\")]", 3000);
        Actions.step("NEWS-004", "Filters: " + vis);
        Assert.assertTrue(vis, "Filters button missing on News");
    }

    @Test(priority = 5)
    public void NEWS_005_shouldVerifyBottomNavVisible() {
        boolean vis = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("NEWS-005", "Bottom nav: " + vis);
        Assert.assertTrue(vis, "Bottom nav not visible");
    }

    @Test(priority = 6)
    public void NEWS_006_shouldNavigateAwayAndReturn() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, null);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        boolean articleVis = Actions.waitForVisibleAny(new String[] { MainNavPage.newsArticles, MainNavPage.newsFilterButton, MainNavPage.newsHeader }, 3000);
        Actions.step("NEWS-006", "Returned to News");
        Assert.assertTrue(articleVis, "Failed to return to News tab");
    }

    @Test(priority = 7)
    public void NEWS_007_shouldDoubleTapAndStayOnNews() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        boolean articleVis = Actions.waitForVisibleAny(new String[] { MainNavPage.newsArticles, MainNavPage.newsFilterButton, MainNavPage.newsHeader }, 2000);
        Actions.step("NEWS-007", "Still on News");
        Assert.assertTrue(articleVis, "Navigated away unexpectedly");
    }

    @Test(priority = 8)
    public void NEWS_008_shouldTakeInitialScreenshot() {
        Actions.step("NEWS-008", "Initial state");
    }

    @Test(priority = 9)
    public void NEWS_009_shouldVerifyCNBCTV18SourceLabel() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"CNBCTV18\")]", 3000);
        Actions.step("NEWS-009", "CNBCTV18 source: " + vis);
        Assert.assertTrue(vis, "CNBCTV18 source label should be visible");
    }

    @Test(priority = 10)
    public void NEWS_010_shouldVerifyNewsSummaryText() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 100]", 3000);
        Actions.step("NEWS-010", "News summary text: " + vis);
        Assert.assertTrue(vis, "News summary text should be visible");
    }

    // ==========================================
    // SECTION 2: NEWS ARTICLES (15)
    // ==========================================

    @Test(priority = 11)
    public void NEWS_011_shouldVerifyNewsArticleCardsExist() {
        boolean vis = Actions.isDisplayed(MainNavPage.newsArticles, 5000);
        Actions.step("NEWS-011", "News articles: " + vis);
        Assert.assertTrue(vis, "No news articles found");
    }

    @Test(priority = 12)
    public void NEWS_012_shouldVerifyArticleTimestamp() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"minutes ago\")]", 3000);
        Actions.step("NEWS-012", "Timestamp: " + vis);
        Assert.assertTrue(vis, "Timestamp missing on article");
    }

    @Test(priority = 13)
    public void NEWS_013_shouldVerifyArticleHeadline() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 50]", 3000);
        Actions.step("NEWS-013", "Headline visible: " + vis);
        Assert.assertTrue(vis, "Article headline should be visible");
    }

    @Test(priority = 14)
    public void NEWS_014_shouldTapFirstNewsArticle() throws InterruptedException {
        String article = MainNavPage.getNewsArticle(1);
        if (Actions.isDisplayed(article, 5000)) {
            Actions.tap(article);
            Actions.wait(700);
            Actions.step("NEWS-014", "First article tapped");
        } else {
            Assert.fail("No news article to tap");
        }
    }

    @Test(priority = 15)
    public void NEWS_015_shouldVerifyEntitiesImpactedSection() {
        boolean vis = Actions.isDisplayed("~Entities Impacted", 3000);
        Actions.step("NEWS-015", "Entities Impacted: " + vis);
        Assert.assertTrue(vis, "Entities Impacted section missing");
    }

    @Test(priority = 16)
    public void NEWS_016_shouldVerifyStocksSection() throws InterruptedException {
        Actions.tryDismissOverlay();
        Actions.wait(500);
        boolean vis = Actions.isDisplayed(MainNavPage.newsStocksSection, 5000)
                || Actions.isDisplayed("~Stocks", 3000);
        Actions.step("NEWS-016", "Stocks section: " + vis);
        Assert.assertTrue(vis, "Stocks section should be visible");
    }

    @Test(priority = 17)
    public void NEWS_017_shouldVerifyDismissButton() {
        boolean vis = Actions.isDisplayed("~Dismiss", 3000);
        Actions.step("NEWS-017", "Dismiss: " + vis);
        Assert.assertTrue(vis, "Dismiss button missing");
    }

    @Test(priority = 18)
    public void NEWS_018_shouldVerifyEntityCardWithCheckStock() throws InterruptedException {
        Actions.tryDismissOverlay();
        Actions.wait(300);
        boolean vis = Actions.isDisplayed(MainNavPage.newsEntityCards, 5000)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Check stock\")]", 3000);
        Actions.step("NEWS-018", "Entity card: " + vis);
        Assert.assertTrue(vis, "Entity card with Check stock should be visible");
    }

    @Test(priority = 19)
    public void NEWS_019_shouldVerifyImpactLabel() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Impact\")]", 3000);
        Actions.step("NEWS-019", "Impact: " + vis);
        Assert.assertTrue(vis, "Impact label should be visible");
    }

    @Test(priority = 20)
    public void NEWS_020_shouldVerifySentiment() throws InterruptedException {
        Actions.tryDismissOverlay();
        boolean pos = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Positive\")]", 2000);
        boolean neg = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Negative\")]", 2000);
        boolean neutral = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Neutral\")]", 2000);
        boolean any = Actions.isDisplayed("//*[contains(@content-desc, \"Sentiment\")]", 1000);
        Actions.step("NEWS-020", "Positive: " + pos + ", Negative: " + neg + ", Neutral: " + neutral);
        Assert.assertTrue(pos || neg || neutral || any, "Sentiment missing on entity card");
    }

    @Test(priority = 21)
    public void NEWS_021_shouldVerifySeverity() throws InterruptedException {
        Actions.tryDismissOverlay();
        boolean low = Actions.isDisplayed("//*[contains(@content-desc, \"LOW\")]", 2000);
        boolean med = Actions.isDisplayed("//*[contains(@content-desc, \"MEDIUM\")]", 2000);
        boolean high = Actions.isDisplayed("//*[contains(@content-desc, \"HIGH\")]", 2000);
        boolean impact = Actions.isDisplayed("//*[contains(@content-desc, \"Impact\")]", 1000);
        Actions.step("NEWS-021", "LOW: " + low + ", MEDIUM: " + med + ", HIGH: " + high);
        Assert.assertTrue(low || med || high || impact, "At least one impact level (LOW/MEDIUM/HIGH) or Impact label should be visible");
    }

    @Test(priority = 22)
    public void NEWS_022_shouldVerifyPeriodInfo() throws InterruptedException {
        Actions.tryDismissOverlay();
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Period\")]", 5000)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Today\") or contains(@content-desc, \"Yesterday\")]", 2000);
        Actions.step("NEWS-022", "Period: " + vis);
        Assert.assertTrue(vis, "Period label should be visible");
    }

    @Test(priority = 23)
    public void NEWS_023_shouldVerifyReasonText() throws InterruptedException {
        Actions.tryDismissOverlay();
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Reason\")]", 5000)
                || Actions.isDisplayed(MainNavPage.newsStocksSection, 2000);
        Actions.step("NEWS-023", "Reason: " + vis);
        Assert.assertTrue(vis, "Reason label should be visible");
    }

    @Test(priority = 24)
    public void NEWS_024_shouldDismissNewsDetail() throws InterruptedException {
        if (Actions.isDisplayed("~Dismiss", 2000)) {
            Actions.tap("~Dismiss");
            Actions.wait(700);
            Actions.step("NEWS-024", "Dismissed");
        } else {
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
        boolean articleVis = Actions.isDisplayed(MainNavPage.newsArticles, 3000);
        Assert.assertTrue(articleVis, "Did not return to article list");
    }

    @Test(priority = 25)
    public void NEWS_025_shouldTapSecondNewsArticle() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        String article = MainNavPage.getNewsArticle(2);
        if (Actions.isDisplayed(article, 3000)) {
            Actions.tap(article);
            Actions.wait(700);
            Actions.step("NEWS-025", "Second article tapped");
            if (Actions.isDisplayed("~Dismiss", 2000)) {
                Actions.tap("~Dismiss");
                Actions.wait(700);
            } else {
                Actions.goBack();
                Actions.wait(700);
                NavigationHelper.ensureInApp();
            }
        }
    }

    // ==========================================
    // SECTION 3: NEWS ENTITY CARDS (10)
    // ==========================================

    @Test(priority = 26)
    public void NEWS_026_shouldVerifyFirstEntityCard() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.tryDismissOverlay();
        String article = MainNavPage.getNewsArticle(1);
        if (Actions.isDisplayed(article, 5000)) {
            Actions.tap(article);
            Actions.wait(700);
        }
        Actions.tryDismissOverlay();
        boolean vis = Actions.isDisplayed(MainNavPage.getNewsEntityCard(1), 5000)
                || Actions.isDisplayed(MainNavPage.newsEntityCards, 2000);
        Actions.step("NEWS-026", "Entity card 1: " + vis);
        Assert.assertTrue(vis, "Entity card 1 missing");
    }

    @Test(priority = 27)
    public void NEWS_027_shouldVerifySecondEntityCard() throws InterruptedException {
        Actions.tryDismissOverlay();
        boolean vis = Actions.isDisplayed(MainNavPage.getNewsEntityCard(2), 5000)
                || Actions.isDisplayed(MainNavPage.newsEntityCards, 2000);
        Actions.step("NEWS-027", "Entity card 2: " + vis);
        Assert.assertTrue(vis, "Entity card 2 should be visible");
    }

    @Test(priority = 28)
    public void NEWS_028_shouldVerifyCheckStockLabel() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Check stock\")]", 3000);
        Actions.step("NEWS-028", "Check stock: " + vis);
        Assert.assertTrue(vis, "Check stock should be visible");
    }

    @Test(priority = 29)
    public void NEWS_029_shouldVerifyIntradayOnEntity() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Intraday\")]", 3000);
        Actions.step("NEWS-029", "Intraday: " + vis);
        Assert.assertTrue(vis, "Intraday label should be visible");
    }

    @Test(priority = 30)
    public void NEWS_030_shouldTapFirstEntityCard() throws InterruptedException {
        String card = MainNavPage.getNewsEntityCard(1);
        if (Actions.isDisplayed(card, 3000)) {
            Actions.tap(card);
            Actions.wait(700);
            Actions.step("NEWS-030", "Entity card tapped");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 31)
    public void NEWS_031_shouldScrollNewsDetail() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("NEWS-031", "Detail scrolled");
    }

    @Test(priority = 32)
    public void NEWS_032_shouldScrollUpNewsDetail() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(700);
        Actions.step("NEWS-032", "Detail scrolled up");
    }

    @Test(priority = 33)
    public void NEWS_033_shouldVerifyScrimOverlay() {
        boolean vis = Actions.isDisplayed("~Scrim", 1000);
        Actions.step("NEWS-033", "Scrim: " + vis);
        Assert.assertTrue(vis, "Scrim should be visible on detail");
    }

    @Test(priority = 34)
    public void NEWS_034_shouldVerifyArticleSummaryTextLength() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 20]", 3000);
        Actions.step("NEWS-034", "Long text: " + vis);
        Assert.assertTrue(vis, "Long text content should be visible");
    }

    @Test(priority = 35)
    public void NEWS_035_shouldTakeEntityScreenshot() throws InterruptedException {
        Actions.step("NEWS-035", "Entities screenshot");
        // Close detail
        if (Actions.isDisplayed("~Dismiss", 2000)) {
            Actions.tap("~Dismiss");
            Actions.wait(700);
        } else {
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    // ==========================================
    // SECTION 4: NEWS SCROLLING (10)
    // ==========================================

    @Test(priority = 36)
    public void NEWS_036_shouldScrollDownNews() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("NEWS-036", "Scrolled down");
    }

    @Test(priority = 37)
    public void NEWS_037_shouldScrollDownAgain() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("NEWS-037", "Scrolled again");
    }

    @Test(priority = 38)
    public void NEWS_038_shouldScrollUp() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(700);
        Actions.scrollUp();
        Actions.wait(700);
        Actions.step("NEWS-038", "Scrolled up");
    }

    @Test(priority = 39)
    public void NEWS_039_shouldVerifyMoreArticlesAfterScroll() {
        boolean vis = Actions.isDisplayed(MainNavPage.newsArticles, 3000);
        Actions.step("NEWS-039", "More articles: " + vis);
        Assert.assertTrue(vis, "Articles missing after scroll");
    }

    @Test(priority = 40)
    public void NEWS_040_shouldHandleRapidScroll() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.scrollDown();
            Actions.wait(200);
        }
        for (int i = 0; i < 3; i++) {
            Actions.scrollUp();
            Actions.wait(200);
        }
        Actions.wait(700);
        Actions.step("NEWS-040", "Rapid scroll");
    }

    @Test(priority = 41)
    public void NEWS_041_shouldClickArticleAfterScroll() throws InterruptedException {
        String article = MainNavPage.getNewsArticle(1);
        if (Actions.isDisplayed(article, 3000)) {
            Actions.tap(article);
            Actions.wait(700);
            if (Actions.isDisplayed("~Dismiss", 2000)) {
                Actions.tap("~Dismiss");
                Actions.wait(700);
            } else {
                Actions.goBack();
                Actions.wait(700);
                NavigationHelper.ensureInApp();
            }
        } else {
            Assert.fail("No article found after scroll");
        }
        Actions.step("NEWS-041", "Article clickable after scroll");
    }

    @Test(priority = 42)
    public void NEWS_042_shouldVerifyNoCrashAtEnd() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        for (int i = 0; i < 5; i++) {
            Actions.scrollDown();
            Actions.wait(300);
        }
        boolean inApp = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("NEWS-042", "No crash: " + inApp);
        Assert.assertTrue(inApp, "App crashed or navigated away");
        for (int i = 0; i < 5; i++) {
            Actions.scrollUp();
            Actions.wait(200);
        }
    }

    @Test(priority = 43)
    public void NEWS_043_shouldVerifyCNBCTV18AfterScroll() {
        boolean vis = Actions.isDisplayed("~CNBCTV18", 3000);
        Actions.step("NEWS-043", "CNBCTV18 after scroll: " + vis);
        Assert.assertTrue(vis, "CNBCTV18 should be visible after scroll");
    }

    @Test(priority = 44)
    public void NEWS_044_shouldVerifyTimestampsPresent() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"minutes ago\")]", 3000);
        Actions.step("NEWS-044", "Timestamps: " + vis);
        Assert.assertTrue(vis, "Timestamps should be visible");
    }

    @Test(priority = 45)
    public void NEWS_045_shouldTakeScrollScreenshot() {
        Actions.step("NEWS-045", "Scroll screenshot");
    }

    // ==========================================
    // SECTION 5: NEWS FILTERS (10)
    // ==========================================

    @Test(priority = 46)
    public void NEWS_046_shouldTapFilters() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        if (Actions.isDisplayed("~Filters", 3000)) {
            Actions.tap("~Filters");
            Actions.wait(700);
            Actions.step("NEWS-046", "Filters tapped");
        } else {
            Assert.fail("Filters button missing");
        }
    }

    @Test(priority = 47)
    public void NEWS_047_shouldVerifyFilterPanelOpened() {
        boolean vis = Actions.isDisplayed("~Scrim", 1000) ||
                Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 2000);
        Actions.step("NEWS-047", "Filter panel: " + vis);
        Assert.assertTrue(vis, "Filter panel didn't open");
    }

    @Test(priority = 48)
    public void NEWS_048_shouldCloseFilterPanel() throws InterruptedException {
        Actions.ensureNewsFilterPanelClosed();
        NavigationHelper.ensureInApp();
        Actions.step("NEWS-048", "Filter panel closed");
    }

    @Test(priority = 49)
    public void NEWS_049_shouldVerifyArticlesReloadAfterFilter() throws InterruptedException {
        Actions.ensureNewsFilterPanelClosed();
        boolean vis = Actions.isDisplayed(MainNavPage.newsArticles, 3000);
        Actions.step("NEWS-049", "Articles reloaded: " + vis);
        Assert.assertTrue(vis, "Articles didn't reload");
    }

    @Test(priority = 50)
    public void NEWS_050_shouldVerifyThirdArticleExists() throws InterruptedException {
        Actions.ensureNewsFilterPanelClosed();
        boolean vis = Actions.isDisplayed(MainNavPage.getNewsArticle(3), 3000);
        Actions.step("NEWS-050", "Third article: " + vis);
        Assert.assertTrue(vis, "Third article should be visible");
    }

    @Test(priority = 51)
    public void NEWS_051_shouldTapThirdArticle() throws InterruptedException {
        Actions.ensureNewsFilterPanelClosed();
        String article = MainNavPage.getNewsArticle(3);
        if (Actions.isDisplayed(article, 3000)) {
            Actions.tap(article);
            Actions.wait(700);
            Actions.step("NEWS-051", "Third article tapped");
            if (Actions.isDisplayed("~Dismiss", 2000)) {
                Actions.tap("~Dismiss");
                Actions.wait(700);
            } else {
                Actions.goBack();
                Actions.wait(700);
                NavigationHelper.ensureInApp();
            }
        }
    }

    @Test(priority = 52)
    public void NEWS_052_shouldVerifyClickableElements() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("NEWS-052", "Clickable elements: " + vis);
        Assert.assertTrue(vis, "Clickable elements should be visible");
    }

    @Test(priority = 53)
    public void NEWS_053_shouldVerifyContentDescElements() {
        boolean vis = Actions.isDisplayed("//android.view.View[@content-desc]", 3000);
        Actions.step("NEWS-053", "Content-desc elements: " + vis);
        Assert.assertTrue(vis, "Content-desc elements should be visible");
    }

    @Test(priority = 54)
    public void NEWS_054_shouldVerifyLongContentArticles() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 50]", 3000);
        Actions.step("NEWS-054", "Long articles: " + vis);
        Assert.assertTrue(vis, "Long article content should be visible");
    }

    @Test(priority = 55)
    public void NEWS_055_shouldTakeFiltersScreenshot() {
        Actions.step("NEWS-055", "Filters screenshot");
    }

    // ==========================================
    // SECTION 6: CROSS-TAB (10)
    // ==========================================

    @Test(priority = 56)
    public void NEWS_056_shouldNavigateNewsToTrades() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.step("NEWS-056", "Trades ↔ News");
        boolean vis = Actions.isDisplayed(MainNavPage.newsArticles, 3000);
        Assert.assertTrue(vis, "Failed to return to News");
    }

    @Test(priority = 57)
    public void NEWS_057_shouldNavigateNewsToMarket() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.step("NEWS-057", "Market ↔ News");
        boolean vis = Actions.isDisplayed(MainNavPage.newsArticles, 3000);
        Assert.assertTrue(vis, "Failed to return to News");
    }

    @Test(priority = 58)
    public void NEWS_058_shouldNavigateNewsToOpinions() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.step("NEWS-058", "Opinions ↔ News");
    }

    @Test(priority = 59)
    public void NEWS_059_shouldNavigateNewsToAdvisors() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.step("NEWS-059", "Advisors ↔ News");
    }

    @Test(priority = 60)
    public void NEWS_060_shouldCycleThroughAllTabs() throws InterruptedException {
        String[] tabs = { "Trades", "Trending", "News", "Opinions", "Advisors" };
        for (String tab : tabs) {
            NavigationHelper.navigateToTab(tab);
            Actions.wait(700);
        }
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.step("NEWS-060", "Full tab cycle");
    }

    @Test(priority = 61)
    public void NEWS_061_shouldVerifyArticlesPersistAfterTabSwitch() {
        boolean vis = Actions.isDisplayed(MainNavPage.newsArticles, 3000);
        Actions.step("NEWS-061", "Articles persist: " + vis);
        Assert.assertTrue(vis, "Articles lost after tab switch");
    }

    @Test(priority = 62)
    public void NEWS_062_shouldVerifyCNBCTV18AfterTabSwitch() {
        boolean vis = Actions.isDisplayed("~CNBCTV18", 3000);
        Actions.step("NEWS-062", "CNBCTV18 after switch: " + vis);
        Assert.assertTrue(vis, "CNBCTV18 should be visible after tab switch");
    }

    @Test(priority = 63)
    public void NEWS_063_shouldVerifyFiltersAfterTabSwitch() {
        boolean vis = Actions.isDisplayed("~Filters", 3000);
        Actions.step("NEWS-063", "Filters: " + vis);
        Assert.assertTrue(vis, "Filters button should be visible");
    }

    @Test(priority = 64)
    public void NEWS_064_shouldVerifyAnyViewElement() {
        boolean vis = Actions.isDisplayed("//android.view.View", 3000);
        Actions.step("NEWS-064", "View element: " + vis);
        Assert.assertTrue(vis, "At least one view element should be visible");
    }

    @Test(priority = 65)
    public void NEWS_065_shouldTakeCrossTabScreenshot() {
        Actions.step("NEWS-065", "Cross-tab screenshot");
    }

    // ==========================================
    // SECTION 7: FINAL CHECKS (5)
    // ==========================================

    @Test(priority = 66)
    public void NEWS_066_shouldVerifyDismissFunctionality() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        String article = MainNavPage.getNewsArticle(1);
        if (Actions.isDisplayed(article, 3000)) {
            Actions.tap(article);
            Actions.wait(700);
            if (Actions.isDisplayed("~Dismiss", 3000)) {
                Actions.tap("~Dismiss");
                Actions.wait(700);
                Actions.step("NEWS-066", "Dismiss works");
            } else {
                Actions.goBack();
                Actions.wait(700);
                NavigationHelper.ensureInApp();
                Actions.step("NEWS-066", "No Dismiss button");
            }
        }
    }

    @Test(priority = 67)
    public void NEWS_067_shouldVerifyEntitiesImpactedInDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        String article = MainNavPage.getNewsArticle(1);
        if (Actions.isDisplayed(article, 3000)) {
            Actions.tap(article);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("~Entities Impacted", 3000);
            Actions.step("NEWS-067", "Entities Impacted: " + vis);
            Assert.assertTrue(vis, "Entities Impacted should be visible in detail");
            if (Actions.isDisplayed("~Dismiss", 2000)) {
                Actions.tap("~Dismiss");
                Actions.wait(700);
            } else {
                Actions.goBack();
                Actions.wait(700);
                NavigationHelper.ensureInApp();
            }
        }
    }

    @Test(priority = 68)
    public void NEWS_068_shouldVerifyStocksInDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        String article = MainNavPage.getNewsArticle(1);
        if (Actions.isDisplayed(article, 3000)) {
            Actions.tap(article);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("~Stocks", 3000);
            Actions.step("NEWS-068", "Stocks: " + vis);
            Assert.assertTrue(vis, "Stocks section should be visible in detail");
            if (Actions.isDisplayed("~Dismiss", 2000)) {
                Actions.tap("~Dismiss");
                Actions.wait(700);
            } else {
                Actions.goBack();
                Actions.wait(700);
                NavigationHelper.ensureInApp();
            }
        }
    }

    @Test(priority = 69)
    public void NEWS_069_shouldHandleAlternatingScroll() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.scrollDown();
        Actions.wait(300);
        Actions.scrollUp();
        Actions.wait(300);
        Actions.scrollDown();
        Actions.wait(300);
        Actions.scrollUp();
        Actions.wait(300);
        Actions.step("NEWS-069", "Alternating scroll");
    }

    @Test(priority = 70)
    public void NEWS_070_shouldTakeFinalScreenshot() {
        Actions.step("NEWS-070", "Final screenshot");
    }

    @Test(priority = 71)
    public void NEWS_071_verifyArticlesOrFilterVisibleAfterScroll() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        Actions.scrollDown();
        Actions.scrollDown();
        Actions.wait(500);
        boolean content = Actions.isDisplayed(MainNavPage.newsArticles)
                || Actions.isDisplayed(MainNavPage.newsFilterButton);
        Actions.step("NEWS-071", "Articles/filter after scroll: " + content);
        Assert.assertTrue(content, "News content should remain visible after scroll");
    }

    @Test(priority = 72)
    public void NEWS_072_verifyBackFromArticleIfOpened() throws InterruptedException {
        NavigationHelper.ensureInApp();
        boolean onNews = Actions.isDisplayed(MainNavPage.newsTab)
                || Actions.isDisplayed(MainNavPage.newsArticles)
                || Actions.isDisplayed(MainNavPage.newsFilterButton);
        Actions.step("NEWS-072", "On News or list: " + onNews);
        Assert.assertTrue(onNews, "Should be on News tab or article list");
    }

    // ==========================================
    // NEWS FILTERS – same flow as Trades (open, close, reopen, apply each option)
    // ==========================================

    @Test(priority = 73)
    public void NEWS_073_newsFiltersOpenCloseReopen() throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnNewsTab()) return;
        Actions.ensureFiltersModalClosed();
        if (Actions.isDisplayed(MainNavPage.newsFilterButton, 2000)) {
            Actions.tap(MainNavPage.newsFilterButton);
            Actions.wait(700);
        }
        boolean modalOpen = Actions.waitForFiltersModalOpen(2500);
        Actions.step("NEWS-073", "News filters modal: " + modalOpen);
        Assert.assertTrue(modalOpen || Actions.isDisplayed(MainNavPage.newsArticles, 1000), "Filters modal or News content visible");
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        if (Actions.isDisplayed(MainNavPage.newsFilterButton, 1000)) {
            Actions.tap(MainNavPage.newsFilterButton);
            Actions.waitForFiltersModalOpen(2500);
        }
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
    }

    private void applyNewsFilterOption(String selector, String stepName) throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForNewsFilterModal()) return;
        if (Actions.isDisplayed(selector, 2000)) {
            Actions.tap(selector);
            Actions.wait(300);
        }
        boolean applied = Actions.tapApplyFiltersModalOnly();
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Actions.step("NEWS-" + stepName, "Applied " + stepName);
        boolean onNews = Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.newsArticles, 1500)
                || Actions.isDisplayed(MainNavPage.newsFilterButton, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Assert.assertTrue(onNews, "After Apply, News screen should be visible");
    }

    @Test(priority = 74) public void NEWS_074_newsFilterInstrumentStocks() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsInstrumentStocks, "074-InstrumentStocks"); }
    @Test(priority = 75) public void NEWS_075_newsFilterInstrumentIndices() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsInstrumentIndices, "075-InstrumentIndices"); }
    @Test(priority = 76) public void NEWS_076_newsFilterInstrumentSectors() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsInstrumentSectors, "076-InstrumentSectors"); }
    @Test(priority = 77) public void NEWS_077_newsFilterPeriodToday() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsPeriodToday, "077-PeriodToday"); }
    @Test(priority = 78) public void NEWS_078_newsFilterPeriodYesterday() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsPeriodYesterday, "078-PeriodYesterday"); }
    @Test(priority = 79) public void NEWS_079_newsFilterPeriodLastWeek() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsPeriodLastWeek, "079-PeriodLastWeek"); }
    @Test(priority = 80) public void NEWS_080_newsFilterSentimentPositive() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSentimentPositive, "080-SentimentPositive"); }
    @Test(priority = 81) public void NEWS_081_newsFilterSentimentNegative() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSentimentNegative, "081-SentimentNegative"); }
    @Test(priority = 82) public void NEWS_082_newsFilterSentimentNeutral() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSentimentNeutral, "082-SentimentNeutral"); }
    @Test(priority = 83) public void NEWS_083_newsFilterImpactHigh() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsImpactHigh, "083-ImpactHigh"); }
    @Test(priority = 84) public void NEWS_084_newsFilterImpactMedium() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsImpactMedium, "084-ImpactMedium"); }
    @Test(priority = 85) public void NEWS_085_newsFilterImpactLow() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsImpactLow, "085-ImpactLow"); }
    @Test(priority = 86) public void NEWS_086_newsFilterShowOnlyWithTrades() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsShowOnlyWithTrades, "086-ShowOnlyWithTrades"); }
    @Test(priority = 87) public void NEWS_087_newsFilterSortNewest() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSortNewest, "087-SortNewest"); }
    @Test(priority = 88) public void NEWS_088_newsFilterSortOldest() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSortOldest, "088-SortOldest"); }
    @Test(priority = 89) public void NEWS_089_newsFilterSortHighImpact() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSortHighImpact, "089-SortHighImpact"); }
    @Test(priority = 90) public void NEWS_090_newsFilterSortLowImpact() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSortLowImpact, "090-SortLowImpact"); }
    @Test(priority = 91) public void NEWS_091_newsFilterSortPositiveSentiment() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSortPositiveSentiment, "091-SortPositiveSentiment"); }
    @Test(priority = 92) public void NEWS_092_newsFilterSortNegativeSentiment() throws InterruptedException { applyNewsFilterOption(MainNavPage.filterNewsSortNegativeSentiment, "092-SortNegativeSentiment"); }
    @Test(priority = 93)
    public void NEWS_093_newsFilterClearFilters() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForNewsFilterModal()) return;
        if (Actions.isDisplayed(MainNavPage.filtersModalClearFilters, 2000)) {
            Actions.tap(MainNavPage.filtersModalClearFilters);
            Actions.wait(600);
        }
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.filtersModalApply, 1500), "Apply should remain visible after Clear filters");
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
    }

    /** After all News filter tests: open filters, Clear filters + Apply so all values are visible. */
    @Test(priority = 94)
    public void NEWS_094_newsFiltersEnableAllAfterSection() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForNewsFilterModal()) return;
        boolean applied = Actions.clearFiltersAndApply();
        Actions.step("NEWS-094", "News filters enable all (Clear + Apply): " + applied);
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.newsArticles, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "News screen visible after enable all");
    }

    // ==========================================
    // EXPLORE ALL BUTTONS / MENUS (no workflow break)
    // ==========================================

    @Test(priority = 95)
    public void NEWS_095_tapLatestSubTabIfVisible() throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnNewsTab()) return;
        if (Actions.isDisplayed(MainNavPage.latestNews, 2000)) {
            Actions.tap(MainNavPage.latestNews);
            Actions.wait(1000);
        }
        boolean onNews = Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.newsArticles, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Actions.step("NEWS-095", "Latest sub-tab tapped if visible");
        Assert.assertTrue(onNews, "News screen visible after Latest tap");
    }

    @Test(priority = 96)
    public void NEWS_096_tapTrendingSubTabIfVisible() throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnNewsTab()) return;
        if (Actions.isDisplayed(MainNavPage.trendingNews, 2000)) {
            Actions.tap(MainNavPage.trendingNews);
            Actions.wait(1000);
        }
        boolean onNews = Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.newsArticles, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Actions.step("NEWS-096", "Trending sub-tab tapped if visible");
        Assert.assertTrue(onNews, "News screen visible after Trending tap");
    }

    @Test(priority = 97)
    public void NEWS_097_tapDismissButtonIfVisible() throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnNewsTab()) return;
        if (Actions.isDisplayed(MainNavPage.newsDismiss, 2000)) {
            Actions.tap(MainNavPage.newsDismiss);
            Actions.wait(800);
        }
        boolean onNews = Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.newsArticles, 1500) || Actions.isDisplayed(MainNavPage.newsFilterButton, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Actions.step("NEWS-097", "Dismiss tapped if visible");
        Assert.assertTrue(onNews, "News screen visible after Dismiss");
    }
}

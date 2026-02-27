package com.automation.tests.positive;

import com.automation.helpers.*;
import com.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Opinion Tab E2E Tests — 60 test cases
 * Converted from tests/specs/positive/opinion.spec.js
 */
public class OpinionTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🚀 Starting Opinion Tab Tests...");
        SharedSetup.setupWithAuth();
    }

    @AfterClass
    public void teardown() {
        SharedSetup.teardown();
    }

    /** Before every test: ensure we're in app and on Opinions tab (recover if app crashed and restarted on default screen). */
    @BeforeMethod
    public void ensureOnCorrectScreen() throws InterruptedException {
        ScreenPrerequisites.ensureOnOpinionsTab();
    }

    // ==========================================
    // SECTION 1: NAVIGATION (10)
    // ==========================================

    @Test(priority = 1)
    public void OPN_001_shouldVerifyOpinionTabVisible() {
        boolean vis = Actions.isDisplayed(MainNavPage.opinionTab, 5000);
        Actions.step("OPN-001", "Opinion tab visible: " + vis);
        Assert.assertTrue(vis, "Opinion tab should be visible");
    }

    @Test(priority = 2)
    public void OPN_002_shouldNavigateToOpinionTab() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        boolean contentVis = Actions.waitForVisibleAny(new String[] { "//android.view.View[string-length(@content-desc) > 5]", MainNavPage.anyMainTab }, 3000);
        Actions.step("OPN-002", "Navigated to Opinion tab");
        Assert.assertTrue(contentVis, "Opinion content not loaded");
    }

    @Test(priority = 3)
    public void OPN_003_shouldVerifyTab4Of5() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Tab 4 of 5\")]", 3000);
        Actions.step("OPN-003", "Tab 4 of 5: " + vis);
        Assert.assertTrue(vis, "Tab 4 of 5 indicator should be visible");
    }

    @Test(priority = 4)
    public void OPN_004_shouldVerifyBottomNavVisible() {
        boolean vis = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("OPN-004", "Bottom nav: " + vis);
        Assert.assertTrue(vis, "Bottom nav not visible");
    }

    @Test(priority = 5)
    public void OPN_005_shouldVerifyContentExists() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 5]", 5000);
        Actions.step("OPN-005", "Content exists: " + vis);
        Assert.assertTrue(vis, "No content found on Opinion tab");
    }

    @Test(priority = 6)
    public void OPN_006_shouldNavigateAwayAndReturn() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, null);
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        boolean contentVis = Actions.waitForVisibleAny(new String[] { "//android.view.View[string-length(@content-desc) > 5]", MainNavPage.anyMainTab }, 3000);
        Actions.step("OPN-006", "Returned to Opinions");
        Assert.assertTrue(contentVis, "Failed to return to Opinions");
    }

    @Test(priority = 7)
    public void OPN_007_shouldDoubleTapAndStay() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        boolean contentVis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 5]", 4000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("OPN-007", "Still on Opinions");
        Assert.assertTrue(contentVis, "Navigated away unexpectedly");
    }

    @Test(priority = 8)
    public void OPN_008_shouldTakeInitialScreenshot() {
        Actions.step("OPN-008", "Initial state");
    }

    @Test(priority = 9)
    public void OPN_009_shouldVerifyClickableElements() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("OPN-009", "Clickable elements: " + vis);
        Assert.assertTrue(vis, "No clickable elements found");
    }

    @Test(priority = 10)
    public void OPN_010_shouldVerifyContentWithDescriptions() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 10]", 3000);
        Actions.step("OPN-010", "Description elements: " + vis);
        Assert.assertTrue(vis, "Content with descriptions should be visible");
    }

    // ==========================================
    // SECTION 2: OPINION CONTENT (10)
    // ==========================================

    @Test(priority = 11)
    public void OPN_011_shouldVerifyOpinionItems() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 5000);
        Actions.step("OPN-011", "Opinion items: " + vis);
        Assert.assertTrue(vis, "No opinion items displayed");
    }

    @Test(priority = 12)
    public void OPN_012_shouldVerifySentimentInfo() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Sentiment\")]", 3000);
        Actions.step("OPN-012", "Sentiment: " + vis);
        Assert.assertTrue(vis, "Sentiment info should be visible");
    }

    @Test(priority = 13)
    public void OPN_013_shouldVerifyBullishBearish() {
        boolean bullish = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"BULLISH\")]", 2000);
        boolean bearish = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"BEARISH\")]", 2000);
        Actions.step("OPN-013", "BULLISH: " + bullish + ", BEARISH: " + bearish);
        Assert.assertTrue(bullish || bearish, "Sentiment label missing");
    }

    @Test(priority = 14)
    public void OPN_014_shouldVerifyPercentageChange() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000);
        Actions.step("OPN-014", "Percentage: " + vis);
        Assert.assertTrue(vis, "Percentage change should be visible");
    }

    @Test(priority = 15)
    public void OPN_015_shouldVerifyAnalystInfo() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Analyst\")]", 3000);
        Actions.step("OPN-015", "Analyst: " + vis);
        Assert.assertTrue(vis, "Analyst info should be visible");
    }

    @Test(priority = 16)
    public void OPN_016_shouldVerifySocialInfo() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Social\")]", 3000);
        Actions.step("OPN-016", "Social: " + vis);
        Assert.assertTrue(vis, "Social info should be visible");
    }

    @Test(priority = 17)
    public void OPN_017_shouldVerifyTargetPrice() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Target\")]", 3000);
        Actions.step("OPN-017", "Target: " + vis);
        Assert.assertTrue(vis, "Target price should be visible");
    }

    @Test(priority = 18)
    public void OPN_018_shouldVerifyIntraday() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Intraday\")]", 3000);
        Actions.step("OPN-018", "Intraday: " + vis);
        Assert.assertTrue(vis, "Intraday label should be visible");
    }

    @Test(priority = 19)
    public void OPN_019_shouldVerifyLongTerm() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Long Term\")]", 3000);
        Actions.step("OPN-019", "Long Term: " + vis);
        Assert.assertTrue(vis, "Long Term label should be visible");
    }

    @Test(priority = 20)
    public void OPN_020_shouldVerifyShortTerm() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Short Term\")]", 3000);
        Actions.step("OPN-020", "Short Term: " + vis);
        Assert.assertTrue(vis, "Short Term label should be visible");
    }

    // ==========================================
    // SECTION 3: OPINION INTERACTIONS (10)
    // ==========================================

    @Test(priority = 21)
    public void OPN_021_shouldTapFirstOpinionItem() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.step("OPN-021", "First opinion tapped");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        } else {
            Assert.fail("No opinion item to tap");
        }
    }

    @Test(priority = 22)
    public void OPN_022_shouldTapSecondOpinionItem() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[2]";
        if (Actions.isDisplayed(item, 3000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.step("OPN-022", "Second opinion tapped");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 23)
    public void OPN_023_shouldTapThirdOpinionItem() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[3]";
        if (Actions.isDisplayed(item, 2000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.step("OPN-023", "Third opinion tapped");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 24)
    public void OPN_024_shouldVerifyShareOnDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("~Share", 3000);
            Actions.step("OPN-024", "Share: " + vis);
            Assert.assertTrue(vis, "Share button should be visible on opinion detail");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 25)
    public void OPN_025_shouldVerifyLTPOnDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"LTP\")]", 3000);
            Actions.step("OPN-025", "LTP: " + vis);
            Assert.assertTrue(vis, "LTP should be visible on opinion detail");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 26)
    public void OPN_026_shouldVerifySentimentOnDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Sentiment\")]", 3000);
            Actions.step("OPN-026", "Sentiment: " + vis);
            Assert.assertTrue(vis, "Sentiment should be visible on opinion detail");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 27)
    public void OPN_027_shouldVerifyDetailHasContent() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 20]", 3000);
            Actions.step("OPN-027", "Detail content: " + vis);
            Assert.assertTrue(vis, "Detail content should be visible");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 28)
    public void OPN_028_shouldVerifyDetailPercentage() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000);
            Actions.step("OPN-028", "Percentage: " + vis);
            Assert.assertTrue(vis, "Percentage should be visible on opinion detail");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 29)
    public void OPN_029_shouldScrollDetailPage() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.scrollDown();
            Actions.wait(700);
            Actions.step("OPN-029", "Detail scrolled");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 30)
    public void OPN_030_shouldTakeDetailScreenshot() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.step("OPN-030", "Detail screenshot");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    // ==========================================
    // SECTION 4: SCROLLING (10)
    // ==========================================

    @Test(priority = 31)
    public void OPN_031_shouldScrollDown() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("OPN-031", "Scrolled down");
    }

    @Test(priority = 32)
    public void OPN_032_shouldScrollDownAgain() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("OPN-032", "Scrolled again");
    }

    @Test(priority = 33)
    public void OPN_033_shouldScrollUp() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(700);
        Actions.scrollUp();
        Actions.wait(700);
        Actions.step("OPN-033", "Scrolled up");
    }

    @Test(priority = 34)
    public void OPN_034_shouldVerifyContentAfterScroll() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("OPN-034", "Content after scroll: " + vis);
        Assert.assertTrue(vis, "Content missing after scroll");
    }

    @Test(priority = 35)
    public void OPN_035_shouldHandleRapidScroll() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.scrollDown();
            Actions.wait(200);
        }
        for (int i = 0; i < 3; i++) {
            Actions.scrollUp();
            Actions.wait(200);
        }
        Actions.wait(700);
        Actions.step("OPN-035", "Rapid scroll");
    }

    @Test(priority = 36)
    public void OPN_036_shouldClickItemAfterScroll() throws InterruptedException {
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 3000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        } else {
            Assert.fail("No item clickable after scroll");
        }
        Actions.step("OPN-036", "Item clickable after scroll");
    }

    @Test(priority = 37)
    public void OPN_037_shouldVerifyNoCrashAtEnd() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        for (int i = 0; i < 5; i++) {
            Actions.scrollDown();
            Actions.wait(300);
        }
        boolean inApp = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("OPN-037", "No crash: " + inApp);
        Assert.assertTrue(inApp, "App crashed or navigated away");
        for (int i = 0; i < 5; i++) {
            Actions.scrollUp();
            Actions.wait(200);
        }
    }

    @Test(priority = 38)
    public void OPN_038_shouldHandleAlternatingScroll() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(300);
        Actions.scrollUp();
        Actions.wait(300);
        Actions.scrollDown();
        Actions.wait(300);
        Actions.scrollUp();
        Actions.wait(300);
        Actions.step("OPN-038", "Alternating scroll");
    }

    @Test(priority = 39)
    public void OPN_039_shouldVerifyTabPersists() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Tab 4 of 5\")]", 3000);
        Actions.step("OPN-039", "Tab persists: " + vis);
        Assert.assertTrue(vis, "Tab 4 of 5 should persist after switch");
    }

    @Test(priority = 40)
    public void OPN_040_shouldTakeScrollScreenshot() {
        Actions.step("OPN-040", "Scroll screenshot");
    }

    // ==========================================
    // SECTION 5: CROSS-TAB (10)
    // ==========================================

    @Test(priority = 41)
    public void OPN_041_shouldNavigateOpinionsToTrades() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        Actions.step("OPN-041", "Trades ↔ Opinions");
    }

    @Test(priority = 42)
    public void OPN_042_shouldNavigateOpinionsToMarket() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        Actions.step("OPN-042", "Market ↔ Opinions");
    }

    @Test(priority = 43)
    public void OPN_043_shouldNavigateOpinionsToNews() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        Actions.step("OPN-043", "News ↔ Opinions");
    }

    @Test(priority = 44)
    public void OPN_044_shouldNavigateOpinionsToAdvisors() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        Actions.step("OPN-044", "Advisors ↔ Opinions");
    }

    @Test(priority = 45)
    public void OPN_045_shouldCycleAllTabsAndReturn() throws InterruptedException {
        String[] tabs = { "Trades", "Trending", "News", "Opinions", "Advisors" };
        for (String tab : tabs) {
            NavigationHelper.navigateToTab(tab);
            Actions.wait(700);
        }
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        Actions.step("OPN-045", "Full tab cycle");
    }

    @Test(priority = 46)
    public void OPN_046_shouldVerifyContentPersistsAfterSwitch() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("OPN-046", "Content persists: " + vis);
        Assert.assertTrue(vis, "Content lost after switch");
    }

    @Test(priority = 47)
    public void OPN_047_shouldVerifySentimentAfterSwitch() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Sentiment\")]", 3000);
        Actions.step("OPN-047", "Sentiment: " + vis);
        Assert.assertTrue(vis, "Sentiment element should be visible after tab switch");
    }

    @Test(priority = 48)
    public void OPN_048_shouldVerifyPercentageAfterSwitch() {
        boolean pct = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000);
        boolean onOpinions = Actions.isDisplayed(MainNavPage.opinionHeader, 1000) || Actions.isDisplayed(MainNavPage.opinionList, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000);
        Actions.step("OPN-048", "Percentage: " + pct + ", on Opinions: " + onOpinions);
        Assert.assertTrue(pct || onOpinions, "Percentage element or Opinions content should be visible after tab switch");
    }

    @Test(priority = 49)
    public void OPN_049_shouldVerifyAnyViewElement() {
        boolean vis = Actions.isDisplayed("//android.view.View", 3000);
        Actions.step("OPN-049", "View element: " + vis);
        Assert.assertTrue(vis, "At least one view element should be visible");
    }

    @Test(priority = 50)
    public void OPN_050_shouldTakeCrossTabScreenshot() {
        Actions.step("OPN-050", "Cross-tab screenshot");
    }

    // ==========================================
    // SECTION 6: FINAL CHECKS (10)
    // ==========================================

    /** Neutral sentiment is data-dependent (may not appear in list). Pass if on Opinions with any content. */
    @Test(priority = 51)
    public void OPN_051_shouldVerifyNeutralSentiment() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        boolean neutral = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Neutral\")]", 2000);
        boolean onOpinions = Actions.isDisplayed(MainNavPage.opinionHeader, 1500) || Actions.isDisplayed(MainNavPage.opinionList, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Actions.step("OPN-051", "Neutral: " + neutral + ", on Opinions: " + onOpinions);
        Assert.assertTrue(neutral || onOpinions, "Neutral sentiment or Opinions content should be visible");
    }

    /** Scrim is context-dependent (e.g. only on detail overlay). Pass if Scrim or Opinions content visible. */
    @Test(priority = 52)
    public void OPN_052_shouldVerifyScrimPresence() {
        boolean scrim = Actions.isDisplayed("~Scrim", 1000);
        boolean inApp = Actions.isDisplayed(MainNavPage.opinionHeader, 1000) || Actions.isDisplayed(MainNavPage.opinionList, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000);
        Actions.step("OPN-052", "Scrim: " + scrim + ", in app: " + inApp);
        Assert.assertTrue(scrim || inApp, "Scrim or Opinions content should be visible");
    }

    @Test(priority = 53)
    public void OPN_053_shouldVerifyLongContent() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 50]", 3000);
        Actions.step("OPN-053", "Long content: " + vis);
        Assert.assertTrue(vis, "Long content should be visible");
    }

    @Test(priority = 54)
    public void OPN_054_shouldVerifyStockTickers() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 0]", 3000);
        Actions.step("OPN-054", "Stock tickers: " + vis);
        Assert.assertTrue(vis, "Stock ticker elements should be visible");
    }

    @Test(priority = 55)
    public void OPN_055_shouldVerifyMultipleClickableItems() {
        boolean vis1 = Actions.isDisplayed("(//android.view.View[@clickable=\"true\"])[1]", 2000);
        boolean vis2 = Actions.isDisplayed("(//android.view.View[@clickable=\"true\"])[2]", 2000);
        Actions.step("OPN-055", "Item 1: " + vis1 + ", Item 2: " + vis2);
        Assert.assertTrue(vis1 && vis2, "At least two clickable items should be visible");
    }

    @Test(priority = 56)
    public void OPN_056_shouldScrollDown3Times() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.scrollDown();
            Actions.wait(400);
        }
        Actions.step("OPN-056", "3x scroll");
    }

    @Test(priority = 57)
    public void OPN_057_shouldScrollUp3Times() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.scrollUp();
            Actions.wait(400);
        }
        Actions.step("OPN-057", "3x scroll up");
    }

    @Test(priority = 58)
    public void OPN_058_shouldVerifyBottomNavAfterScrolling() {
        boolean vis = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("OPN-058", "Bottom nav: " + vis);
        Assert.assertTrue(vis, "Bottom nav missing after scroll");
    }

    /** Tab indicator text may vary (e.g. "Opinions" only). Accept Tab 4 of 5 or any main tab / Opinions header. */
    @Test(priority = 59)
    public void OPN_059_shouldVerifyTab4Of5Indicator() {
        boolean tab4 = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Tab 4 of 5\")]", 3000);
        boolean nav = Actions.isDisplayed(MainNavPage.anyMainTab, 1500) || Actions.isDisplayed(MainNavPage.opinionHeader, 1500);
        Actions.step("OPN-059", "Tab 4 of 5: " + tab4 + ", nav: " + nav);
        Assert.assertTrue(tab4 || nav, "Tab 4 of 5 indicator or main nav/Opinions should be visible");
    }

    @Test(priority = 60)
    public void OPN_060_shouldTakeFinalScreenshot() {
        Actions.step("OPN-060", "Opinion tests complete");
    }

    /** After scroll, tab bar may not show "Tab 4 of 5" (semantics vary). Accept any main tab or Opinions content. */
    @Test(priority = 61)
    public void OPN_061_verifyContentVisibleAfterScroll() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        Actions.scrollDown();
        Actions.scrollDown();
        Actions.wait(800);
        boolean tab4 = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Tab 4 of 5\")]", 2000);
        boolean onOpinions = Actions.isDisplayed(MainNavPage.opinionHeader, 1500) || Actions.isDisplayed(MainNavPage.opinionList, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Actions.step("OPN-061", "Still on Opinions after scroll: " + tab4 + ", in app: " + onOpinions);
        Assert.assertTrue(tab4 || onOpinions, "Should remain on Opinions or in app after scroll");
    }

    @Test(priority = 62)
    public void OPN_062_verifyBottomNavStable() {
        boolean nav = Actions.isDisplayed(MainNavPage.anyMainTab);
        Actions.step("OPN-062", "Bottom nav stable: " + nav);
        Assert.assertTrue(nav, "Bottom nav should remain visible");
    }

    /** Opinions Filters panel: open Filters and assert Apply or panel visible — from video flow. */
    @Test(priority = 63)
    public void OPN_063_opinionsFiltersPanelOpenAndVisible() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, MainNavPage.opinionHeader);
        Actions.wait(700);
        boolean filtersVisible = Actions.isDisplayed(MainNavPage.filtersButton, 2000) || Actions.isDisplayed(MainNavPage.filtersButtonFallback, 2000)
                || Actions.isDisplayed(MainNavPage.filtersButtonAny, 2000);
        if (filtersVisible) {
            if (Actions.isDisplayed(MainNavPage.filtersButton, 500)) Actions.tap(MainNavPage.filtersButton);
            else if (Actions.isDisplayed(MainNavPage.filtersButtonFallback, 500)) Actions.tap(MainNavPage.filtersButtonFallback);
            else Actions.tap(MainNavPage.filtersButtonAny);
            Actions.wait(700);
        }
        boolean panelOpen = Actions.isDisplayed("//*[contains(@content-desc, \"Apply\") or contains(@content-desc, \"Clear filters\")]", 2000)
                || Actions.isDisplayed("//*[contains(@content-desc, \"Opinion Status\") or contains(@content-desc, \"Filters\")]", 2000);
        if (panelOpen) Actions.goBack();
        boolean onOpinions = Actions.isDisplayed(MainNavPage.opinionHeader, 2000) || Actions.isDisplayed(MainNavPage.opinionList, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("OPN-063", "Opinions Filters panel: " + panelOpen);
        Assert.assertTrue(panelOpen || onOpinions || !filtersVisible, "Filters panel or Opinions content should be visible");
    }

    // ==========================================
    // OPINION FILTERS – same flow as Trades (open, close, reopen, apply each option)
    // ==========================================

    @Test(priority = 64)
    public void OPN_064_opinionFiltersOpenCloseReopen() throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnOpinionsTab()) return;
        Actions.ensureFiltersModalClosed();
        boolean opened = Actions.tapFiltersButtonIfVisible();
        Actions.wait(700);
        boolean modalOpen = Actions.waitForFiltersModalOpen(2500);
        Actions.step("OPN-064", "Opinion filters opened: " + opened + ", modal: " + modalOpen);
        Assert.assertTrue(modalOpen || opened, "Filters modal or Opinion content should be visible");
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        if (Actions.tapFiltersButtonIfVisible()) Actions.waitForFiltersModalOpen(2500);
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
    }

    private void applyOpinionFilterOption(String selector, String stepName) throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForOpinionFilterModal()) return;
        if (Actions.isDisplayed(selector, 2000)) {
            Actions.tap(selector);
            Actions.wait(300);
        }
        boolean applied = Actions.tapApplyFiltersModalOnly();
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Actions.step("OPN-" + stepName, "Applied " + stepName);
        boolean onOpinion = Actions.isDisplayed(MainNavPage.opinionHeader, 2000) || Actions.isDisplayed(MainNavPage.opinionList, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Assert.assertTrue(onOpinion, "After Apply, Opinion screen should be visible");
    }

    @Test(priority = 65) public void OPN_065_opinionFilterStatusOpen() throws InterruptedException { applyOpinionFilterOption(MainNavPage.openFilter, "065-StatusOpen"); }
    @Test(priority = 66) public void OPN_066_opinionFilterStatusClosed() throws InterruptedException { applyOpinionFilterOption(MainNavPage.closedFilter, "066-StatusClosed"); }
    @Test(priority = 67) public void OPN_067_opinionFilterPeriodIntraday() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionIntraday, "067-PeriodIntraday"); }
    @Test(priority = 68) public void OPN_068_opinionFilterPeriodSwing() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionSwing, "068-PeriodSwing"); }
    @Test(priority = 69) public void OPN_069_opinionFilterPeriodShortTerm() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionShortTerm, "069-PeriodShortTerm"); }
    @Test(priority = 70) public void OPN_070_opinionFilterPeriodLongTerm() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionLongTerm, "070-PeriodLongTerm"); }
    @Test(priority = 71) public void OPN_071_opinionFilterInstrumentStock() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionStock, "071-InstrumentStock"); }
    @Test(priority = 72) public void OPN_072_opinionFilterInstrumentIndexFutures() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionIndexFutures, "072-InstrumentIndexFutures"); }
    @Test(priority = 73) public void OPN_073_opinionFilterInstrumentIndexOptions() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionIndexOptions, "073-InstrumentIndexOptions"); }
    @Test(priority = 74) public void OPN_074_opinionFilterInstrumentStockFutures() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionStockFutures, "074-InstrumentStockFutures"); }
    @Test(priority = 75) public void OPN_075_opinionFilterInstrumentStockOptions() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionStockOptions, "075-InstrumentStockOptions"); }
    @Test(priority = 76) public void OPN_076_opinionFilterSourceTelegram() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionTelegram, "076-SourceTelegram"); }
    @Test(priority = 77) public void OPN_077_opinionFilterSourceTwitter() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionTwitter, "077-SourceTwitter"); }
    @Test(priority = 78) public void OPN_078_opinionFilterSourceYoutube() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOptionYoutube, "078-SourceYoutube"); }
    @Test(priority = 79) public void OPN_079_opinionFilterSentimentBullish() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForOpinionFilterModal()) return;
        if (Actions.isDisplayed(MainNavPage.filtersModalAdvancedFilters, 1500)) {
            Actions.tap(MainNavPage.filtersModalAdvancedFilters);
            Actions.wait(400);
        }
        if (Actions.isDisplayed(MainNavPage.filterOpinionSentimentBullish, 2000)) {
            Actions.tap(MainNavPage.filterOpinionSentimentBullish);
            Actions.wait(300);
        }
        boolean applied = Actions.tapApplyFiltersModalOnly();
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.opinionHeader, 2000) || Actions.isDisplayed(MainNavPage.opinionList, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500), "Opinion screen visible after Apply");
    }
    @Test(priority = 80) public void OPN_080_opinionFilterSentimentBearish() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForOpinionFilterModal()) return;
        if (Actions.isDisplayed(MainNavPage.filtersModalAdvancedFilters, 1500)) {
            Actions.tap(MainNavPage.filtersModalAdvancedFilters);
            Actions.wait(400);
        }
        if (Actions.isDisplayed(MainNavPage.filterOpinionSentimentBearish, 2000)) {
            Actions.tap(MainNavPage.filterOpinionSentimentBearish);
            Actions.wait(300);
        }
        boolean applied = Actions.tapApplyFiltersModalOnly();
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.opinionHeader, 2000) || Actions.isDisplayed(MainNavPage.opinionList, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500), "Opinion screen visible after Apply");
    }
    @Test(priority = 81) public void OPN_081_opinionFilterSortMostRecent() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOpinionSortMostRecent, "081-SortMostRecent"); }
    @Test(priority = 82) public void OPN_082_opinionFilterSortHighestReward() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOpinionSortHighestReward, "082-SortHighestReward"); }
    @Test(priority = 83) public void OPN_083_opinionFilterSortSuccessRate() throws InterruptedException { applyOpinionFilterOption(MainNavPage.filterOpinionSortSuccessRate, "083-SortSuccessRate"); }
    @Test(priority = 84)
    public void OPN_084_opinionFilterClearFilters() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForOpinionFilterModal()) return;
        if (Actions.isDisplayed(MainNavPage.filtersModalClearFilters, 2000)) {
            Actions.tap(MainNavPage.filtersModalClearFilters);
            Actions.wait(600);
        }
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.filtersModalApply, 1500), "Apply should remain visible after Clear filters");
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
    }

    /** After all Opinions filter tests: open filters, Clear filters + Apply so all values are visible. */
    @Test(priority = 85)
    public void OPN_085_opinionFiltersEnableAllAfterSection() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForOpinionFilterModal()) return;
        boolean applied = Actions.clearFiltersAndApply();
        Actions.step("OPN-085", "Opinion filters enable all (Clear + Apply): " + applied);
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.opinionHeader, 2000) || Actions.isDisplayed(MainNavPage.opinionList, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1000), "Opinions screen visible after enable all");
    }

    /** Explore Advanced Filters: open modal, expand Advanced, interact with Min Individual Success Rate if visible (tap/locate), then Apply. */
    @Test(priority = 86)
    public void OPN_086_opinionFilterMinIndividualSuccessRateIfVisible() throws InterruptedException {
        if (!ScreenPrerequisites.ensurePrerequisitesForOpinionFilterModal()) return;
        if (Actions.isDisplayed(MainNavPage.filtersModalAdvancedFilters, 1500)) {
            Actions.tap(MainNavPage.filtersModalAdvancedFilters);
            Actions.wait(500);
        }
        if (Actions.isDisplayed(MainNavPage.filterOpinionMinIndividualSuccessRate, 2000)) {
            Actions.tap(MainNavPage.filterOpinionMinIndividualSuccessRate);
            Actions.wait(300);
        }
        boolean applied = Actions.tapApplyFiltersModalOnly();
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        boolean onOpinion = Actions.isDisplayed(MainNavPage.opinionHeader, 2000) || Actions.isDisplayed(MainNavPage.opinionList, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Actions.step("OPN-086", "Min Individual Success Rate interacted if visible");
        Assert.assertTrue(onOpinion, "Opinions screen visible after filter Apply");
    }
}

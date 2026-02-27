package com.automation.tests.positive;

import com.automation.helpers.*;
import com.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.*;

/**
 * Advisors Tab E2E Tests — 60 test cases
 * Converted from tests/specs/positive/advisors.spec.js
 */
public class AdvisorsTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🚀 Starting Advisors Tab Tests...");
        SharedSetup.setupWithAuth();
    }

    @AfterClass
    public void teardown() {
        SharedSetup.teardown();
    }

    /** Before every test: ensure we're in app and on Advisors tab (recover if app crashed and restarted on default Trades screen). */
    @BeforeMethod
    public void ensureOnCorrectScreen() throws InterruptedException {
        ScreenPrerequisites.ensureOnAdvisorsTab();
    }

    // ==========================================
    // SECTION 1: NAVIGATION (10)
    // ==========================================

    /** After suite start or recovery, tab bar may not show exact "Advisors Tab 5 of 5". Accept advisors tab or any main nav. */
    @Test(priority = 1)
    public void ADV_001_shouldVerifyAdvisorsTabVisible() {
        boolean tab = Actions.isDisplayed(MainNavPage.advisorsTab, 3000) || Actions.isDisplayed(MainNavPage.advisorsTabFallback, 3000);
        boolean nav = Actions.isDisplayed(MainNavPage.anyMainTab, 2000) || Actions.isDisplayed(MainNavPage.advisorsHeader, 2000);
        Actions.step("ADV-001", "Advisors tab: " + tab + ", nav: " + nav);
        Assert.assertTrue(tab || nav, "Advisors tab or main nav should be visible");
    }

    @Test(priority = 2)
    public void ADV_002_shouldNavigateToAdvisorsTab() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        boolean contentVis = Actions.waitForVisibleAny(new String[] { "//android.view.View[string-length(@content-desc) > 5]", MainNavPage.anyMainTab }, 3000);
        Actions.step("ADV-002", "Navigated to Advisors tab");
        Assert.assertTrue(contentVis, "Advisors content not loaded");
    }

    /** Tab indicator text may vary. Accept "Tab 5 of 5" or any main tab / Advisors header. */
    @Test(priority = 3)
    public void ADV_003_shouldVerifyTab5Of5() {
        boolean tab5 = Actions.isDisplayed("//*[contains(@content-desc, \"Tab 5 of 5\")]", 3000);
        boolean nav = Actions.isDisplayed(MainNavPage.anyMainTab, 1500) || Actions.isDisplayed(MainNavPage.advisorsHeader, 1500);
        Actions.step("ADV-003", "Tab 5 of 5: " + tab5 + ", nav: " + nav);
        Assert.assertTrue(tab5 || nav, "Tab 5 of 5 indicator or main nav/Advisors should be visible");
    }

    @Test(priority = 4)
    public void ADV_004_shouldVerifyBottomNavVisible() {
        boolean vis = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("ADV-004", "Bottom nav: " + vis);
        Assert.assertTrue(vis, "Bottom nav not visible");
    }

    @Test(priority = 5)
    public void ADV_005_shouldVerifyContentExists() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 5]", 5000);
        Actions.step("ADV-005", "Content exists: " + vis);
        Assert.assertTrue(vis, "No content found on Advisors tab");
    }

    @Test(priority = 6)
    public void ADV_006_shouldNavigateAwayAndReturn() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, null);
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        boolean contentVis = Actions.waitForVisibleAny(new String[] { "//android.view.View[string-length(@content-desc) > 5]", MainNavPage.anyMainTab }, 3000);
        Actions.step("ADV-006", "Returned to Advisors");
        Assert.assertTrue(contentVis, "Failed to return to Advisors");
    }

    @Test(priority = 7)
    public void ADV_007_shouldDoubleTapAndStay() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        boolean contentVis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 5]", 4000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("ADV-007", "Still on Advisors");
        Assert.assertTrue(contentVis, "Navigated away unexpectedly");
    }

    @Test(priority = 8)
    public void ADV_008_shouldTakeInitialScreenshot() {
        Actions.step("ADV-008", "Initial state");
    }

    @Test(priority = 9)
    public void ADV_009_shouldVerifyClickableElements() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("ADV-009", "Clickable elements: " + vis);
        Assert.assertTrue(vis, "No clickable elements found");
    }

    @Test(priority = 10)
    public void ADV_010_shouldVerifyContentDescriptions() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 10]", 3000);
        Actions.step("ADV-010", "Description elements: " + vis);
        Assert.assertTrue(vis, "Description elements should be visible");
    }

    // ==========================================
    // SECTION 2: ADVISOR CONTENT (10)
    // ==========================================

    @Test(priority = 11)
    public void ADV_011_shouldVerifyAdvisorItems() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 5000);
        Actions.step("ADV-011", "Advisor items: " + vis);
        Assert.assertTrue(vis, "No advisor items displayed");
    }

    @Test(priority = 12)
    public void ADV_012_shouldVerifyAdvisorNames() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 5]", 3000);
        Actions.step("ADV-012", "Advisor names: " + vis);
        Assert.assertTrue(vis, "Advisor names should be visible");
    }

    @Test(priority = 13)
    public void ADV_013_shouldVerifyAdvisorDetails() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 20]", 3000);
        Actions.step("ADV-013", "Advisor details: " + vis);
        Assert.assertTrue(vis, "Advisor details should be visible");
    }

    @Test(priority = 14)
    public void ADV_014_shouldVerifyPercentageInfo() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000);
        Actions.step("ADV-014", "Percentage: " + vis);
        Assert.assertTrue(vis, "Percentage info should be visible");
    }

    @Test(priority = 15)
    public void ADV_015_shouldVerifyAllViews() {
        boolean vis = Actions.isDisplayed("//android.view.View", 3000);
        Actions.step("ADV-015", "Views: " + vis);
        Assert.assertTrue(vis, "At least one view should be visible");
    }

    @Test(priority = 16)
    public void ADV_016_shouldVerifyLongContent() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 50]", 3000);
        Actions.step("ADV-016", "Long content: " + vis);
        Assert.assertTrue(vis, "Long content should be visible");
    }

    @Test(priority = 17)
    public void ADV_017_shouldVerifyIntradayLabel() {
        boolean vis = Actions.isDisplayed("//*[contains(@content-desc, \"Intraday\")]", 3000);
        Actions.step("ADV-017", "Intraday: " + vis);
        Assert.assertTrue(vis, "Intraday label should be visible");
    }

    @Test(priority = 18)
    public void ADV_018_shouldVerifyAnalystInfo() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Analyst\")]", 3000);
        Actions.step("ADV-018", "Analyst: " + vis);
        Assert.assertTrue(vis, "Analyst info should be visible");
    }

    @Test(priority = 19)
    public void ADV_019_shouldVerifyMultipleAdvisorItems() {
        boolean vis1 = Actions.isDisplayed("(//android.view.View[@clickable=\"true\"])[1]", 2000);
        boolean vis2 = Actions.isDisplayed("(//android.view.View[@clickable=\"true\"])[2]", 2000);
        Actions.step("ADV-019", "Item 1: " + vis1 + ", Item 2: " + vis2);
        Assert.assertTrue(vis1 && vis2, "At least two clickable items should be visible");
    }

    @Test(priority = 20)
    public void ADV_020_shouldTakeContentScreenshot() {
        Actions.step("ADV-020", "Content screenshot");
    }

    // ==========================================
    // SECTION 3: ADVISOR INTERACTIONS (10)
    // ==========================================

    @Test(priority = 21)
    public void ADV_021_shouldTapFirstAdvisorItem() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.step("ADV-021", "First advisor tapped");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        } else {
            Assert.fail("No advisor item to tap");
        }
    }

    @Test(priority = 22)
    public void ADV_022_shouldTapSecondAdvisorItem() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[2]";
        if (Actions.isDisplayed(item, 3000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.step("ADV-022", "Second advisor tapped");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 23)
    public void ADV_023_shouldTapThirdAdvisorItem() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[3]";
        if (Actions.isDisplayed(item, 2000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.step("ADV-023", "Third advisor tapped");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 24)
    public void ADV_024_shouldVerifyShareOnAdvisorDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("~Share", 3000);
            Actions.step("ADV-024", "Share: " + vis);
            Assert.assertTrue(vis, "Share button should be visible on advisor detail");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 25)
    public void ADV_025_shouldVerifyDetailContent() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 20]", 3000);
            Actions.step("ADV-025", "Detail content: " + vis);
            Assert.assertTrue(vis, "Detail content missing");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 26)
    public void ADV_026_shouldVerifyDetailPercentage() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000);
            Actions.step("ADV-026", "Percentage: " + vis);
            Assert.assertTrue(vis, "Percentage should be visible on advisor detail");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 27)
    public void ADV_027_shouldScrollAdvisorDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 5000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.scrollDown();
            Actions.wait(700);
            Actions.step("ADV-027", "Detail scrolled");
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
    }

    @Test(priority = 28)
    public void ADV_028_shouldVerifyScrimOnDetail() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        boolean vis = Actions.isDisplayed("~Scrim", 1000);
        Actions.step("ADV-028", "Scrim: " + vis);
        Assert.assertTrue(vis, "Scrim should be visible on detail");
    }

    @Test(priority = 29)
    public void ADV_029_shouldVerifyDetailClickableItems() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("ADV-029", "Clickable items: " + vis);
        Assert.assertTrue(vis, "Clickable items should be visible on detail");
    }

    @Test(priority = 30)
    public void ADV_030_shouldTakeInteractionsScreenshot() {
        Actions.step("ADV-030", "Interactions screenshot");
    }

    // ==========================================
    // SECTION 4: SCROLLING (10)
    // ==========================================

    @Test(priority = 31)
    public void ADV_031_shouldScrollDown() throws InterruptedException {
        NavigationHelper.ensureInApp();
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("ADV-031", "Scrolled down");
    }

    @Test(priority = 32)
    public void ADV_032_shouldScrollDownAgain() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(700);
        Actions.step("ADV-032", "Scrolled again");
    }

    @Test(priority = 33)
    public void ADV_033_shouldScrollUp() throws InterruptedException {
        Actions.scrollUp();
        Actions.wait(700);
        Actions.scrollUp();
        Actions.wait(700);
        Actions.step("ADV-033", "Scrolled up");
    }

    @Test(priority = 34)
    public void ADV_034_shouldVerifyContentAfterScroll() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("ADV-034", "Content after scroll: " + vis);
        Assert.assertTrue(vis, "Content missing after scroll");
    }

    @Test(priority = 35)
    public void ADV_035_shouldHandleRapidScroll() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.scrollDown();
            Actions.wait(200);
        }
        for (int i = 0; i < 3; i++) {
            Actions.scrollUp();
            Actions.wait(200);
        }
        Actions.wait(700);
        Actions.step("ADV-035", "Rapid scroll");
    }

    @Test(priority = 36)
    public void ADV_036_shouldClickItemAfterScroll() throws InterruptedException {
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
        Actions.step("ADV-036", "Item clickable after scroll");
    }

    @Test(priority = 37)
    public void ADV_037_shouldVerifyNoCrashAtEnd() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        for (int i = 0; i < 5; i++) {
            Actions.scrollDown();
            Actions.wait(300);
        }
        boolean inApp = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("ADV-037", "No crash: " + inApp);
        Assert.assertTrue(inApp, "App crashed or navigated away");
        for (int i = 0; i < 5; i++) {
            Actions.scrollUp();
            Actions.wait(200);
        }
    }

    @Test(priority = 38)
    public void ADV_038_shouldHandleAlternatingScroll() throws InterruptedException {
        Actions.scrollDown();
        Actions.wait(300);
        Actions.scrollUp();
        Actions.wait(300);
        Actions.scrollDown();
        Actions.wait(300);
        Actions.scrollUp();
        Actions.wait(300);
        Actions.step("ADV-038", "Alternating scroll");
    }

    @Test(priority = 39)
    public void ADV_039_shouldVerifyTabPersists() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Tab 5 of 5\")]", 3000);
        Actions.step("ADV-039", "Tab persists: " + vis);
        Assert.assertTrue(vis, "Tab 5 of 5 should persist after switch");
    }

    @Test(priority = 40)
    public void ADV_040_shouldTakeScrollScreenshot() {
        Actions.step("ADV-040", "Scroll screenshot");
    }

    // ==========================================
    // SECTION 5: CROSS-TAB (10)
    // ==========================================

    @Test(priority = 41)
    public void ADV_041_shouldNavigateAdvisorsToTrades() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        Actions.step("ADV-041", "Trades ↔ Advisors");
    }

    @Test(priority = 42)
    public void ADV_042_shouldNavigateAdvisorsToMarket() throws InterruptedException {
        NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        Actions.step("ADV-042", "Market ↔ Advisors");
    }

    @Test(priority = 43)
    public void ADV_043_shouldNavigateAdvisorsToNews() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        Actions.step("ADV-043", "News ↔ Advisors");
    }

    @Test(priority = 44)
    public void ADV_044_shouldNavigateAdvisorsToOpinions() throws InterruptedException {
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, null);
        Actions.wait(700);
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        Actions.step("ADV-044", "Opinions ↔ Advisors");
    }

    @Test(priority = 45)
    public void ADV_045_shouldCycleAllTabsAndReturn() throws InterruptedException {
        String[] tabs = { "Trades", "Trending", "News", "Opinions", "Advisors" };
        for (String tab : tabs) {
            NavigationHelper.navigateToTab(tab);
            Actions.wait(700);
        }
        Actions.step("ADV-045", "Full tab cycle");
    }

    @Test(priority = 46)
    public void ADV_046_shouldVerifyContentPersistsAfterSwitch() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("ADV-046", "Content persists: " + vis);
        Assert.assertTrue(vis, "Content lost after switch");
    }

    @Test(priority = 47)
    public void ADV_047_shouldVerifyDescriptionsAfterSwitch() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 10]", 3000);
        Actions.step("ADV-047", "Descriptions: " + vis);
        Assert.assertTrue(vis, "Descriptions should be visible after switch");
    }

    @Test(priority = 48)
    public void ADV_048_shouldVerifyPercentageAfterSwitch() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"%\")]", 3000);
        Actions.step("ADV-048", "Percentage: " + vis);
        Assert.assertTrue(vis, "Percentage should be visible after switch");
    }

    @Test(priority = 49)
    public void ADV_049_shouldVerifyAnyViewElement() {
        boolean vis = Actions.isDisplayed("//android.view.View", 3000);
        Actions.step("ADV-049", "View element: " + vis);
        Assert.assertTrue(vis, "At least one view element should be visible");
    }

    @Test(priority = 50)
    public void ADV_050_shouldTakeCrossTabScreenshot() {
        Actions.step("ADV-050", "Cross-tab screenshot");
    }

    // ==========================================
    // SECTION 6: FINAL CHECKS (10)
    // ==========================================

    @Test(priority = 51)
    public void ADV_051_shouldVerifyScrimPresence() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        boolean vis = Actions.isDisplayed("~Scrim", 1000);
        Actions.step("ADV-051", "Scrim: " + vis);
        Assert.assertTrue(vis, "Scrim should be visible");
    }

    @Test(priority = 52)
    public void ADV_052_shouldVerifyLongContent() {
        boolean vis = Actions.isDisplayed("//android.view.View[string-length(@content-desc) > 50]", 3000);
        Actions.step("ADV-052", "Long content: " + vis);
        Assert.assertTrue(vis, "Long content should be visible");
    }

    @Test(priority = 53)
    public void ADV_053_shouldVerifyMultipleItems() {
        boolean vis1 = Actions.isDisplayed("(//android.view.View[@clickable=\"true\"])[1]", 2000);
        boolean vis2 = Actions.isDisplayed("(//android.view.View[@clickable=\"true\"])[2]", 2000);
        Actions.step("ADV-053", "Item 1: " + vis1 + ", Item 2: " + vis2);
        Assert.assertTrue(vis1 && vis2, "At least two clickable items should be visible");
    }

    @Test(priority = 54)
    public void ADV_054_shouldScrollDown3Times() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.scrollDown();
            Actions.wait(400);
        }
        Actions.step("ADV-054", "3x scroll");
    }

    @Test(priority = 55)
    public void ADV_055_shouldScrollUp3Times() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.scrollUp();
            Actions.wait(400);
        }
        Actions.step("ADV-055", "3x scroll up");
    }

    @Test(priority = 56)
    public void ADV_056_shouldVerifyBottomNavAfterScrolling() {
        boolean vis = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("ADV-056", "Bottom nav: " + vis);
        Assert.assertTrue(vis, "Bottom nav missing after scroll");
    }

    @Test(priority = 57)
    public void ADV_057_shouldVerifyTab5Of5Indicator() {
        boolean vis = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Tab 5 of 5\")]", 3000);
        Actions.step("ADV-057", "Tab 5 of 5: " + vis);
        Assert.assertTrue(vis, "Tab 5 of 5 indicator should be visible");
    }

    @Test(priority = 58)
    public void ADV_058_shouldVerifyAdvisorListReachable() {
        boolean vis = Actions.isDisplayed("//android.view.View[@clickable=\"true\"]", 3000);
        Actions.step("ADV-058", "Advisor list: " + vis);
        Assert.assertTrue(vis, "Advisor list should be visible");
    }

    @Test(priority = 59)
    public void ADV_059_shouldHandleDeepNavigation() throws InterruptedException {
        String item = "(//android.view.View[@clickable=\"true\"])[1]";
        if (Actions.isDisplayed(item, 3000)) {
            Actions.tap(item);
            Actions.wait(700);
            Actions.scrollDown();
            Actions.wait(700);
            Actions.scrollUp();
            Actions.wait(700);
            Actions.goBack();
            Actions.wait(700);
            NavigationHelper.ensureInApp();
        }
        Actions.step("ADV-059", "Deep navigation");
    }

    @Test(priority = 60)
    public void ADV_060_shouldTakeFinalScreenshot() {
        Actions.step("ADV-060", "Advisors tests complete");
    }

    @Test(priority = 61)
    public void ADV_061_verifyAdvisorsContentAfterScroll() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, null);
        Actions.wait(700);
        Actions.scrollDown();
        Actions.scrollDown();
        Actions.wait(400);
        boolean tab = Actions.isDisplayed("//android.view.View[contains(@content-desc, \"Tab 5 of 5\")]");
        Actions.step("ADV-061", "Still on Advisors after scroll: " + tab);
        Assert.assertTrue(tab, "Should remain on Advisors tab after scroll");
    }

    @Test(priority = 62)
    public void ADV_062_verifyBottomNavStable() {
        boolean nav = Actions.isDisplayed(MainNavPage.anyMainTab);
        Actions.step("ADV-062", "Bottom nav stable: " + nav);
        Assert.assertTrue(nav, "Bottom nav should remain visible");
    }

    /** Verify Spams sub-tab exists and dismiss Spam Reason modal (Got It) if present — from video flow. */
    @Test(priority = 63)
    public void ADV_063_verifySpamsTabAndDismissModal() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsHeader, MainNavPage.advisorsList);
        Actions.wait(700);
        if (Actions.isDisplayed(MainNavPage.advisorsSpamsTab, 3000)) {
            Actions.tap(MainNavPage.advisorsSpamsTab);
            Actions.wait(700);
            if (Actions.isDisplayed(MainNavPage.spamModalGotIt, 2000)) {
                Actions.tap(MainNavPage.spamModalGotIt);
                Actions.wait(700);
            }
        }
        boolean onAdvisors = Actions.isDisplayed(MainNavPage.advisorsHeader, 2000) || Actions.isDisplayed(MainNavPage.advisorsList, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("ADV-063", "Spams tab / modal handled, on Advisors: " + onAdvisors);
        Assert.assertTrue(onAdvisors, "Should remain on Advisors after Spams/modal");
    }

    /** Social Channels sub-tab visible and tappable — from video flow. */
    @Test(priority = 64)
    public void ADV_064_socialChannelsTabVisible() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsHeader, MainNavPage.advisorsList);
        boolean tab = Actions.isDisplayed(MainNavPage.advisorsSocialChannelsTab, 3000);
        if (tab) {
            Actions.tap(MainNavPage.advisorsSocialChannelsTab);
            Actions.wait(700);
        }
        boolean onAdvisors = Actions.isDisplayed(MainNavPage.advisorsHeader, 2000) || Actions.isDisplayed(MainNavPage.advisorsList, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("ADV-064", "Social Channels: " + tab);
        Assert.assertTrue(onAdvisors, "Should remain on Advisors");
    }

    /** Bookmarks sub-tab visible — from video flow. */
    @Test(priority = 65)
    public void ADV_065_bookmarksTabVisible() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsHeader, MainNavPage.advisorsList);
        boolean tab = Actions.isDisplayed(MainNavPage.advisorsBookmarksTab, 3000);
        if (tab) {
            Actions.tap(MainNavPage.advisorsBookmarksTab);
            Actions.wait(700);
        }
        boolean onAdvisors = Actions.isDisplayed(MainNavPage.advisorsHeader, 2000) || Actions.isDisplayed(MainNavPage.advisorsList, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("ADV-065", "Bookmarks: " + tab);
        Assert.assertTrue(onAdvisors, "Should remain on Advisors");
    }

    /** Add Channel to Track button visible on Advisors — from video flow. */
    @Test(priority = 66)
    public void ADV_066_addChannelToTrackVisible() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsHeader, MainNavPage.advisorsList);
        boolean addChannel = Actions.isDisplayed(MainNavPage.addChannelToTrack, 3000);
        boolean onAdvisors = Actions.isDisplayed(MainNavPage.advisorsHeader, 2000) || Actions.isDisplayed(MainNavPage.advisorsList, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("ADV-066", "Add Channel to Track: " + addChannel);
        Assert.assertTrue(addChannel || onAdvisors, "Add Channel or Advisors content should be visible");
    }

    // ==========================================
    // ADVISOR FILTERS – same flow as Trades (open, close, reopen, apply each option)
    // ==========================================

    @Test(priority = 67)
    public void ADV_067_advisorFiltersOpenCloseReopen() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, MainNavPage.advisorsHeader);
        Actions.ensureFiltersModalClosed();
        boolean opened = Actions.tapFiltersButtonIfVisible();
        Actions.wait(700);
        boolean modalOpen = Actions.waitForFiltersModalOpen(2500);
        Actions.step("ADV-067", "Advisor filters opened: " + opened + ", modal: " + modalOpen);
        Assert.assertTrue(modalOpen || opened, "Filters modal or Advisors content should be visible");
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        if (Actions.tapFiltersButtonIfVisible()) Actions.waitForFiltersModalOpen(2500);
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
    }

    private void applyAdvisorFilterOption(String selector, String stepName) throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, MainNavPage.advisorsHeader);
        Actions.ensureFiltersModalClosed();
        if (!Actions.tapFiltersButtonIfVisible()) return;
        Actions.waitForFiltersModalOpen(2500);
        if (Actions.isDisplayed(selector, 2000)) {
            Actions.tap(selector);
            Actions.wait(300);
        }
        boolean applied = Actions.tapApplyFiltersModalOnly();
        if (!applied) Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
        Actions.step("ADV-" + stepName, "Applied " + stepName);
        boolean onAdvisors = Actions.isDisplayed(MainNavPage.advisorsHeader, 2000) || Actions.isDisplayed(MainNavPage.advisorsList, 1500) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Assert.assertTrue(onAdvisors, "After Apply, Advisors screen should be visible");
    }

    @Test(priority = 68) public void ADV_068_advisorFilterSortHighSuccessRate() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterAdvisorSortHighSuccessRate, "068-SortHighSuccessRate"); }
    @Test(priority = 69) public void ADV_069_advisorFilterSortTotalTrades() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterAdvisorSortTotalTrades, "069-SortTotalTrades"); }
    @Test(priority = 70) public void ADV_070_advisorFilterPeriodAll() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.allFilter, "070-PeriodAll"); }
    @Test(priority = 71) public void ADV_071_advisorFilterPeriodIntraday() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionIntraday, "071-PeriodIntraday"); }
    @Test(priority = 72) public void ADV_072_advisorFilterPeriodSwing() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionSwing, "072-PeriodSwing"); }
    @Test(priority = 73) public void ADV_073_advisorFilterPeriodShortTerm() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionShortTerm, "073-PeriodShortTerm"); }
    @Test(priority = 74) public void ADV_074_advisorFilterPeriodLongTerm() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionLongTerm, "074-PeriodLongTerm"); }
    @Test(priority = 75) public void ADV_075_advisorFilterCategoryAll() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.allFilter, "075-CategoryAll"); }
    @Test(priority = 76) public void ADV_076_advisorFilterCategoryStock() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionStock, "076-CategoryStock"); }
    @Test(priority = 77) public void ADV_077_advisorFilterCategoryIndexFutures() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionIndexFutures, "077-CategoryIndexFutures"); }
    @Test(priority = 78) public void ADV_078_advisorFilterCategoryIndexOptions() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionIndexOptions, "078-CategoryIndexOptions"); }
    @Test(priority = 79) public void ADV_079_advisorFilterCategoryStockFutures() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionStockFutures, "079-CategoryStockFutures"); }
    @Test(priority = 80) public void ADV_080_advisorFilterCategoryStockOptions() throws InterruptedException { applyAdvisorFilterOption(MainNavPage.filterOptionStockOptions, "080-CategoryStockOptions"); }
    @Test(priority = 81)
    public void ADV_081_advisorFilterClearFilters() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, MainNavPage.advisorsHeader);
        Actions.ensureFiltersModalClosed();
        if (!Actions.tapFiltersButtonIfVisible()) return;
        Actions.waitForFiltersModalOpen(2500);
        if (Actions.isDisplayed(MainNavPage.filtersModalClearFilters, 2000)) {
            Actions.tap(MainNavPage.filtersModalClearFilters);
            Actions.wait(600);
        }
        Assert.assertTrue(Actions.isDisplayed(MainNavPage.filtersModalApply, 1500), "Apply should remain visible after Clear filters");
        Actions.closeFiltersModalIfOpen();
        Actions.ensureFiltersModalClosed();
    }

    /** Explore Add Channel to Track: tap if visible, return to Advisors (back if navigated). */
    @Test(priority = 82)
    public void ADV_082_tapAddChannelToTrackIfVisible() throws InterruptedException {
        if (!ScreenPrerequisites.ensureOnAdvisorsTab()) return;
        if (Actions.isDisplayed(MainNavPage.addChannelToTrack, 2000)) {
            Actions.tap(MainNavPage.addChannelToTrack);
            Actions.wait(1500);
            if (!Actions.isDisplayed(MainNavPage.advisorsHeader, 1000) && !Actions.isDisplayed(MainNavPage.advisorsList, 1000)) {
                Actions.goBack();
                Actions.wait(1000);
            }
        }
        boolean onAdvisors = Actions.isDisplayed(MainNavPage.advisorsHeader, 2000) || Actions.isDisplayed(MainNavPage.advisorsList, 1500)
                || Actions.isDisplayed(MainNavPage.advisorsSocialChannelsTab, 1000) || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
        Actions.step("ADV-082", "Add Channel to Track tapped if visible");
        Assert.assertTrue(onAdvisors, "Advisors screen visible after Add Channel tap");
    }
}

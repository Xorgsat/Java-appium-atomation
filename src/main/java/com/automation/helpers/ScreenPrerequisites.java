package com.automation.helpers;

import com.automation.pages.MainNavPage;

/**
 * Verifies pre-requisites before test actions (e.g. correct screen/tab, modal state).
 * Use after app restart or crash: confirm we're on the expected screen before looking for elements.
 *
 * <p><b>Recovery after crash:</b> We do not re-run previous tests (e.g. "go back 5 tests").
 * Each test ensures its own pre-requisites at the start. For a test that taps a button inside
 * a modal that navigates to a different page: call the appropriate ensurePrerequisitesFor*Modal()
 * first, then perform the tap. On retry after a crash, the same test runs again and
 * re-establishes "section + modal open" in a few steps. See docs/FLOW_FRAMES.md.
 *
 * <p>Flow reference (ezgif-40d80cbde6b5ef22-jpg):
 * - frame-001 to ... = first 60s
 * - frame-001(1) to ... = second 60s
 * - frame-001(2) to ... = third 60s
 * - frame-001(4) to ... = fourth 60s
 * - frame-001(3) to ... = last seconds
 */
public final class ScreenPrerequisites {

    private static final int TAB_VERIFY_MS = 3000;
    private static final int MODAL_WAIT_MS = 2500;

    private ScreenPrerequisites() {}

    /**
     * Verify we're in the app (not splash/login/wrong app). If not, try to recover (dismiss overlay, back, activate app).
     * Call at the start of any test that assumes we're already inside the app.
     */
    public static void ensureInApp() throws InterruptedException {
        NavigationHelper.ensureInApp();
    }

    /**
     * Verify we're on the Trades screen (header or list visible). If not, navigate to Trades.
     * Use before any Trades-specific action (e.g. filter modal) so we recover after crash/restart.
     */
    public static boolean ensureOnTradesTab() throws InterruptedException {
        ensureInApp();
        boolean onTrades = Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, 1500)
                || Actions.isDisplayed(MainNavPage.tradeCards, 1000)
                || Actions.isDisplayed(MainNavPage.tradeAlertsTab, 1000)
                || Actions.isDisplayed(MainNavPage.filtersButton, 800)
                || Actions.isDisplayed(MainNavPage.filtersButtonFallback, 800);
        if (!onTrades) {
            NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
            Actions.wait(1000);
        }
        return Actions.isDisplayed(MainNavPage.tradeRecommendationsHeader, TAB_VERIFY_MS)
                || Actions.isDisplayed(MainNavPage.tradeCards, 1500)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
    }

    /**
     * Verify we're on the Trending (Market) screen. If not, navigate there.
     */
    public static boolean ensureOnTrendingTab() throws InterruptedException {
        ensureInApp();
        boolean onTrending = Actions.isDisplayed(MainNavPage.marketHeader, 1500)
                || Actions.isDisplayed(MainNavPage.trendingStocks, 1000)
                || Actions.isDisplayed(MainNavPage.filtersButton, 800);
        if (!onTrending) {
            NavigationHelper.navigateToTab("Trending", MainNavPage.marketTab, MainNavPage.marketHeader);
            Actions.wait(1000);
        }
        return Actions.isDisplayed(MainNavPage.marketHeader, TAB_VERIFY_MS)
                || Actions.isDisplayed(MainNavPage.trendingStocks, 1500)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
    }

    /**
     * Verify we're on the News screen. If not, navigate there.
     */
    public static boolean ensureOnNewsTab() throws InterruptedException {
        ensureInApp();
        boolean onNews = Actions.isDisplayed(MainNavPage.newsHeader, 1500)
                || Actions.isDisplayed(MainNavPage.newsArticles, 1000)
                || Actions.isDisplayed(MainNavPage.newsFilterButton, 800);
        if (!onNews) {
            NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
            Actions.wait(1000);
        }
        return Actions.isDisplayed(MainNavPage.newsHeader, TAB_VERIFY_MS)
                || Actions.isDisplayed(MainNavPage.newsArticles, 1500)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
    }

    /**
     * Verify we're on the Opinions screen. If not, navigate there.
     */
    public static boolean ensureOnOpinionsTab() throws InterruptedException {
        ensureInApp();
        boolean onOpinions = Actions.isDisplayed(MainNavPage.opinionHeader, 1500)
                || Actions.isDisplayed(MainNavPage.opinionList, 1000)
                || Actions.isDisplayed(MainNavPage.filtersButton, 800);
        if (!onOpinions) {
            NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, MainNavPage.opinionHeader);
            Actions.wait(1000);
        }
        return Actions.isDisplayed(MainNavPage.opinionHeader, TAB_VERIFY_MS)
                || Actions.isDisplayed(MainNavPage.opinionList, 1500)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
    }

    /**
     * Verify we're on the Advisors screen. If not, navigate there.
     * Use before any Advisors-specific test so we recover after crash/restart (default post-login is Trades).
     */
    public static boolean ensureOnAdvisorsTab() throws InterruptedException {
        ensureInApp();
        boolean onAdvisors = Actions.isDisplayed(MainNavPage.advisorsHeader, 1500)
                || Actions.isDisplayed(MainNavPage.advisorsList, 1000)
                || Actions.isDisplayed(MainNavPage.advisorsSocialChannelsTab, 800)
                || Actions.isDisplayed(MainNavPage.advisorsSpamsTab, 800);
        if (!onAdvisors) {
            NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, MainNavPage.advisorsHeader);
            Actions.wait(1000);
        }
        return Actions.isDisplayed(MainNavPage.advisorsHeader, TAB_VERIFY_MS)
                || Actions.isDisplayed(MainNavPage.advisorsList, 1500)
                || Actions.isDisplayed(MainNavPage.anyMainTab, 1500);
    }

    /**
     * Pre-requisite for interacting with the Trades filter modal: in app, on Trades tab, modal open.
     * If app restarted/crashed, recovers by navigating to Trades and opening the filter modal.
     *
     * @return true if the filter modal is open (Apply/Clear visible), false if we couldn't get there
     */
    public static boolean ensurePrerequisitesForTradesFilterModal() throws InterruptedException {
        ensureInApp();
        if (!ensureOnTradesTab()) return false;
        Actions.ensureTradesFiltersPanelClosed();
        Actions.wait(400);
        if (!Actions.tapTradesFiltersIfVisible()) return false;
        return Actions.waitForFiltersModalOpen(MODAL_WAIT_MS);
    }

    /**
     * Pre-requisite for interacting with the Trending filter modal.
     *
     * @return true if the filter modal is open
     */
    public static boolean ensurePrerequisitesForTrendingFilterModal() throws InterruptedException {
        ensureInApp();
        if (!ensureOnTrendingTab()) return false;
        Actions.ensureFiltersModalClosed();
        Actions.wait(400);
        if (!Actions.tapFiltersButtonIfVisible()) return false;
        return Actions.waitForFiltersModalOpen(MODAL_WAIT_MS);
    }

    /**
     * Pre-requisite for interacting with the News filter modal.
     *
     * @return true if the filter modal is open
     */
    public static boolean ensurePrerequisitesForNewsFilterModal() throws InterruptedException {
        ensureInApp();
        if (!ensureOnNewsTab()) return false;
        Actions.ensureFiltersModalClosed();
        Actions.wait(400);
        if (Actions.isDisplayed(MainNavPage.newsFilterButton, 1500)) Actions.tap(MainNavPage.newsFilterButton);
        else Actions.tapFiltersButtonIfVisible();
        return Actions.waitForFiltersModalOpen(MODAL_WAIT_MS);
    }

    /**
     * Pre-requisite for interacting with the Opinions filter modal.
     *
     * @return true if the filter modal is open
     */
    public static boolean ensurePrerequisitesForOpinionFilterModal() throws InterruptedException {
        ensureInApp();
        if (!ensureOnOpinionsTab()) return false;
        Actions.ensureFiltersModalClosed();
        Actions.wait(400);
        if (!Actions.tapFiltersButtonIfVisible()) return false;
        return Actions.waitForFiltersModalOpen(MODAL_WAIT_MS);
    }
}

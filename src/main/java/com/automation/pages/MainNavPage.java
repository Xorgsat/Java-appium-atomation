package com.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import com.automation.helpers.Actions;

/**
 * Main Navigation Page Object
 * Handles the main shell with bottom navbar and all tab screens.
 * Converted from tests/pages/mainNavPage.js (452 lines)
 *
 * SELECTOR STRATEGY:
 * - Use ~ (accessibility ID / Flutter Semantics) for simple content-desc values
 * - Use XPath contains() only for multiline content-desc (tab indicators,
 * cards)
 */
public class MainNavPage {

    // ==========================================
    // BOTTOM NAVIGATION
    // ==========================================
    public static final String bottomNavBar = "~bottom_navbar";
    // Using strict Accessibility IDs (Semantics)
    public static final String tradesTab = "~Trades\nTab 1 of 5";
    public static final String tradesTabFallback = "~Trades";
    public static final String marketTab = "~Trending\nTab 2 of 5";
    public static final String marketTabFallback = "~Trending";
    public static final String newsTab = "~News\nTab 3 of 5";
    public static final String newsTabFallback = "~News";
    public static final String opinionTab = "~Opinions\nTab 4 of 5";
    public static final String opinionTabFallback = "~Opinions";
    public static final String advisorsTab = "~Advisors\nTab 5 of 5";
    public static final String advisorsTabFallback = "~Advisors";

    // ==========================================
    // TRADE SCREEN ELEMENTS
    // ==========================================
    public static final String tradeRecommendationsHeader = "//android.view.View[contains(@content-desc, \"Trade Recommendations\")]";
    public static final String tradeAlertsTab = "//android.view.View[contains(@content-desc, \"Trade Alerts\")]";
    public static final String searchTradesField = "//android.widget.EditText";
    public static final String filtersButton = "//android.widget.ImageView[contains(@content-desc, \"Filters\")]";
    /** Fallback when Flutter uses semantics or different node (e.g. View). */
    public static final String filtersButtonFallback = "~Filters";
    public static final String filtersButtonAny = "//*[contains(@content-desc, \"Filters\")]";

    /** Trades Filters modal: close (X) button — use to dismiss modal before next test. */
    public static final String filtersModalClose = "//*[contains(@content-desc, \"Close\") or contains(@content-desc, \"close\")]";
    /** Trades Filters modal: Apply button — indicates modal is open. */
    public static final String filtersModalApply = "//*[contains(@content-desc, \"Apply\")]";
    /** Trades Filters modal: Clear filters button. */
    public static final String filtersModalClearFilters = "//*[contains(@content-desc, \"Clear filters\")]";
    /** Trades Filters modal: Instrument Type section label. */
    public static final String filtersModalInstrumentType = "//*[contains(@content-desc, \"Instrument Type\")]";
    /** Trades Filters modal: Holding Period section label. */
    public static final String filtersModalHoldingPeriod = "//*[contains(@content-desc, \"Holding Period\")]";
    /** Trades Filters modal: Source section label. */
    public static final String filtersModalSource = "//*[contains(@content-desc, \"Source\")]";
    /** Trades Filters modal: Advanced Filters section (collapsible). */
    public static final String filtersModalAdvancedFilters = "//*[contains(@content-desc, \"Advanced Filters\")]";
    /** Trades Filters modal: Posted On section (inside Advanced Filters when expanded). */
    public static final String filtersModalPostedOn = "//*[contains(@content-desc, \"Posted On\")]";
    /** Trades Filters modal: Personalise section. */
    public static final String filtersModalPersonalise = "//*[contains(@content-desc, \"Personalise\")]";
    /** Minimum Reward label/slider (e.g. "0%") — inside Advanced Filters when expanded. */
    public static final String filtersModalMinimumReward = "//*[contains(@content-desc, \"Minimum Reward\") or contains(@content-desc, \"Minimum reward\")]";
    /** Minimum Advisor Success Rate label/slider — inside Advanced Filters when expanded. */
    public static final String filtersModalMinimumAdvisorSuccessRate = "//*[contains(@content-desc, \"Minimum Advisor Success Rate\") or contains(@content-desc, \"Advisor Success Rate\")]";

    // Instrument Type options (buttons in modal; Stock is exact to avoid Stock Futures/Options)
    public static final String filterOptionStock = "//*[@content-desc='Stock' or (@content-desc and normalize-space(@content-desc)='Stock')]";
    public static final String filterOptionIndexFutures = "//*[contains(@content-desc, \"Index Futures\")]";
    public static final String filterOptionIndexOptions = "//*[contains(@content-desc, \"Index Options\")]";
    public static final String filterOptionStockFutures = "//*[contains(@content-desc, \"Stock Futures\")]";
    public static final String filterOptionStockOptions = "//*[contains(@content-desc, \"Stock Options\")]";
    // Holding Period options
    public static final String filterOptionIntraday = "//*[contains(@content-desc, \"Intraday\")]";
    public static final String filterOptionSwing = "//*[contains(@content-desc, \"Swing\")]";
    public static final String filterOptionShortTerm = "//*[contains(@content-desc, \"Short Term\")]";
    public static final String filterOptionLongTerm = "//*[contains(@content-desc, \"Long Term\")]";
    // Source options
    public static final String filterOptionPdf = "//*[contains(@content-desc, \"Pdf\")]";
    public static final String filterOptionTelegram = "//*[contains(@content-desc, \"Telegram\")]";
    public static final String filterOptionTwitter = "//*[contains(@content-desc, \"Twitter\")]";
    // Posted On options (inside Advanced Filters when expanded)
    public static final String filterOptionPostedToday = "//*[contains(@content-desc, \"Today\")]";
    public static final String filterOptionPostedThisWeek = "//*[contains(@content-desc, \"This Week\")]";
    public static final String filterOptionPostedThisMonth = "//*[contains(@content-desc, \"This Month\")]";
    // Personalise options
    public static final String filterOptionWatchlistedStocks = "//*[contains(@content-desc, \"Watchlisted Stocks\")]";
    public static final String filterOptionBookmarkedAdvisors = "//*[contains(@content-desc, \"Bookmarked Advisors\")]";
    public static final String filterOptionTradeSetForAlert = "//*[contains(@content-desc, \"Trade Set For Alert\")]";

    // Filter buttons (simple semantics)
    public static final String allFilter = "~All";
    public static final String openFilter = "~Open";
    public static final String closedFilter = "~Closed";
    public static final String relevantFilter = "~Relevant";
    public static final String recentFilter = "~Recent";
    public static final String noTradeFoundMessage = "//android.view.View[contains(@content-desc, \"No Trade Found\")]";
    /** Empty state: "No trades found for these filters" or suggestions (Short term Picks, Most recent F&O). */
    public static final String noTradesFoundForFilters = "//*[contains(@content-desc, \"No trades found\") or contains(@content-desc, \"Try these popular\")]";
    public static final String shortTermPicksSuggestion = "//*[contains(@content-desc, \"Short term Picks\") or contains(@content-desc, \"Most recent\")]";

    // ==========================================
    // TRADE DETAIL PAGE ELEMENTS
    // ==========================================
    public static final String tradeDetailEntry = "~Entry:";
    public static final String tradeDetailTarget = "~Target 1:";
    public static final String tradeDetailStopLoss = "~Stop Loss:";
    public static final String tradeDetailReward = "//android.view.View[contains(@content-desc, \"Reward\")]";
    public static final String tradeDetailRisk = "//android.view.View[contains(@content-desc, \"Risk\")]";
    public static final String tradeDetailCurrentReturns = "//android.view.View[contains(@content-desc, \"Current Returns\")]";
    public static final String tradeDetailMargin = "//android.view.View[contains(@content-desc, \"Approx Min\")]";
    public static final String tradeDetailQuantity = "//android.view.View[contains(@content-desc, \"Quantity\")]";
    public static final String tradeDetailSetAlert = "~Set alert";
    public static final String tradeDetailShare = "~Share";
    public static final String tradeDetailAdvisorInfo = "~Advisor Information";
    public static final String tradeDetailSentiment = "~Sentiment Analysis";
    public static final String tradeDetailTimeline = "~Trade Timeline";
    public static final String tradeDetailStockLabel = "~Stock";
    /** LTP on detail (Flutter may expose as content-desc or text) */
    public static final String tradeDetailLtp = "//*[contains(@content-desc, \"LTP\") or contains(@text, \"LTP\")]";
    /** Stock name/label on detail - flexible for "Stock", "Stock:", or combined semantics */
    public static final String tradeDetailStockName = "//*[contains(@content-desc, \"Stock\") or contains(@text, \"Stock\")]";
    public static final String tradeDetailIntraday = "~Intraday";
    public static final String tradeDetailEntryZone = "~Near Entry Zone";
    public static final String scrimOverlay = "~Scrim";

    /** Fallbacks for detail text detection (Flutter may merge semantics or use different labels) */
    public static final String tradeDetailEntryAny = "//*[contains(@content-desc, \"Entry\") or contains(@text, \"Entry\")]";
    public static final String tradeDetailTargetAny = "//*[contains(@content-desc, \"Target\") or contains(@text, \"Target\")]";
    public static final String tradeDetailStopLossAny = "//*[contains(@content-desc, \"Stop\") or contains(@content-desc, \"Loss\") or contains(@text, \"Stop\")]";
    public static final String tradeDetailBuySell = "//*[contains(@content-desc, \"BUY\") or contains(@content-desc, \"SELL\") or contains(@content-desc, \"Buy\") or contains(@content-desc, \"Sell\") or contains(@text, \"BUY\") or contains(@text, \"SELL\")]";
    public static final String tradeDetailEntryZoneAny = "//*[contains(@content-desc, \"Entry Zone\") or contains(@content-desc, \"Near Entry\") or contains(@text, \"Entry Zone\")]";
    /** Set alert / Share / Advisor / Sentiment / Timeline - flexible for casing and merged semantics */
    public static final String tradeDetailSetAlertAny = "//*[contains(@content-desc, \"Set alert\") or contains(@content-desc, \"Set Alert\") or contains(@content-desc, \"alert\")]";
    public static final String tradeDetailShareAny = "//*[contains(@content-desc, \"Share\") or contains(@text, \"Share\")]";
    public static final String tradeDetailAdvisorAny = "//*[contains(@content-desc, \"Advisor\") or contains(@content-desc, \"Information\")]";
    public static final String tradeDetailSentimentAny = "//*[contains(@content-desc, \"Sentiment\") or contains(@content-desc, \"Analysis\")]";
    public static final String tradeDetailTimelineAny = "//*[contains(@content-desc, \"Timeline\") or contains(@content-desc, \"Trade Timeline\")]";

    // ==========================================
    // TRENDING SECTION FILTERS (Filters modal on Market/Trending tab)
    // ==========================================
    /** Trending: Trade Period options (All, Intraday, Swing, Short Term, Long Term) — reuse filterOption* where same. */
    public static final String filterTrendingTypeNewTrade = "//*[contains(@content-desc, \"New Trade\")]";
    public static final String filterTrendingTypeTurningBullish = "//*[contains(@content-desc, \"Turning Bullish\")]";
    public static final String filterTrendingTypeTurningBearish = "//*[contains(@content-desc, \"Turning Bearish\")]";
    public static final String filterTrendingSentimentBullish = "//*[contains(@content-desc, \"Bullish\")]";
    public static final String filterTrendingSentimentBearish = "//*[contains(@content-desc, \"Bearish\")]";
    public static final String filterTrendingSortMostRecent = "//*[contains(@content-desc, \"Most Recent\")]";
    public static final String filterTrendingSortAnalystBullish = "//*[contains(@content-desc, \"Analyst Bullish\")]";
    public static final String filterTrendingSortAnalystBearish = "//*[contains(@content-desc, \"Analyst Bearish\")]";

    // ==========================================
    // NEWS SECTION FILTERS (Filters modal on News tab)
    // ==========================================
    public static final String filterNewsInstrumentStocks = "//*[contains(@content-desc, \"Stocks\")]";
    public static final String filterNewsInstrumentIndices = "//*[contains(@content-desc, \"Indices\")]";
    public static final String filterNewsInstrumentSectors = "//*[contains(@content-desc, \"Sectors\")]";
    public static final String filterNewsPeriodToday = "//*[contains(@content-desc, \"Today\")]";
    public static final String filterNewsPeriodYesterday = "//*[contains(@content-desc, \"Yesterday\")]";
    public static final String filterNewsPeriodLastWeek = "//*[contains(@content-desc, \"Last Week\")]";
    public static final String filterNewsSentimentPositive = "//*[contains(@content-desc, \"Positive\")]";
    public static final String filterNewsSentimentNegative = "//*[contains(@content-desc, \"Negative\")]";
    public static final String filterNewsSentimentNeutral = "//*[contains(@content-desc, \"Neutral\")]";
    public static final String filterNewsImpactHigh = "//*[contains(@content-desc, \"High\")]";
    public static final String filterNewsImpactMedium = "//*[contains(@content-desc, \"Medium\")]";
    public static final String filterNewsImpactLow = "//*[contains(@content-desc, \"Low\")]";
    public static final String filterNewsShowOnlyWithTrades = "//*[contains(@content-desc, \"Show only news with available trades\") or contains(@content-desc, \"available trades\")]";
    public static final String filterNewsSortNewest = "//*[contains(@content-desc, \"Newest\")]";
    public static final String filterNewsSortOldest = "//*[contains(@content-desc, \"Oldest\")]";
    public static final String filterNewsSortHighImpact = "//*[contains(@content-desc, \"High Impact\")]";
    public static final String filterNewsSortLowImpact = "//*[contains(@content-desc, \"Low Impact\")]";
    public static final String filterNewsSortPositiveSentiment = "//*[contains(@content-desc, \"Positive Sentiment\")]";
    public static final String filterNewsSortNegativeSentiment = "//*[contains(@content-desc, \"Negative Sentiment\")]";

    // ==========================================
    // OPINION SECTION FILTERS (Filters modal on Opinion tab)
    // ==========================================
    /** Opinion Status Open/Closed use openFilter, closedFilter. Periods/Instrument/Source reuse filterOption*. */
    public static final String filterOpinionSentimentBullish = "//*[contains(@content-desc, \"BULLISH\")]";
    public static final String filterOpinionSentimentBearish = "//*[contains(@content-desc, \"BEARISH\")]";
    public static final String filterOptionYoutube = "//*[contains(@content-desc, \"Youtube\")]";
    public static final String filterOpinionSortMostRecent = "//*[contains(@content-desc, \"Most Recent\")]";
    public static final String filterOpinionSortHighestReward = "//*[contains(@content-desc, \"Highest Reward\")]";
    public static final String filterOpinionSortSuccessRate = "//*[contains(@content-desc, \"Success Rate\")]";
    public static final String filterOpinionMinIndividualSuccessRate = "//*[contains(@content-desc, \"Minimum Individual Success Rate\") or contains(@content-desc, \"Individual Success Rate\")]";

    // ==========================================
    // ADVISOR SECTION FILTERS (Filters modal on Advisors tab)
    // ==========================================
    public static final String filterAdvisorSortHighSuccessRate = "//*[contains(@content-desc, \"High Success Rate\")]";
    public static final String filterAdvisorSortTotalTrades = "//*[contains(@content-desc, \"Total Trades\")]";
    /** Advisor Period and Category reuse All, Intraday, Swing, Short Term, Long Term, Stock, Index Futures, etc. */

    // ==========================================
    // MARKET/TRENDING SCREEN ELEMENTS
    // ==========================================
    public static final String marketHeader = "//android.view.View[contains(@content-desc, \"Market\")]";
    public static final String trendingStocks = "//android.view.View[contains(@content-desc, \"Trending Stocks\")]";
    public static final String trendingSectors = "//android.view.View[contains(@content-desc, \"Trending Sectors\")]";
    public static final String watchlistTab = "//android.view.View[contains(@content-desc, \"Watchlist\")]";
    public static final String nifty50 = "//android.view.View[contains(@content-desc, \"NIFTY 50\")]";
    public static final String niftyBank = "//android.view.View[contains(@content-desc, \"NIFTY BANK\")]";
    public static final String readMore = "~Read More";
    public static final String disclaimer = "//android.view.View[contains(@content-desc, \"Disclaimer\")]";
    public static final String topGainers = "//android.view.View[contains(@content-desc, \"Gainers\")]";
    public static final String topLosers = "//android.view.View[contains(@content-desc, \"Losers\")]";
    public static final String marketIndices = "//android.view.View[contains(@content-desc, \"Indices\")]";

    // ==========================================
    // NEWS SCREEN ELEMENTS
    // ==========================================
    public static final String newsHeader = "~News";
    public static final String latestNews = "~Latest";
    public static final String trendingNews = "~Trending";
    public static final String newsFilterButton = "~Filters";
    public static final String newsDismiss = "~Dismiss";
    public static final String newsEntitiesImpacted = "~Entities Impacted";
    public static final String newsStocksSection = "~Stocks";
    public static final String newsArticles = "//android.view.View[contains(@content-desc, \"CNBCTV18\")]";

    // ==========================================
    // OPINION SCREEN ELEMENTS
    // ==========================================
    public static final String opinionHeader = "~Opinions";
    public static final String opinionList = "//android.view.View[contains(@content-desc, \"opinion\")]";

    // ==========================================
    // ADVISORS SCREEN ELEMENTS
    // ==========================================
    public static final String advisorsHeader = "//android.view.View[contains(@content-desc, \"Advisors\")]";
    public static final String advisorsList = "//android.view.View[contains(@content-desc, \"Advisor\") or contains(@content-desc, \"advisor\")]";

    // ==========================================
    // HEADER ELEMENTS (Common across screens)
    // ==========================================
    public static final String appTitle = "~saras";
    public static final String searchIcon = "~Search";
    public static final String notificationIcon = "~Notifications";
    public static final String notificationBell = "//android.view.View[contains(@content-desc, \"notification\") or contains(@content-desc, \"bell\")]";

    // ==========================================
    // NOTIFICATIONS SCREEN
    // ==========================================
    public static final String notificationsHeader = "~Notifications";
    public static final String notificationsList = "//android.view.View[contains(@resource-id, \"notification\")]";
    public static final String noNotificationsMessage = "//android.view.View[contains(@content-desc, \"No notifications\")]";
    public static final String markAllReadButton = "~Mark all as read";
    public static final String budgetPicksAlert = "~Get instant Budget Picks alerts.";
    public static final String getNotifiedButton = "~Get notified";
    /** Filters button on Notifications screen. */
    public static final String notificationsFiltersButton = "//*[contains(@content-desc, \"Filters\")]";
    /** Custom Alerts tab/label on Notifications screen. */
    public static final String customAlertsTab = "//*[contains(@content-desc, \"Custom Alert\")]";

    // ==========================================
    // ADVISORS – SPAMS & MODAL
    // ==========================================
    public static final String advisorsSpamsTab = "//*[contains(@content-desc, \"Spams\")]";
    public static final String spamModalGotIt = "//*[contains(@content-desc, \"Got It\")]";
    /** Advisors: Social Channels, Bookmarks tabs (from video flow). */
    public static final String advisorsSocialChannelsTab = "//*[contains(@content-desc, \"Social Channels\")]";
    public static final String advisorsBookmarksTab = "//*[contains(@content-desc, \"Bookmarks\")]";
    public static final String addChannelToTrack = "//*[contains(@content-desc, \"Add Channel to Track\")]";

    // ==========================================
    // MODALS / DIALOGS (from video flow)
    // ==========================================
    /** Enable Notifications dialog (stock detail or Notification Settings). */
    public static final String enableNotificationsTitle = "//*[contains(@content-desc, \"Enable Notifications\")]";
    public static final String enableNotificationsLater = "//*[contains(@content-desc, \"Later\")]";
    public static final String enableNotificationsYesEnable = "//*[contains(@content-desc, \"Yes, Enable\") or contains(@content-desc, \"Yes,Enable\")]";
    public static final String enableNotificationsCancel = "//*[contains(@content-desc, \"Cancel\")]";
    public static final String enableNotificationsOpenSettings = "//*[contains(@content-desc, \"Open Settings\")]";

    // ==========================================
    // EMPTY STATES & MARKET
    // ==========================================
    /** Trending: empty state when filters yield no results. */
    public static final String noResultsForFilters = "//*[contains(@content-desc, \"No results for these filters\")]";
    /** Market: sector drill-down "New Trade" button. */
    public static final String newTradeButton = "//*[contains(@content-desc, \"New Trade\")]";
    /** "How to use saras?" promotional card on Trending. */
    public static final String howToUseSarasCard = "//*[contains(@content-desc, \"How to use saras\")]";

    // ==========================================
    // MY ACCOUNT / SETTINGS (from video flow)
    // ==========================================
    public static final String myAccountTitle = "//*[contains(@content-desc, \"My Account\")]";
    public static final String languageEnglish = "//*[contains(@content-desc, \"English\")]";
    public static final String languageHindi = "//*[contains(@content-desc, \"Hindi\")]";
    public static final String faqsTitle = "//*[contains(@content-desc, \"FAQs\")]";
    public static final String termsAndConditions = "//*[contains(@content-desc, \"Terms\") or contains(@content-desc, \"Conditions\")]";
    public static final String createCustomAlertButton = "//*[contains(@content-desc, \"Create Custom Alert\") or contains(@content-desc, \"Create New\")]";
    public static final String notificationSettingsTitle = "//*[contains(@content-desc, \"Notification Settings\")]";
    /** Logout success toast/snackbar. */
    public static final String logoutSuccessMessage = "//*[contains(@content-desc, \"Logout Successfully\") or contains(@content-desc, \"Logout\")]";

    // ==========================================
    // TRADE CARD SELECTORS (XPath)
    // ==========================================
    public static final String buyTradeCards = "//android.view.View[contains(@content-desc, \"LTP\") and contains(@content-desc, \"BUY\")]";
    public static final String sellTradeCards = "//android.view.View[contains(@content-desc, \"LTP\") and contains(@content-desc, \"SELL\")]";
    public static final String tradeCards = "//android.view.View[contains(@content-desc, \"LTP\")]";
    public static final String tradeCardAdvisor = "//android.view.View[contains(@content-desc, \"By:\")]";
    public static final String tradeCardRR = "//android.view.View[contains(@content-desc, \"R:R\")]";
    public static final String seeTradeDetails = "//android.view.View[contains(@content-desc, \"See Trade Details\")]";
    public static final String analystStreak = "//android.view.View[contains(@content-desc, \"Analyst Streak\")]";
    public static final String tutorialBanner = "//android.view.View[contains(@content-desc, \"How to find best trades\")]";
    /** Load more button on Trades list (when more results available). */
    public static final String loadMoreButton = "//*[contains(@content-desc, \"Load more\") or contains(@content-desc, \"load more\")]";

    // ==========================================
    // MARKET STOCK CARDS (XPath)
    // ==========================================
    public static final String marketStockCards = "//android.view.View[contains(@content-desc, \"Sentiment:\")]";

    // ==========================================
    // NEWS ENTITY CARDS (XPath)
    // ==========================================
    public static final String newsEntityCards = "//android.view.View[contains(@content-desc, \"Check stock\")]";

    // ==========================================
    // APP BOUNDARY GUARD (from element dumps: resource-id)
    // ==========================================
    public static final String anyMainTab = "//*[contains(@content-desc, \"Tab\") and contains(@content-desc, \"of 5\")]";
    /** From element dumps: main_screen / trade_screen — use as fallback when content-desc varies. */
    public static final String mainScreenResourceId = "//*[@resource-id='main_screen']";
    public static final String tradeScreenResourceId = "//*[@resource-id='trade_screen']";

    // ==========================================
    // DYNAMIC SELECTOR METHODS
    // ==========================================

    public static String getTradeCard(int index) {
        return "(//android.view.View[contains(@content-desc, \"LTP\")])[" + index + "]";
    }

    public static String getMarketStockCard(int index) {
        return "(//android.view.View[contains(@content-desc, \"Sentiment:\")])[" + index + "]";
    }

    public static String getNewsArticle(int index) {
        return "(//android.view.View[contains(@content-desc, \"CNBCTV18\")])[" + index + "]";
    }

    public static String getNewsEntityCard(int index) {
        return "(//android.view.View[contains(@content-desc, \"Check stock\")])[" + index + "]";
    }

    public static String getAdvisorCard(int index) {
        return "(//android.view.View[contains(@content-desc, \"Advisor\") or contains(@content-desc, \"advisor\")])["
                + index + "]";
    }

    public static String stockItem(int index) {
        return "(//android.view.View[@clickable=\"true\"])[" + index + "]";
    }

    /** @deprecated Use getNewsArticle() instead */
    @Deprecated
    public static String getNewsItem(int index) {
        return getNewsArticle(index);
    }

    /**
     * Screen identity — Section 3. True when any main tab indicator is visible (we are inside the app).
     */
    public static boolean isAt(AndroidDriver driver) {
        if (driver == null) return false;
        return Actions.isDisplayed(anyMainTab, 2000) || Actions.isDisplayed(mainScreenResourceId, 1000) || Actions.isDisplayed(tradeScreenResourceId, 1000);
    }
}

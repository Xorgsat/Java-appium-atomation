package com.automation.helpers;

import java.util.HashMap;
import java.util.Map;

/**
 * Navigation Helper
 * Handles tab navigation with the bottom navbar.
 * Uses Flutter Semantics (accessibility ID) selectors via ~ prefix.
 * Falls back to content-desc xpath if selectors fail.
 * Converted from tests/helpers/navigationHelper.js
 */
public class NavigationHelper {

    // Tab number mapping (for "Tab N of 5" pattern)
    private static final Map<String, Integer> TAB_NUMBERS = new HashMap<>();
    static {
        TAB_NUMBERS.put("Trades", 1);
        TAB_NUMBERS.put("Trending", 2);
        TAB_NUMBERS.put("News", 3);
        TAB_NUMBERS.put("Opinions", 4);
        TAB_NUMBERS.put("Advisors", 5);
    }

    // Known tab selectors for single-arg convenience method
    private static final Map<String, String> TAB_SELECTORS = new HashMap<>();
    // Fallback selectors when primary (e.g. "Tab 2 of 5") is missing (e.g. after UiAutomator2 glitch)
    private static final Map<String, String> TAB_SELECTORS_FALLBACK = new HashMap<>();
    static {
        TAB_SELECTORS.put("Trades", com.automation.pages.MainNavPage.tradesTab);
        TAB_SELECTORS.put("Trending", com.automation.pages.MainNavPage.marketTab);
        TAB_SELECTORS.put("News", com.automation.pages.MainNavPage.newsTab);
        TAB_SELECTORS.put("Opinions", com.automation.pages.MainNavPage.opinionTab);
        TAB_SELECTORS.put("Advisors", com.automation.pages.MainNavPage.advisorsTab);
        TAB_SELECTORS_FALLBACK.put("Trades", com.automation.pages.MainNavPage.tradesTabFallback);
        TAB_SELECTORS_FALLBACK.put("Trending", com.automation.pages.MainNavPage.marketTabFallback);
        TAB_SELECTORS_FALLBACK.put("News", com.automation.pages.MainNavPage.newsTabFallback);
        TAB_SELECTORS_FALLBACK.put("Opinions", com.automation.pages.MainNavPage.opinionTabFallback);
        TAB_SELECTORS_FALLBACK.put("Advisors", com.automation.pages.MainNavPage.advisorsTabFallback);
    }

    /**
     * Navigate to a tab using just the name — resolves the selector automatically.
     */
    public static void navigateToTab(String tabName) throws InterruptedException {
        navigateToTab(tabName, TAB_SELECTORS.get(tabName), null);
    }

    /**
     * Navigate to a tab using multiple strategies:
     * 1. Direct selector (if provided)
     * 2. content-desc Tab indicator
     *
     * @param tabName        Name of tab (Trades, Trending, News, Opinions,
     *                       Advisors)
     * @param tabSelector    Optional selector for the tab (can be null)
     * @param verifySelector Optional selector to verify landing (can be null)
     */
    public static void navigateToTab(String tabName, String tabSelector, String verifySelector)
            throws InterruptedException {
        if (navigateToTabOnce(tabName, tabSelector, verifySelector)) {
            return;
        }
        // Retry once after short wait (tab bar may appear late after suite start or recovery)
        System.out.println("⏳ Retrying navigate to tab: " + tabName + " after 3s...");
        Thread.sleep(3000);
        if (navigateToTabOnce(tabName, tabSelector, verifySelector)) {
            return;
        }
        System.out.println("❌ Failed to navigate to tab: " + tabName);
    }

    private static boolean navigateToTabOnce(String tabName, String tabSelector, String verifySelector)
            throws InterruptedException {
        // If stuck on overlay/dialog, try to dismiss so we can see the tab bar
        if (!isInApp()) {
            Actions.tryDismissOverlay();
            Actions.wait(500);
        }
        // Strategy 1a: Use provided selector
        if (tabSelector != null && tryTapAndVerify(tabSelector, verifySelector)) {
            return true;
        }
        // Strategy 1b: Fallback selector (e.g. "~Trending" when "~Trending\nTab 2 of 5" fails)
        String fallback = TAB_SELECTORS_FALLBACK.get(tabName);
        if (fallback != null && tryTapAndVerify(fallback, verifySelector)) {
            return true;
        }

        // Strategy 2: Use content-desc contains for tab name (and "Market" for Trending)
        Integer tabNum = TAB_NUMBERS.get(tabName);
        if (tabNum != null) {
            for (String name : new String[] { tabName, ("Trending".equals(tabName) ? "Market" : null) }) {
                if (name == null) continue;
                try {
                    String tabSel = "//android.view.View[contains(@content-desc, \"" + name + "\")]";
                    if (Actions.waitForVisible(tabSel, 10000)) {
                        Actions.tap(tabSel);
                        Actions.wait(800);
                        return true;
                    }
                } catch (Exception e) {
                    // continue
                }
            }
        }
        return false;
    }

    private static boolean tryTapAndVerify(String tabSelector, String verifySelector) throws InterruptedException {
        try {
            if (tabSelector == null || !Actions.waitForVisible(tabSelector, 10000)) {
                return false;
            }
            Actions.tap(tabSelector);
            Actions.wait(800);
            if (verifySelector != null && !Actions.waitForVisible(verifySelector, 10000)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            // fall through
        }
        return false;
    }

    /**
     * Check if we are still inside the app (tab bar or any main section content visible).
     * Uses multiple indicators so we don't falsely think we're "outside" when the tab bar is slow or has different semantics.
     */
    public static boolean isInApp() {
        try {
            String anyTab = "//*[contains(@content-desc, \"Tab\") and contains(@content-desc, \"of 5\")]";
            if (Actions.isDisplayed(anyTab, 1500)) return true;
            if (Actions.isDisplayed(com.automation.pages.MainNavPage.tradeRecommendationsHeader, 800)) return true;
            if (Actions.isDisplayed(com.automation.pages.MainNavPage.marketHeader, 800)) return true;
            if (Actions.isDisplayed(com.automation.pages.MainNavPage.newsHeader, 800)) return true;
            if (Actions.isDisplayed(com.automation.pages.MainNavPage.opinionHeader, 800)) return true;
            if (Actions.isDisplayed(com.automation.pages.MainNavPage.advisorsHeader, 800)) return true;
            if (Actions.isDisplayed(com.automation.pages.MainNavPage.tradeCards, 800)) return true;
            if (Actions.isDisplayed(com.automation.pages.MainNavPage.filtersButton, 600)) return true;
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Ensure we are inside the app; if not, try to recover.
     * Does not press Back when our app is in foreground (Back at root can exit the app and make it look like "app closing on its own").
     */
    public static void ensureInApp() throws InterruptedException {
        if (isInApp())
            return;

        System.out.println("⚠️ Appears to be outside app. Attempting recovery...");

        boolean ourAppInForeground = DriverManager.isAppInForeground();

        if (ourAppInForeground) {
            // We're in our app but isInApp() didn't see the tab bar. Do NOT call tryDismissOverlay() here:
            // it taps "Close"/"Cancel"/"OK" and can hit an app-level close/exit control, closing the app after every test.
            // Only bring app to front and re-check.
            DriverManager.activateApp();
            Actions.wait(1500);
            if (isInApp()) {
                System.out.println("✅ Recovered via activateApp");
                return;
            }
            System.out.println("⚠️ Could not recover. Continuing anyway...");
            return;
        }

        // Actually in another app or launcher — try overlay dismiss, then Back, then activate.
        if (Actions.tryDismissOverlay()) {
            Actions.wait(1000);
            if (isInApp()) {
                System.out.println("✅ Recovered by dismissing overlay");
                return;
            }
        }
        try {
            Actions.goBack();
            Actions.wait(1500);
            if (isInApp()) {
                System.out.println("✅ Recovered via back button");
                return;
            }
        } catch (Exception ignored) {
        }
        try {
            DriverManager.activateApp();
            Actions.wait(2000);
            if (isInApp()) {
                System.out.println("✅ Recovered via activateApp");
                return;
            }
        } catch (Exception ignored) {
        }
        System.out.println("⚠️ Could not recover. Continuing anyway...");
    }
}

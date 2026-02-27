package com.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import com.automation.helpers.Actions;

/**
 * Home Page Object (Dashboard)
 * Selectors for stock recommendations and main navigation
 * Converted from tests/pages/homePage.js
 */
public class HomePage {

    // Main Tab Navigation
    public static final String homeTab = "~Home";
    public static final String profileTab = "~Profile";

    // Stock Recommendations Section
    public static final String recommendationsHeader = "//android.view.View[contains(@content-desc, \"Recommendations\")]";
    public static final String stockList = "//android.view.View[contains(@resource-id, \"stock_list\")]";
    public static final String firstStockItem = "(//android.view.View[@clickable=\"true\"])[1]";

    // Dashboard Elements
    public static final String refreshButton = "~Refresh";
    public static final String searchButton = "~Search";

    /**
     * Get stock item selector by name
     */
    public static String stockItem(String stockName) {
        return "~" + stockName;
    }

    /** Screen identity — Section 3. True when dashboard (recommendations or home tab) is visible. */
    public static boolean isAt(AndroidDriver driver) {
        if (driver == null) return false;
        return Actions.isDisplayed(recommendationsHeader, 2000) || Actions.isDisplayed(homeTab, 1500) || Actions.isDisplayed(searchButton, 1500);
    }
}

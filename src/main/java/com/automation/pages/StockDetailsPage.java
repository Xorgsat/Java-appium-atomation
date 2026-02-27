package com.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import com.automation.helpers.Actions;

/**
 * Stock Details Page Object
 * Selectors for the stock details screen
 * Converted from tests/pages/stockDetailsPage.js
 */
public class StockDetailsPage {

    public static final String pageTitle = "//android.view.View[contains(@content-desc, \"Details\") or contains(@content-desc, \"Analysis\")]";
    public static final String buyButton = "~Buy";
    public static final String sellButton = "~Sell";
    public static final String backButton = "//android.widget.Button[contains(@content-desc, \"Back\")] | //android.view.View[@content-desc=\"Back\"]";

    /** Screen identity — Section 3. True when detail screen (title or buy/sell) is visible. */
    public static boolean isAt(AndroidDriver driver) {
        if (driver == null) return false;
        return Actions.isDisplayed(pageTitle, 2000) || Actions.isDisplayed(buyButton, 1500) || Actions.isDisplayed(sellButton, 1500);
    }
}

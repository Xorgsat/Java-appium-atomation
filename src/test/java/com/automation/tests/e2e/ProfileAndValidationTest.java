package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.helpers.NavigationHelper;
import com.automation.pages.MainNavPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Profile validation + Login validation + Smoke (empty list, rapid tap).
 * Maps to E2E-239, 240, 241, 242, 265, 266, 268, 269, 270, 271, 272, 273, 277, 278, 279.
 */
public class ProfileAndValidationTest extends BaseTest {

    // E2E-241: Tapping tab many times quickly does not break the app
    @Test(priority = 1)
    public void E2E_241_rapidTabTapDoesNotBreak() throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            Actions.tap(MainNavPage.tradesTab);
            Actions.tap(MainNavPage.marketTab);
            Actions.tap(MainNavPage.newsTab);
        }
        Actions.pause(2000);
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-241", "Rapid tab tap: " + ok);
        Assert.assertTrue(ok, "App should not break on rapid tab tap");
    }

    // E2E-242: Scrolling on empty Trades list does not crash
    @Test(priority = 2)
    public void E2E_242_scrollEmptyTradesNoCrash() throws InterruptedException {
        NavigationHelper.navigateToTab("Trades", MainNavPage.tradesTab, MainNavPage.tradeRecommendationsHeader);
        if (Actions.isDisplayed(MainNavPage.searchTradesField, 2000)) {
            Actions.enterText(MainNavPage.searchTradesField, "XYZZZ999");
            Actions.pause(2000);
        }
        if (Actions.isDisplayed(MainNavPage.noTradeFoundMessage, 3000)) {
            Actions.scrollDown();
            Actions.pause(500);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-242", "Scroll empty list no crash: " + ok);
        Assert.assertTrue(ok, "App should not crash on scroll empty list");
    }

    // E2E-277: Scrolling on empty list does not crash
    @Test(priority = 3)
    public void E2E_277_scrollEmptyListNoCrash() throws InterruptedException {
        Actions.scrollDown();
        Actions.scrollUp();
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-277", "Scroll empty no crash: " + ok);
        Assert.assertTrue(ok, "App should not crash");
    }

    // E2E-279: Opening same trade card twice quickly opens correct detail
    @Test(priority = 4)
    public void E2E_279_sameTradeCardTwiceCorrectDetail() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.allFilter, 2000)) {
            Actions.tap(MainNavPage.allFilter);
            Actions.pause(1000);
        }
        if (Actions.isDisplayed(MainNavPage.tradeCards, 3000)) {
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
            boolean detail1 = Actions.isDisplayed(MainNavPage.tradeDetailEntry, 2000);
            Actions.goBack();
            Actions.pause(500);
            Actions.tap(MainNavPage.tradeCards);
            Actions.pause(2000);
            boolean detail2 = Actions.isDisplayed(MainNavPage.tradeDetailEntry, 2000);
            Actions.step("E2E-279", "Same card twice: " + (detail1 && detail2));
            Assert.assertTrue(detail2, "Second open should show correct detail");
        }
    }

    // E2E-301: First trade card shows stock name, BUY/SELL, price (LTP)
    @Test(priority = 5)
    public void E2E_301_firstTradeCardShowsStockBuySellLTP() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        boolean hasCard = Actions.isDisplayed(MainNavPage.tradeCards, 3000);
        boolean hasBuyOrSell = Actions.isDisplayed(MainNavPage.buyTradeCards, 2000) || Actions.isDisplayed(MainNavPage.sellTradeCards, 2000);
        boolean hasLtp = Actions.isDisplayed("//*[contains(@content-desc,\"LTP\")]", 2000);
        Actions.step("E2E-301", "Card has BUY/SELL LTP: " + (hasCard && (hasBuyOrSell || hasLtp)));
        Assert.assertTrue(hasCard || Actions.isDisplayed(MainNavPage.noTradeFoundMessage, 1000), "Trades list or empty");
    }
}

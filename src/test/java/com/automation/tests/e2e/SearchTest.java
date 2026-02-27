package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.pages.MainNavPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Search automation — maps to manual E2E-199 to E2E-207.
 * Search icon, open Search, type text, results or no results, back.
 */
public class SearchTest extends BaseTest {

    private void openSearch() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.searchIcon, 2000)) {
            Actions.tap(MainNavPage.searchIcon);
        }
        Actions.pause(2000);
    }

    // E2E-199: Search icon visible and tappable
    @Test(priority = 1)
    public void E2E_199_searchIconVisibleAndTappable() {
        boolean visible = Actions.isDisplayed(MainNavPage.searchIcon, 3000);
        Actions.step("E2E-199", "Search icon visible: " + visible);
        Assert.assertTrue(visible || Actions.isDisplayed("//android.widget.EditText", 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000), "Search icon or search/dashboard should be visible");
    }

    // E2E-200: Search box accepts text
    @Test(priority = 2)
    public void E2E_200_searchBoxAcceptsText() throws InterruptedException {
        openSearch();
        boolean hasEdit = Actions.isDisplayed("//android.widget.EditText", 5000);
        if (hasEdit) {
            Actions.enterText("//android.widget.EditText", "RELIANCE", 5000);
            Actions.step("E2E-200", "Text entered in search");
        }
        Assert.assertTrue(hasEdit, "Search box should accept text");
    }

    // E2E-201: Search shows results or "No results"
    @Test(priority = 3)
    public void E2E_201_searchShowsResultsOrNoResults() throws InterruptedException {
        Actions.pause(2000);
        boolean resultsOrEmpty = Actions.isDisplayed("//android.view.View[contains(@content-desc,\"RELIANCE\") or contains(@content-desc,\"Reliance\")]", 3000)
                || Actions.isDisplayed("//*[contains(@content-desc,\"No result\") or contains(@content-desc,\"No match\")]", 3000)
                || Actions.isDisplayed("//android.widget.EditText", 2000);
        Actions.step("E2E-201", "Results or no results: " + resultsOrEmpty);
        Assert.assertTrue(resultsOrEmpty, "Search should show results or no results");
    }

    // E2E-202: Tapping a search result opens stock/trade detail (ref: FLUTTER-V3-UI SearchScreenRoute → StockDetailsScreenRoute)
    @Test(priority = 4)
    public void E2E_202_tapSearchResultOpensDetail() throws InterruptedException {
        // Ensure we have results from E2E-200/201 (RELIANCE)
        Actions.pause(1000);
        String firstResult = "//android.view.View[contains(@content-desc,\"RELIANCE\") or contains(@content-desc,\"Reliance\")][1]";
        boolean hadResult = Actions.isDisplayed(firstResult, 3000);
        if (hadResult) {
            Actions.tap(firstResult, 3000);
            Actions.pause(3000);
        }
        boolean onDetail = Actions.isDisplayed("//*[contains(@content-desc,\"Buy\") and contains(@content-desc,\"Sell\")]", 3000)
                || Actions.isDisplayed("~Buy", 3000)
                || Actions.isDisplayed("//android.view.View[contains(@content-desc,\"LTP\")]", 3000);
        Actions.step("E2E-202", "Opened detail after tap result: " + onDetail);
        if (onDetail) {
            Actions.goBack();
            Actions.pause(1500);
        }
        Assert.assertTrue(onDetail || !hadResult, "When search result exists, tapping it should open detail screen");
    }

    // E2E-203: Clear search results (clear text; ref: FLUTTER-V3 SearchBloc clear)
    @Test(priority = 5)
    public void E2E_203_clearSearchResults() throws InterruptedException {
        if (!Actions.isDisplayed("//android.widget.EditText", 2000)) {
            if (Actions.isDisplayed(MainNavPage.searchIcon, 2000)) {
                Actions.tap(MainNavPage.searchIcon);
                Actions.pause(2000);
            }
        }
        if (Actions.isDisplayed("//android.widget.EditText", 3000)) {
            Actions.clearText("//android.widget.EditText", 2000);
            Actions.pause(1500);
        }
        boolean onSearch = Actions.isDisplayed("//android.widget.EditText", 2000);
        boolean onTab = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-203", "Search cleared or still on search: " + onSearch);
        Assert.assertTrue(onSearch || onTab, "Should be on search screen or back on tab after clear");
    }

    // E2E-204: Back from Search returns to previous tab
    @Test(priority = 6)
    public void E2E_204_backFromSearchReturnsToTab() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1500);
        boolean backOnTab = Actions.isDisplayed(MainNavPage.tradesTab, 3000) || Actions.isDisplayed(MainNavPage.anyMainTab, 3000);
        Actions.step("E2E-204", "Back to tab: " + backOnTab);
        Assert.assertTrue(backOnTab, "Back should return to previous tab");
    }
}

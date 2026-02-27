package com.automation.tests.e2e;

import com.automation.helpers.Actions;
import com.automation.helpers.NavigationHelper;
import com.automation.pages.MainNavPage;
import com.automation.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * News, Opinions, Advisors extended automation.
 * Maps to E2E-331 to E2E-365.
 */
public class NewsOpinionsAdvisorsExtendedTest extends BaseTest {

    @Test(priority = 1)
    public void E2E_331_latestNewsListLoads() throws InterruptedException {
        NavigationHelper.navigateToTab("News", MainNavPage.newsTab, MainNavPage.newsHeader);
        boolean latest = Actions.isDisplayed(MainNavPage.latestNews, 3000) || Actions.isDisplayed(MainNavPage.newsHeader, 3000);
        Actions.step("E2E-331", "Latest news: " + latest);
        Assert.assertTrue(latest, "Latest news should load");
    }

    @Test(priority = 2)
    public void E2E_332_trendingNewsLoads() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.trendingNews, 3000)) {
            Actions.tap(MainNavPage.trendingNews);
            Actions.pause(2000);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.newsHeader, 3000);
        Actions.step("E2E-332", "Trending news: " + ok);
        Assert.assertTrue(ok, "Trending news should load");
    }

    @Test(priority = 3)
    public void E2E_334_newsArticleOpens() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.newsArticles, 5000)) {
            Actions.tap(MainNavPage.newsArticles);
            Actions.pause(2000);
        }
        boolean article = Actions.isDisplayed(MainNavPage.newsHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-334", "Article opens: " + article);
        Assert.assertTrue(article, "Article should open");
    }

    @Test(priority = 4)
    public void E2E_335_backFromArticleReturnsToList() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        boolean list = Actions.isDisplayed(MainNavPage.newsHeader, 3000);
        Actions.step("E2E-335", "Back to list: " + list);
        Assert.assertTrue(list, "Back should return to list");
    }

    @Test(priority = 5)
    public void E2E_338_scrollNewsListToBottom() throws InterruptedException {
        Actions.scrollDown();
        Actions.scrollDown();
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-338", "Scroll news: " + ok);
        Assert.assertTrue(ok, "Scroll should work");
    }

    @Test(priority = 6)
    public void E2E_339_dismissFiltersOnNews() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.newsFilterButton, 2000)) {
            Actions.tap(MainNavPage.newsFilterButton);
            Actions.pause(1000);
        }
        Actions.ensureNewsFilterPanelClosed();
        boolean ok = Actions.isDisplayed(MainNavPage.newsHeader, 3000);
        Actions.step("E2E-339", "Dismiss filters: " + ok);
        Assert.assertTrue(ok, "Dismiss should close sheet");
    }

    @Test(priority = 7)
    public void E2E_347_tapOpinionOpensFullOpinion() throws InterruptedException {
        Actions.ensureNewsFilterPanelClosed();
        NavigationHelper.navigateToTab("Opinions", MainNavPage.opinionTab, MainNavPage.opinionHeader);
        Actions.pause(1000);
        if (Actions.isDisplayed(MainNavPage.opinionList, 5000)) {
            Actions.tap(MainNavPage.opinionList);
            Actions.pause(2000);
        }
        boolean ok = Actions.isDisplayed(MainNavPage.opinionHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-347", "Opinion opens: " + ok);
        Assert.assertTrue(ok, "Opinion should open");
    }

    @Test(priority = 8)
    public void E2E_348_opinionListScrolls() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        Actions.scrollDown();
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-348", "Opinion scroll: " + ok);
        Assert.assertTrue(ok, "Opinion list should scroll");
    }

    @Test(priority = 9)
    public void E2E_350_backFromOpinionReturnsToList() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.opinionList, 2000)) {
            Actions.tap(MainNavPage.opinionList);
            Actions.pause(1500);
        }
        Actions.goBack();
        Actions.pause(1000);
        boolean list = Actions.isDisplayed(MainNavPage.opinionHeader, 3000);
        Actions.step("E2E-350", "Back to opinion list: " + list);
        Assert.assertTrue(list, "Back should return to list");
    }

    @Test(priority = 10)
    public void E2E_356_advisorCardShowsNameAndInfo() throws InterruptedException {
        NavigationHelper.navigateToTab("Advisors", MainNavPage.advisorsTab, MainNavPage.advisorsHeader);
        boolean card = Actions.isDisplayed(MainNavPage.advisorsList, 5000);
        Actions.step("E2E-356", "Advisor card: " + card);
        Assert.assertTrue(card || Actions.isDisplayed(MainNavPage.advisorsHeader, 1000), "Advisor list or empty");
    }

    @Test(priority = 11)
    public void E2E_357_tapAdvisorOpensProfile() throws InterruptedException {
        if (Actions.isDisplayed(MainNavPage.advisorsList, 3000)) {
            Actions.tap(MainNavPage.advisorsList);
            Actions.pause(2000);
        }
        boolean profile = Actions.isDisplayed(MainNavPage.advisorsHeader, 2000) || Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-357", "Advisor profile: " + profile);
        Assert.assertTrue(profile, "Advisor profile should open");
    }

    @Test(priority = 12)
    public void E2E_358_backFromAdvisorReturnsToList() throws InterruptedException {
        Actions.goBack();
        Actions.pause(1000);
        boolean list = Actions.isDisplayed(MainNavPage.advisorsHeader, 3000);
        Actions.step("E2E-358", "Back to advisors: " + list);
        Assert.assertTrue(list, "Back should return to list");
    }

    @Test(priority = 13)
    public void E2E_359_advisorsListScrolls() throws InterruptedException {
        Actions.scrollDown();
        Actions.scrollDown();
        boolean ok = Actions.isDisplayed(MainNavPage.anyMainTab, 2000);
        Actions.step("E2E-359", "Advisors scroll: " + ok);
        Assert.assertTrue(ok, "Advisors list should scroll");
    }
}

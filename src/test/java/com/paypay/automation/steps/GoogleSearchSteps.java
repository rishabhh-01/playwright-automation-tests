package com.paypay.automation.steps;

import com.paypay.automation.core.PlaywrightManager;
import com.paypay.automation.core.TestContext;
import com.paypay.automation.pages.GoogleHomePage;
import com.paypay.automation.pages.GoogleSearchResultsPage;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Step definitions for Google Search feature (example).
 */
public class GoogleSearchSteps {
    private static final Logger logger = LoggerFactory.getLogger(GoogleSearchSteps.class);

    private final TestContext context;
    private GoogleHomePage homePage;
    private GoogleSearchResultsPage resultsPage;

    public GoogleSearchSteps(TestContext context) {
        this.context = context;
    }

    @Given("I am on Google home page")
    public void i_am_on_google_home_page() {
        logger.info("Navigating to Google home page");
        homePage = new GoogleHomePage(PlaywrightManager.getPage());
        homePage.navigate();
        assertTrue(homePage.isSearchBoxVisible(), "Search box should be visible");
    }

    @When("I search for {string}")
    public void i_search_for(String query) {
        logger.info("Searching for: {}", query);
        context.set("searchQuery", query);
        resultsPage = homePage.search(query);
    }

    @Then("I should see search results")
    public void i_should_see_search_results() {
        logger.info("Verifying search results are displayed");
        assertTrue(resultsPage.areResultsDisplayed(), "Search results should be displayed");
    }

    @Then("the search query should be {string}")
    public void the_search_query_should_be(String expectedQuery) {
        logger.info("Verifying search query: {}", expectedQuery);
        String actualQuery = resultsPage.getSearchQuery();
        assertEquals(expectedQuery, actualQuery, "Search query should match");
    }

    @Then("result stats should be shown")
    public void result_stats_should_be_shown() {
        logger.info("Verifying result stats are shown");
        assertTrue(resultsPage.isResultStatsShown(), "Result stats should be displayed");
        String stats = resultsPage.getResultStats();
        assertFalse(stats.isEmpty(), "Result stats should not be empty");
        logger.info("Result stats: {}", stats);
    }
}

package com.paypay.automation.pages;

import com.microsoft.playwright.Page;

/**
 * Page Object for Google Search Results Page (example).
 */
public class GoogleSearchResultsPage extends BasePage {

    // Locators
    private static final String SEARCH_RESULTS = "#search";
    private static final String RESULT_STATS = "#result-stats";
    private static final String SEARCH_INPUT = "textarea[name='q']";

    public GoogleSearchResultsPage(Page page) {
        super(page);
        waitForElement(SEARCH_RESULTS, 10000);
    }

    /**
     * Check if results are displayed
     */
    public boolean areResultsDisplayed() {
        return isVisible(SEARCH_RESULTS);
    }

    /**
     * Get the search query from the search box
     */
    public String getSearchQuery() {
        return page.inputValue(SEARCH_INPUT);
    }

    /**
     * Check if result stats are shown
     */
    public boolean isResultStatsShown() {
        return isVisible(RESULT_STATS);
    }

    /**
     * Get result stats text
     */
    public String getResultStats() {
        if (isResultStatsShown()) {
            return getText(RESULT_STATS);
        }
        return "";
    }
}

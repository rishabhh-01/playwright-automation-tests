package com.paypay.automation.pages;

import com.microsoft.playwright.Page;

/**
 * Page Object for Google Home Page (example).
 */
public class GoogleHomePage extends BasePage {

    // Locators
    private static final String SEARCH_INPUT = "textarea[name='q']";
    private static final String SEARCH_BUTTON = "input[name='btnK']";
    private static final String LUCKY_BUTTON = "input[name='btnI']";

    public GoogleHomePage(Page page) {
        super(page);
    }

    /**
     * Navigate to Google home page
     */
    public void navigate() {
        navigateTo("https://www.google.com");
    }

    /**
     * Search for a query
     */
    public GoogleSearchResultsPage search(String query) {
        logger.info("Searching for: {}", query);
        fill(SEARCH_INPUT, query);
        pressKey("Enter");
        return new GoogleSearchResultsPage(page);
    }

    /**
     * Check if search box is visible
     */
    public boolean isSearchBoxVisible() {
        return isVisible(SEARCH_INPUT);
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return getTitle();
    }
}

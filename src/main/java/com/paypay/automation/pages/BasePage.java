package com.paypay.automation.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base page class with common methods for all page objects.
 */
public class BasePage {
    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    /**
     * Navigate to a URL
     */
    public void navigateTo(String url) {
        logger.info("Navigating to: {}", url);
        page.navigate(url);
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    /**
     * Click an element
     */
    public void click(String selector) {
        logger.info("Clicking element: {}", selector);
        page.click(selector);
    }

    /**
     * Fill text in an input field
     */
    public void fill(String selector, String text) {
        logger.info("Filling '{}' in element: {}", text, selector);
        page.fill(selector, text);
    }

    /**
     * Get text content of an element
     */
    public String getText(String selector) {
        logger.info("Getting text from element: {}", selector);
        return page.textContent(selector);
    }

    /**
     * Check if element is visible
     */
    public boolean isVisible(String selector) {
        logger.info("Checking visibility of element: {}", selector);
        return page.isVisible(selector);
    }

    /**
     * Wait for element to be visible
     */
    public void waitForElement(String selector) {
        waitForElement(selector, 30000);
    }

    /**
     * Wait for element with custom timeout
     */
    public void waitForElement(String selector, double timeout) {
        logger.info("Waiting for element: {} (timeout: {}ms)", selector, timeout);
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(timeout)
        );
    }

    /**
     * Wait for URL to match pattern
     */
    public void waitForUrl(String urlPattern) {
        logger.info("Waiting for URL to match: {}", urlPattern);
        page.waitForURL(urlPattern);
    }

    /**
     * Get current page title
     */
    public String getTitle() {
        return page.title();
    }

    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        return page.url();
    }

    /**
     * Select option from dropdown
     */
    public void selectOption(String selector, String value) {
        logger.info("Selecting option '{}' from: {}", value, selector);
        page.selectOption(selector, value);
    }

    /**
     * Check a checkbox
     */
    public void check(String selector) {
        logger.info("Checking checkbox: {}", selector);
        page.check(selector);
    }

    /**
     * Uncheck a checkbox
     */
    public void uncheck(String selector) {
        logger.info("Unchecking checkbox: {}", selector);
        page.uncheck(selector);
    }

    /**
     * Press a key
     */
    public void pressKey(String key) {
        logger.info("Pressing key: {}", key);
        page.keyboard().press(key);
    }

    /**
     * Take a screenshot
     */
    public void takeScreenshot(String name) {
        String path = "screenshots/" + name + ".png";
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(java.nio.file.Paths.get(path))
                .setFullPage(true)
        );
        logger.info("Screenshot saved: {}", path);
    }
}

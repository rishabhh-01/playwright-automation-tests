package com.paypay.automation.steps;

import com.paypay.automation.core.PlaywrightManager;
import com.paypay.automation.core.TestContext;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Simple step definitions for testing Playwright setup.
 */
public class ExampleSteps {
    private static final Logger logger = LoggerFactory.getLogger(ExampleSteps.class);
    private final TestContext context;
    private Page page;

    public ExampleSteps(TestContext context) {
        this.context = context;
    }

    @Given("I navigate to {string}")
    public void i_navigate_to(String url) {
        logger.info("Navigating to: {}", url);
        page = PlaywrightManager.getPage();
        page.navigate(url);
    }

    @Then("the page title should be {string}")
    public void the_page_title_should_be(String expectedTitle) {
        logger.info("Verifying page title: {}", expectedTitle);
        String actualTitle = page.title();
        assertEquals(expectedTitle, actualTitle, "Page title should match");
    }

    @Then("I should see heading {string}")
    public void i_should_see_heading(String expectedHeading) {
        logger.info("Verifying heading: {}", expectedHeading);
        String actualHeading = page.textContent("h1");
        assertEquals(expectedHeading, actualHeading, "Heading should match");
    }
}

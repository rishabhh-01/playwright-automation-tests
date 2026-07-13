package com.paypay.automation.steps;

import com.paypay.automation.core.PlaywrightManager;
import com.paypay.automation.core.TestContext;
import io.cucumber.java.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Cucumber hooks for test lifecycle management.
 */
public class Hooks {
    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);
    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @BeforeAll
    public static void beforeAll() {
        logger.info("========== Test Suite Started ==========");
        PlaywrightManager.initializeBrowser();
    }

    @Before
    public void before(Scenario scenario) {
        logger.info("========== Scenario: {} ==========", scenario.getName());
        logger.info("Tags: {}", scenario.getSourceTagNames());
        PlaywrightManager.createPage();
    }

    @After
    public void after(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.error("Scenario FAILED: {}", scenario.getName());

            // Take screenshot on failure
            try {
                String screenshotName = scenario.getName().replaceAll(" ", "_") + "_" + System.currentTimeMillis();
                PlaywrightManager.takeScreenshot(screenshotName);
                logger.info("Screenshot captured for failed scenario");
            } catch (Exception e) {
                logger.error("Failed to capture screenshot", e);
            }
        } else {
            logger.info("Scenario PASSED: {}", scenario.getName());
        }

        // Close page and context
        PlaywrightManager.closePage();

        // Clear test context
        context.clear();
    }

    @AfterAll
    public static void afterAll() {
        logger.info("========== Test Suite Completed ==========");
        PlaywrightManager.quitBrowser();
    }
}

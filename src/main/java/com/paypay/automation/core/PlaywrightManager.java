package com.paypay.automation.core;

import com.microsoft.playwright.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Manages Playwright browser instances and pages.
 * Singleton pattern to ensure one browser instance per test run.
 */
public class PlaywrightManager {
    private static final Logger logger = LoggerFactory.getLogger(PlaywrightManager.class);

    private static Playwright playwright;
    private static Browser browser;
    private static ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    private static ThreadLocal<Page> page = new ThreadLocal<>();

    private static boolean headless = true;
    private static String browserType = "chromium"; // chromium, firefox, webkit

    /**
     * Initialize Playwright and browser
     */
    public static void initializeBrowser() {
        if (playwright == null) {
            logger.info("Initializing Playwright");
            playwright = Playwright.create();
        }

        if (browser == null) {
            headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
            browserType = System.getProperty("browser", "chromium").toLowerCase();

            logger.info("Launching browser: {} (headless: {})", browserType, headless);

            BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                    .setHeadless(headless)
                    .setSlowMo(headless ? 0 : 50); // Slow down for debugging in headed mode

            browser = switch (browserType) {
                case "firefox" -> playwright.firefox().launch(options);
                case "webkit" -> playwright.webkit().launch(options);
                default -> playwright.chromium().launch(options);
            };
        }
    }

    /**
     * Create a new browser context and page for the current thread
     */
    public static Page createPage() {
        if (browser == null) {
            initializeBrowser();
        }

        logger.info("Creating new browser context and page");

        BrowserContext browserContext = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1920, 1080)
                .setRecordVideoDir(headless ? null : java.nio.file.Paths.get("videos/"))
        );

        Page newPage = browserContext.newPage();

        context.set(browserContext);
        page.set(newPage);

        return newPage;
    }

    /**
     * Get the current page for this thread
     */
    public static Page getPage() {
        Page currentPage = page.get();
        if (currentPage == null) {
            currentPage = createPage();
        }
        return currentPage;
    }

    /**
     * Get the current browser context for this thread
     */
    public static BrowserContext getContext() {
        return context.get();
    }

    /**
     * Close the current page and context
     */
    public static void closePage() {
        Page currentPage = page.get();
        if (currentPage != null) {
            logger.info("Closing page");
            currentPage.close();
            page.remove();
        }

        BrowserContext currentContext = context.get();
        if (currentContext != null) {
            logger.info("Closing browser context");
            currentContext.close();
            context.remove();
        }
    }

    /**
     * Close browser and playwright
     */
    public static void quitBrowser() {
        if (browser != null) {
            logger.info("Closing browser");
            browser.close();
            browser = null;
        }

        if (playwright != null) {
            logger.info("Closing Playwright");
            playwright.close();
            playwright = null;
        }
    }

    /**
     * Take a screenshot
     */
    public static void takeScreenshot(String screenshotName) {
        Page currentPage = getPage();
        if (currentPage != null) {
            String path = "screenshots/" + screenshotName + ".png";
            currentPage.screenshot(new Page.ScreenshotOptions()
                    .setPath(java.nio.file.Paths.get(path))
                    .setFullPage(true)
            );
            logger.info("Screenshot saved: {}", path);
        }
    }
}

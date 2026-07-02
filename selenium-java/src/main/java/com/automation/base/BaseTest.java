package com.automation.base;

import com.automation.core.ConfigurationManager;
import com.automation.core.WebDriverFactory;
import com.automation.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

/**
 * Base Test Class - contains setup and teardown for all tests
 */
public class BaseTest {
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected WebDriver driver;
    protected String baseURL;

    /**
     * Setup method - runs before each test class
     */
    @BeforeClass
    public void setUp() {
        try {
            logger.info("="*60);
            logger.info("Starting test setup");

            // Initialize WebDriver
            String browserName = ConfigurationManager.getBrowserName();
            Boolean headless = ConfigurationManager.getHeadless();
            driver = WebDriverFactory.createDriver(browserName, headless);

            // Set implicit timeout
            final int implicitTimeout = ConfigurationManager.getImplicitTimeout();

            // Get base URL
            baseURL = ConfigurationManager.getBaseUrl();
            driver.get(baseURL);

            logger.info("Browser launched successfully: " + browserName);
            logger.info("Navigation to: " + baseURL);
            logger.info("Test setup completed");
            logger.info("="*60);
        } catch (Exception e) {
            logger.error("Error during test setup", e);
            throw new RuntimeException("Failed to setup test", e);
        }
    }

    /**
     * Teardown method - runs after each test
     */
    @AfterClass
    public void tearDown(ITestResult result) {
        try {
            logger.info("="*60);
            logger.info("Starting test teardown");

            // Take screenshot on failure
            if (ITestResult.FAILURE == result.getStatus()) {
                logger.warn("Test failed: " + result.getName());
                ScreenshotUtil.takeScreenshot(driver, result.getName());
            } else if (ITestResult.SUCCESS == result.getStatus()) {
                logger.info("Test passed: " + result.getName());
            }

            // Close browser
            if (driver != null) {
                WebDriverFactory.quitDriver(driver);
                logger.info("Browser closed successfully");
            }

            logger.info("Test teardown completed");
            logger.info("="*60);
        } catch (Exception e) {
            logger.error("Error during test teardown", e);
        }
    }
}


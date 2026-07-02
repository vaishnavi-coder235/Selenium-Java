package com.automation.listeners;

import com.automation.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Custom TestNG Listener - listens to test execution events
 */
public class TestListener implements ITestListener {
    private static final Logger logger = LogManager.getLogger(TestListener.class);

    /**
     * Invoked before running all tests in this suite.
     */
    @Override
    public void onStart(ITestContext context) {
        logger.info("="*80);
        logger.info("Test Suite Started: " + context.getName());
        logger.info("Total Tests: " + context.getAllTestMethods().length);
        logger.info("="*80);
    }

    /**
     * Invoked after all tests have run in this suite.
     */
    @Override
    public void onFinish(ITestContext context) {
        logger.info("="*80);
        logger.info("Test Suite Finished: " + context.getName());
        logger.info("Total Tests Passed: " + context.getPassedTests().size());
        logger.info("Total Tests Failed: " + context.getFailedTests().size());
        logger.info("Total Tests Skipped: " + context.getSkippedTests().size());
        logger.info("="*80);
    }

    /**
     * Invoked each time before a test will be run.
     */
    @Override
    public void onTestStart(ITestResult result) {
        logger.info("─"*80);
        logger.info("Test Started: " + result.getName());
        logger.info("Test Description: " + result.getMethod().getDescription());
        logger.info("─"*80);
    }

    /**
     * Invoked each time a test succeeds.
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("✓ TEST PASSED: " + result.getName());
        long duration = result.getEndMillis() - result.getStartMillis();
        logger.info("Execution Time: " + duration + "ms");
        logger.info("─"*80);
    }

    /**
     * Invoked each time a test fails.
     */
    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("✗ TEST FAILED: " + result.getName());

        // Get exception
        Throwable throwable = result.getThrowable();
        if (throwable != null) {
            logger.error("Exception: " + throwable.getMessage());
            throwable.printStackTrace();
        }

        // Take screenshot
        try {
            Object testObject = result.getInstance();
            if (testObject != null) {
                Class<?> testClass = testObject.getClass();
                try {
                    java.lang.reflect.Field driverField = testClass.getDeclaredField("driver");
                    driverField.setAccessible(true);
                    WebDriver driver = (WebDriver) driverField.get(testObject);

                    if (driver != null) {
                        String screenshotPath = ScreenshotUtil.takeScreenshot(driver, result.getName() + "_FAILED");
                        logger.error("Screenshot saved: " + screenshotPath);
                    }
                } catch (NoSuchFieldException e) {
                    logger.warn("Driver field not found in test class");
                }
            }
        } catch (Exception e) {
            logger.warn("Error taking screenshot: " + e.getMessage());
        }

        long duration = result.getEndMillis() - result.getStartMillis();
        logger.error("Execution Time: " + duration + "ms");
        logger.info("─"*80);
    }

    /**
     * Invoked each time a test is skipped.
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("⊝ TEST SKIPPED: " + result.getName());
        logger.warn("Skip Reason: " + result.getSkipCausesMessage());
        logger.info("─"*80);
    }

    /**
     * Invoked whenever a test fails but within a success percentage margin.
     */
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        logger.warn("⚠ TEST FAILED BUT WITHIN SUCCESS PERCENTAGE: " + result.getName());
        logger.info("─"*80);
    }

    /**
     * Invoked when a test fails due to a failure within the code.
     */
    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        logger.error("✗ TEST FAILED - TIMEOUT: " + result.getName());
        logger.info("─"*80);
    }
}


package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import java.time.Duration;

/**
 * Wait Utility - custom waits with logging
 */
public class WaitUtil {
    private static final Logger logger = LogManager.getLogger(WaitUtil.class);

    /**
     * Wait for element to be visible
     */
    public static WebElement waitForElementVisible(WebDriver driver, By locator, int timeoutSeconds) {
        logger.info("Waiting for element to be visible: " + locator + " with timeout: " + timeoutSeconds + "s");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            logger.info("Element is visible: " + locator);
            return element;
        } catch (Exception e) {
            logger.error("Element not visible within timeout: " + locator, e);
            throw new RuntimeException("Element not visible: " + locator);
        }
    }

    /**
     * Wait for element to be clickable
     */
    public static WebElement waitForElementClickable(WebDriver driver, By locator, int timeoutSeconds) {
        logger.info("Waiting for element to be clickable: " + locator + " with timeout: " + timeoutSeconds + "s");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            logger.info("Element is clickable: " + locator);
            return element;
        } catch (Exception e) {
            logger.error("Element not clickable within timeout: " + locator, e);
            throw new RuntimeException("Element not clickable: " + locator);
        }
    }

    /**
     * Wait for element to be present in DOM
     */
    public static WebElement waitForElementPresence(WebDriver driver, By locator, int timeoutSeconds) {
        logger.info("Waiting for element presence: " + locator + " with timeout: " + timeoutSeconds + "s");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            logger.info("Element is present: " + locator);
            return element;
        } catch (Exception e) {
            logger.error("Element not present within timeout: " + locator, e);
            throw new RuntimeException("Element not present: " + locator);
        }
    }

    /**
     * Wait for element to disappear
     */
    public static void waitForElementInvisibility(WebDriver driver, By locator, int timeoutSeconds) {
        logger.info("Waiting for element to become invisible: " + locator + " with timeout: " + timeoutSeconds + "s");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            logger.info("Element is now invisible: " + locator);
        } catch (Exception e) {
            logger.error("Element still visible after timeout: " + locator, e);
            throw new RuntimeException("Element still visible: " + locator);
        }
    }

    /**
     * Wait for page title
     */
    public static boolean waitForPageTitle(WebDriver driver, String title, int timeoutSeconds) {
        logger.info("Waiting for page title: " + title + " with timeout: " + timeoutSeconds + "s");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            boolean titleMatched = wait.until(ExpectedConditions.titleIs(title));
            logger.info("Page title matched: " + title);
            return titleMatched;
        } catch (Exception e) {
            logger.error("Page title not matched within timeout: " + title, e);
            return false;
        }
    }

    /**
     * Wait for URL to contain string
     */
    public static boolean waitForURLContains(WebDriver driver, String urlPortion, int timeoutSeconds) {
        logger.info("Waiting for URL to contain: " + urlPortion + " with timeout: " + timeoutSeconds + "s");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            boolean urlContains = wait.until(ExpectedConditions.urlContains(urlPortion));
            logger.info("URL contains: " + urlPortion);
            return urlContains;
        } catch (Exception e) {
            logger.error("URL does not contain: " + urlPortion, e);
            return false;
        }
    }

    /**
     * Static explicit wait
     */
    public static void staticWait(long milliseconds) {
        logger.info("Waiting for: " + milliseconds + "ms");
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            logger.error("Error during static wait", e);
            Thread.currentThread().interrupt();
        }
    }
}


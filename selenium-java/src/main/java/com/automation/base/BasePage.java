package com.automation.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Base Page Object - contains common methods for page object models
 */
public class BasePage {
    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final int TIMEOUT = 20;

    /**
     * Constructor
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        PageFactory.initElements(driver, this);
    }

    /**
     * Wait for element to be visible
     */
    protected WebElement waitForElementToBeVisible(By locator) {
        try {
            logger.info("Waiting for element to be visible: " + locator);
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            logger.error("Element not visible: " + locator, e);
            throw new RuntimeException("Element not visible: " + locator);
        }
    }

    /**
     * Wait for element to be clickable
     */
    protected WebElement waitForElementToBeClickable(By locator) {
        try {
            logger.info("Waiting for element to be clickable: " + locator);
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            logger.error("Element not clickable: " + locator, e);
            throw new RuntimeException("Element not clickable: " + locator);
        }
    }

    /**
     * Click on element
     */
    protected void click(By locator) {
        try {
            logger.info("Clicking on element: " + locator);
            waitForElementToBeClickable(locator).click();
        } catch (StaleElementReferenceException e) {
            logger.warn("Stale element reference, retrying click: " + locator);
            waitForElementToBeClickable(locator).click();
        }
    }

    /**
     * Click on WebElement
     */
    protected void click(WebElement element) {
        try {
            logger.info("Clicking on element");
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (StaleElementReferenceException e) {
            logger.warn("Stale element reference, retrying click");
            driver.navigate().refresh();
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        }
    }

    /**
     * Send keys to element
     */
    protected void type(By locator, String text) {
        try {
            logger.info("Typing text: " + text + " in element: " + locator);
            WebElement element = waitForElementToBeVisible(locator);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            logger.error("Error typing in element: " + locator, e);
            throw new RuntimeException("Error typing in element: " + locator);
        }
    }

    /**
     * Get text from element
     */
    protected String getText(By locator) {
        try {
            logger.info("Getting text from element: " + locator);
            return waitForElementToBeVisible(locator).getText();
        } catch (Exception e) {
            logger.error("Error getting text from element: " + locator, e);
            throw new RuntimeException("Error getting text from element: " + locator);
        }
    }

    /**
     * Check if element is displayed
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            logger.info("Checking if element is displayed: " + locator);
            return waitForElementToBeVisible(locator).isDisplayed();
        } catch (Exception e) {
            logger.info("Element not displayed: " + locator);
            return false;
        }
    }

    /**
     * Select dropdown value by visible text
     */
    protected void selectDropdownByVisibleText(By locator, String text) {
        try {
            logger.info("Selecting dropdown value: " + text + " from: " + locator);
            WebElement dropdown = waitForElementToBeVisible(locator);
            Select select = new Select(dropdown);
            select.selectByVisibleText(text);
        } catch (Exception e) {
            logger.error("Error selecting dropdown: " + locator, e);
            throw new RuntimeException("Error selecting dropdown: " + locator);
        }
    }

    /**
     * Select dropdown value by value
     */
    protected void selectDropdownByValue(By locator, String value) {
        try {
            logger.info("Selecting dropdown value by attribute: " + value + " from: " + locator);
            WebElement dropdown = waitForElementToBeVisible(locator);
            Select select = new Select(dropdown);
            select.selectByValue(value);
        } catch (Exception e) {
            logger.error("Error selecting dropdown: " + locator, e);
            throw new RuntimeException("Error selecting dropdown: " + locator);
        }
    }

    /**
     * Get current page title
     */
    protected String getPageTitle() {
        String title = driver.getTitle();
        logger.info("Current page title: " + title);
        return title;
    }

    /**
     * Get current page URL
     */
    protected String getCurrentURL() {
        String url = driver.getCurrentUrl();
        logger.info("Current page URL: " + url);
        return url;
    }

    /**
     * Navigate to URL
     */
    protected void navigateToURL(String url) {
        try {
            logger.info("Navigating to URL: " + url);
            driver.navigate().to(url);
        } catch (Exception e) {
            logger.error("Error navigating to URL: " + url, e);
            throw new RuntimeException("Error navigating to URL: " + url);
        }
    }

    /**
     * Wait for page to load
     */
    protected void waitForPageToLoad() {
        logger.info("Waiting for page to load");
        wait.until(driver -> ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
    }
}


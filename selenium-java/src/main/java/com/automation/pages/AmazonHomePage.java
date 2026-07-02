package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Amazon Home Page - POM for home page elements
 */
public class AmazonHomePage extends BasePage {

    // Locators
    private By searchBox = By.id("twotabsearchtextbox");
    private By searchButton = By.id("nav-search-submit-button");
    private By signInLink = By.id("nav-link-accountList");
    private By cartIcon = By.id("nav-cart-count-container");
    private By accountLink = By.xpath("//a[@data-feature-id='nav-your-account']");
    private By ordersLink = By.xpath("//a[@data-feature-id='nav-orders']");

    /**
     * Constructor
     */
    public AmazonHomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Search for product
     */
    public void searchProduct(String productName) {
        logger.info("Searching for product: " + productName);
        type(searchBox, productName);
        click(searchButton);
    }

    /**
     * Click on Sign In link
     */
    public void clickSignIn() {
        logger.info("Clicking on Sign In link");
        click(signInLink);
    }

    /**
     * Click on Cart
     */
    public void clickCart() {
        logger.info("Clicking on Cart");
        click(cartIcon);
    }

    /**
     * Check if search box is displayed
     */
    public boolean isSearchBoxDisplayed() {
        logger.info("Checking if search box is displayed");
        return isElementDisplayed(searchBox);
    }

    /**
     * Get search box value
     */
    public String getSearchBoxValue() {
        logger.info("Getting search box value");
        return driver.findElement(searchBox).getAttribute("value");
    }

    /**
     * Click on Recommendations or specific product category
     */
    public void clickAccountMenu() {
        logger.info("Clicking on Account menu");
        click(accountLink);
    }

    /**
     * Navigate to Orders page
     */
    public void navigateToOrders() {
        logger.info("Navigating to Orders page");
        click(ordersLink);
    }
}


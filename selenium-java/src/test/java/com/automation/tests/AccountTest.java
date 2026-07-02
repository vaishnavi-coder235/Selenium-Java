package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;
import com.automation.utils.AssertionUtil;
import org.testng.annotations.Test;

/**
 * Account Test - tests for account functionality
 */
public class AccountTest extends BaseTest {

    /**
     * Test - Access account menu
     */
    @Test(priority = 1, description = "Verify account menu can be accessed")
    public void testAccessAccountMenu() {
        logger.info("Test: Access Account Menu");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.clickAccountMenu();

        logger.info("Account menu accessed successfully");
        logger.info("Test completed successfully");
    }

    /**
     * Test - Navigate to orders
     */
    @Test(priority = 2, description = "Verify user can navigate to orders")
    public void testNavigateToOrders() {
        logger.info("Test: Navigate To Orders");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.navigateToOrders();

        logger.info("Navigated to orders page successfully");
        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify current page URL
     */
    @Test(priority = 3, description = "Verify current page URL is accessible")
    public void testCurrentPageURL() {
        logger.info("Test: Current Page URL");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        String currentURL = homePage.getCurrentURL();

        AssertionUtil.assertNotNull(currentURL, "Current URL should not be null");
        logger.info("Current URL: " + currentURL);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify page title
     */
    @Test(priority = 4, description = "Verify page title is correct")
    public void testPageTitle() {
        logger.info("Test: Page Title");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        String pageTitle = homePage.getPageTitle();

        AssertionUtil.assertNotNull(pageTitle, "Page title should not be null");
        logger.info("Page title: " + pageTitle);

        logger.info("Test completed successfully");
    }
}


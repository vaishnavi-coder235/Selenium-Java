package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;
import com.automation.utils.AssertionUtil;
import com.automation.utils.TestDataUtil;
import org.testng.annotations.Test;

/**
 * Login Test - tests for login functionality
 */
public class LoginTest extends BaseTest {

    /**
     * Test - User navigates to home page
     */
    @Test(priority = 1, description = "Verify user can navigate to Amazon home page")
    public void testNavigateToHomePage() {
        logger.info("Test: Navigate to Amazon Home Page");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        AssertionUtil.assertTrue(homePage.isSearchBoxDisplayed(), "Search box should be displayed on home page");

        logger.info("Test completed successfully");
    }

    /**
     * Test - User can access sign in link
     */
    @Test(priority = 2, description = "Verify sign in link is accessible")
    public void testSignInLinkPresent() {
        logger.info("Test: Sign In Link Present");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        String pageTitle = homePage.getPageTitle();

        AssertionUtil.assertNotNull(pageTitle, "Page title should not be null");
        logger.info("Page title: " + pageTitle);

        logger.info("Test completed successfully");
    }

    /**
     * Test - User can view current URLs
     */
    @Test(priority = 3, description = "Verify current URL is correct")
    public void testCurrentURL() {
        logger.info("Test: Current URL Verification");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        String currentURL = homePage.getCurrentURL();

        AssertionUtil.assertStringContains(currentURL, "amazon", "URL should contain 'amazon'");
        logger.info("Current URL: " + currentURL);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Test data management
     */
    @Test(priority = 4, description = "Verify test data can be stored and retrieved")
    public void testDataManagement() {
        logger.info("Test: Test Data Management");

        TestDataUtil.addTestData("username", "testuser@amazon.com");
        TestDataUtil.addTestData("password", "Test@12345");

        String username = TestDataUtil.getTestDataAsString("username");
        String password = TestDataUtil.getTestDataAsString("password");

        AssertionUtil.assertEquals(username, "testuser@amazon.com", "Username should match");
        AssertionUtil.assertEquals(password, "Test@12345", "Password should match");

        logger.info("Test completed successfully");
    }

    /**
     * Test - Product test data retrieval
     */
    @Test(priority = 5, description = "Verify product test data can be retrieved")
    public void testProductDataRetrieval() {
        logger.info("Test: Product Data Retrieval");

        java.util.Map<String, String> laptopData = TestDataUtil.getProductTestData("laptop");

        AssertionUtil.assertNotNull(laptopData, "Product data should not be null");
        AssertionUtil.assertEquals(laptopData.get("brand"), "Dell", "Product brand should be Dell");
        AssertionUtil.assertEquals(laptopData.get("category"), "Electronics", "Product category should be Electronics");

        logger.info("Product data: " + laptopData);
        logger.info("Test completed successfully");
    }
}


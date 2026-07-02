package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;
import com.automation.pages.AmazonSearchResultsPage;
import com.automation.utils.AssertionUtil;
import com.automation.utils.TestDataUtil;
import org.testng.annotations.Test;

/**
 * Search Test - tests for search functionality
 */
public class SearchTest extends BaseTest {

    /**
     * Test - User can search for a product
     */
    @Test(priority = 1, description = "Verify user can search for a product")
    public void testSearchProduct() {
        logger.info("Test: Search for Product");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("laptop");

        logger.info("Product searched: laptop");
        logger.info("Test completed successfully");
    }

    /**
     * Test - Search results are displayed
     */
    @Test(priority = 2, description = "Verify search results are displayed")
    public void testSearchResultsDisplayed() {
        logger.info("Test: Search Results Displayed");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("headphones");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        boolean resultsDisplayed = searchResultsPage.areSearchResultsDisplayed();

        AssertionUtil.assertTrue(resultsDisplayed, "Search results should be displayed");
        logger.info("Search results are displayed");

        logger.info("Test completed successfully");
    }

    /**
     * Test - Get product count
     */
    @Test(priority = 3, description = "Verify product count can be retrieved")
    public void testGetProductCount() {
        logger.info("Test: Get Product Count");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("smartphone");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        int productCount = searchResultsPage.getProductCount();

        AssertionUtil.assertTrue(productCount > 0, "Product count should be greater than 0");
        logger.info("Number of products found: " + productCount);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Get product titles
     */
    @Test(priority = 4, description = "Verify product titles can be retrieved")
    public void testGetProductTitles() {
        logger.info("Test: Get Product Titles");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("keyboard");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        java.util.List<String> titles = searchResultsPage.getAllProductTitles();

        AssertionUtil.assertNotNull(titles, "Product titles should not be null");
        AssertionUtil.assertTrue(titles.size() > 0, "At least one product title should exist");

        logger.info("Number of product titles retrieved: " + titles.size());
        logger.info("First product title: " + titles.get(0));

        logger.info("Test completed successfully");
    }

    /**
     * Test - Click on first product
     */
    @Test(priority = 5, description = "Verify user can click on first product")
    public void testClickFirstProduct() {
        logger.info("Test: Click First Product");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("tablet");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        logger.info("First product clicked successfully");
        logger.info("Test completed successfully");
    }

    /**
     * Test - Click product by index
     */
    @Test(priority = 6, description = "Verify user can click on product by index")
    public void testClickProductByIndex() {
        logger.info("Test: Click Product By Index");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("monitor");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        int productCount = searchResultsPage.getProductCount();

        if (productCount > 2) {
            searchResultsPage.clickProductByIndex(2);
            logger.info("Product at index 2 clicked successfully");
        }

        logger.info("Test completed successfully");
    }
}


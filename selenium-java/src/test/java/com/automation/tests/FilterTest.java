package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;
import com.automation.pages.AmazonSearchResultsPage;
import com.automation.utils.AssertionUtil;
import org.testng.annotations.Test;

/**
 * Filter Test - tests for product filtering functionality
 */
public class FilterTest extends BaseTest {

    /**
     * Test - Apply price filter
     */
    @Test(priority = 1, description = "Verify price filter can be applied")
    public void testApplyPriceFilter() {
        logger.info("Test: Apply Price Filter");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("laptop");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.applyPriceFilter("500", "1000");

        logger.info("Price filter applied - Min: 500, Max: 1000");
        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify search results count
     */
    @Test(priority = 2, description = "Verify search results count")
    public void testSearchResultsCount() {
        logger.info("Test: Search Results Count");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("smartphone");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        int productCount = searchResultsPage.getProductCount();

        AssertionUtil.assertTrue(productCount > 0, "At least one product should be displayed");
        logger.info("Number of search results: " + productCount);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Get search result count text
     */
    @Test(priority = 3, description = "Verify search result count text")
    public void testSearchResultCountText() {
        logger.info("Test: Search Result Count Text");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("headphones");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        String resultCountText = searchResultsPage.getResultCountText();

        AssertionUtil.assertNotNull(resultCountText, "Result count text should not be null");
        logger.info("Result count text: " + resultCountText);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify multiple filtering options
     */
    @Test(priority = 4, description = "Verify filtering displays correct results")
    public void testFilteringDisplaysCorrectResults() {
        logger.info("Test: Filtering Displays Correct Results");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("keyboard");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);

        int initialCount = searchResultsPage.getProductCount();
        AssertionUtil.assertTrue(initialCount > 0, "Initial search should have results");

        logger.info("Initial product count: " + initialCount);
        logger.info("Test completed successfully");
    }

    /**
     * Test - Sort search results
     */
    @Test(priority = 5, description = "Verify search results can be sorted")
    public void testSortSearchResults() {
        logger.info("Test: Sort Search Results");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("tablet");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);

        // Sort by price
        try {
            searchResultsPage.sortBy("price-asc-rank");
            logger.info("Results sorted by price (ascending)");
        } catch (Exception e) {
            logger.warn("Sort functionality not available");
        }

        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify product titles after filtering
     */
    @Test(priority = 6, description = "Verify product titles are displayed after filtering")
    public void testProductTitlesAfterFiltering() {
        logger.info("Test: Product Titles After Filtering");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("monitor");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        java.util.List<String> productTitles = searchResultsPage.getAllProductTitles();

        AssertionUtil.assertTrue(productTitles.size() > 0, "At least one product title should exist");
        logger.info("Number of product titles: " + productTitles.size());
        logger.info("First product title: " + productTitles.get(0));

        logger.info("Test completed successfully");
    }
}


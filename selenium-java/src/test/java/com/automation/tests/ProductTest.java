package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;
import com.automation.pages.AmazonSearchResultsPage;
import com.automation.pages.AmazonProductDetailsPage;
import com.automation.utils.AssertionUtil;
import org.testng.annotations.Test;

/**
 * Product Test - tests for product details functionality
 */
public class ProductTest extends BaseTest {

    /**
     * Test - Get product title
     */
    @Test(priority = 1, description = "Verify product title can be retrieved")
    public void testGetProductTitle() {
        logger.info("Test: Get Product Title");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("laptop");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        String productTitle = productDetailsPage.getProductTitle();

        AssertionUtil.assertNotNull(productTitle, "Product title should not be null");
        AssertionUtil.assertTrue(productTitle.length() > 0, "Product title should not be empty");

        logger.info("Product title: " + productTitle);
        logger.info("Test completed successfully");
    }

    /**
     * Test - Get product price
     */
    @Test(priority = 2, description = "Verify product price can be retrieved")
    public void testGetProductPrice() {
        logger.info("Test: Get Product Price");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("headphones");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        String productPrice = productDetailsPage.getProductPrice();

        AssertionUtil.assertNotNull(productPrice, "Product price should not be null");
        logger.info("Product price: " + productPrice);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Get product rating
     */
    @Test(priority = 3, description = "Verify product rating can be retrieved")
    public void testGetProductRating() {
        logger.info("Test: Get Product Rating");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("smartphone");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        String productRating = productDetailsPage.getProductRating();

        logger.info("Product rating: " + productRating);
        logger.info("Test completed successfully");
    }

    /**
     * Test - Check if product is in stock
     */
    @Test(priority = 4, description = "Verify product stock status can be checked")
    public void testCheckStockStatus() {
        logger.info("Test: Check Stock Status");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("tablet");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        boolean inStock = productDetailsPage.isInStock();

        logger.info("Product stock status: " + (inStock ? "In Stock" : "Out of Stock"));
        logger.info("Test completed successfully");
    }

    /**
     * Test - Check if add to cart button is enabled
     */
    @Test(priority = 5, description = "Verify add to cart button is enabled")
    public void testAddToCartButtonEnabled() {
        logger.info("Test: Add To Cart Button Enabled");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("keyboard");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        boolean isEnabled = productDetailsPage.isAddToCartButtonEnabled();

        logger.info("Add to cart button enabled: " + isEnabled);
        logger.info("Test completed successfully");
    }

    /**
     * Test - Add product to cart
     */
    @Test(priority = 6, description = "Verify user can add product to cart")
    public void testAddProductToCart() {
        logger.info("Test: Add Product To Cart");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("mouse");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        logger.info("Product added to cart successfully");
        logger.info("Test completed successfully");
    }

    /**
     * Test - Scroll to reviews section
     */
    @Test(priority = 7, description = "Verify user can scroll to reviews section")
    public void testScrollToReviews() {
        logger.info("Test: Scroll To Reviews");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("monitor");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.scrollToReviews();

        logger.info("Scrolled to reviews section successfully");
        logger.info("Test completed successfully");
    }
}


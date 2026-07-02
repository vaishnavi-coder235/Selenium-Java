package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;
import com.automation.pages.AmazonSearchResultsPage;
import com.automation.pages.AmazonProductDetailsPage;
import com.automation.pages.AmazonCartPage;
import com.automation.utils.AssertionUtil;
import org.testng.annotations.Test;

/**
 * Cart Test - tests for shopping cart functionality
 */
public class CartTest extends BaseTest {

    /**
     * Test - Add product to cart and verify count
     */
    @Test(priority = 1, description = "Verify product can be added to cart")
    public void testAddProductAndVerifyCount() {
        logger.info("Test: Add Product And Verify Count");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("laptop");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        // Navigate to cart
        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        int cartItemCount = cartPage.getCartItemCount();

        AssertionUtil.assertTrue(cartItemCount > 0, "Cart should have at least one item");
        logger.info("Items in cart: " + cartItemCount);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Get cart subtotal
     */
    @Test(priority = 2, description = "Verify cart subtotal can be retrieved")
    public void testGetCartSubtotal() {
        logger.info("Test: Get Cart Subtotal");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("headphones");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        String subtotal = cartPage.getSubtotal();

        AssertionUtil.assertNotNull(subtotal, "Subtotal should not be null");
        logger.info("Cart subtotal: " + subtotal);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Get all product prices in cart
     */
    @Test(priority = 3, description = "Verify product prices in cart can be retrieved")
    public void testGetProductPricesInCart() {
        logger.info("Test: Get Product Prices In Cart");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("smartphone");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        java.util.List<String> prices = cartPage.getAllItemPrices();

        AssertionUtil.assertNotNull(prices, "Prices should not be null");
        logger.info("Number of prices found: " + prices.size());

        logger.info("Test completed successfully");
    }

    /**
     * Test - Remove item from cart
     */
    @Test(priority = 4, description = "Verify product can be removed from cart")
    public void testRemoveProductFromCart() {
        logger.info("Test: Remove Product From Cart");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("tablet");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        int initialCount = cartPage.getCartItemCount();

        if (initialCount > 0) {
            cartPage.removeItemByIndex(0);
            logger.info("Item removed from cart");
        }

        logger.info("Test completed successfully");
    }

    /**
     * Test - Update product quantity
     */
    @Test(priority = 5, description = "Verify product quantity can be updated")
    public void testUpdateProductQuantity() {
        logger.info("Test: Update Product Quantity");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("keyboard");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        if (cartPage.getCartItemCount() > 0) {
            cartPage.updateQuantityByIndex(0, "2");
            logger.info("Product quantity updated to 2");
        }

        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify cart total
     */
    @Test(priority = 6, description = "Verify cart total price can be retrieved")
    public void testGetCartTotal() {
        logger.info("Test: Get Cart Total");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("mouse");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        String totalPrice = cartPage.getTotalPrice();

        logger.info("Cart total price: " + totalPrice);
        logger.info("Test completed successfully");
    }
}


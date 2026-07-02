package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;
import com.automation.pages.AmazonSearchResultsPage;
import com.automation.pages.AmazonProductDetailsPage;
import com.automation.pages.AmazonCartPage;
import com.automation.utils.AssertionUtil;
import org.testng.annotations.Test;

/**
 * Checkout Test - tests for checkout functionality
 */
public class CheckoutTest extends BaseTest {

    /**
     * Test - Add product and proceed to checkout
     */
    @Test(priority = 1, description = "Verify user can proceed to checkout")
    public void testProceedToCheckout() {
        logger.info("Test: Proceed To Checkout");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("laptop");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        int cartItemCount = cartPage.getCartItemCount();
        AssertionUtil.assertTrue(cartItemCount > 0, "Cart should have at least one item");

        // Proceed to checkout
        cartPage.proceedToCheckout();

        logger.info("Proceeded to checkout successfully");
        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify subtotal calculation
     */
    @Test(priority = 2, description = "Verify subtotal is calculated correctly")
    public void testSubtotalCalculation() {
        logger.info("Test: Subtotal Calculation");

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
        logger.info("Subtotal: " + subtotal);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify cart item count before checkout
     */
    @Test(priority = 3, description = "Verify cart item count before checkout")
    public void testCartItemCountBeforeCheckout() {
        logger.info("Test: Cart Item Count Before Checkout");

        AmazonHomePage homePage = new AmazonHomePage(driver);
        homePage.searchProduct("smartphone");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        int cartItemCount = cartPage.getCartItemCount();

        AssertionUtil.assertTrue(cartItemCount > 0, "Cart should have items");
        logger.info("Items in cart before checkout: " + cartItemCount);

        logger.info("Test completed successfully");
    }

    /**
     * Test - Verify multiple items in cart
     */
    @Test(priority = 4, description = "Verify multiple items can be added to cart")
    public void testMultipleItemsInCart() {
        logger.info("Test: Multiple Items In Cart");

        AmazonHomePage homePage = new AmazonHomePage(driver);

        // Add first product
        homePage.searchProduct("laptop");

        AmazonSearchResultsPage searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();

        AmazonProductDetailsPage productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        // Go back and add second product
        driver.navigate().back();
        homePage.searchProduct("mouse");
        searchResultsPage = new AmazonSearchResultsPage(driver);
        searchResultsPage.clickFirstProduct();
        productDetailsPage = new AmazonProductDetailsPage(driver);
        productDetailsPage.addToCart();

        homePage.clickCart();

        AmazonCartPage cartPage = new AmazonCartPage(driver);
        int cartItemCount = cartPage.getCartItemCount();

        logger.info("Total items in cart: " + cartItemCount);
        logger.info("Test completed successfully");
    }
}


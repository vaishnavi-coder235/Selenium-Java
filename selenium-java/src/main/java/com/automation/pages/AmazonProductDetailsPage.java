package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Amazon Product Details Page - POM for product details page
 */
public class AmazonProductDetailsPage extends BasePage {

    // Locators
    private By productTitle = By.id("productTitle");
    private By productPrice = By.xpath("//span[@class='a-price-whole']");
    private By productRating = By.xpath("//span[@data-rating[contains(., 'stars')]]");
    private By addToCartButton = By.id("add-to-cart-button");
    private By buyNowButton = By.id("buy-now-button");
    private By quantityDropdown = By.id("quantity");
    private By productImage = By.xpath("//img[@class='a-dynamic-image']");
    private By productDescription = By.xpath("//div[@id='feature-bullets']");
    private By reviewSection = By.xpath("//div[@data-feature-name='dp-reviews-section']");
    private By wishlistButton = By.xpath("//button[contains(@aria-label, 'Add to Wish List')]");

    /**
     * Constructor
     */
    public AmazonProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Get product title
     */
    public String getProductTitle() {
        logger.info("Getting product title");
        return getText(productTitle);
    }

    /**
     * Get product price
     */
    public String getProductPrice() {
        logger.info("Getting product price");
        return getText(productPrice);
    }

    /**
     * Get product rating
     */
    public String getProductRating() {
        logger.info("Getting product rating");
        try {
            return getText(productRating);
        } catch (Exception e) {
            logger.warn("Product rating not found");
            return "N/A";
        }
    }

    /**
     * Add product to cart
     */
    public void addToCart() {
        logger.info("Adding product to cart");
        click(addToCartButton);
    }

    /**
     * Buy product now
     */
    public void buyNow() {
        logger.info("Buying product now");
        click(buyNowButton);
    }

    /**
     * Set quantity
     */
    public void setQuantity(String quantity) {
        logger.info("Setting quantity to: " + quantity);
        selectDropdownByValue(quantityDropdown, quantity);
    }

    /**
     * Add to wishlist
     */
    public void addToWishlist() {
        logger.info("Adding product to wishlist");
        click(wishlistButton);
    }

    /**
     * Is product available in stock
     */
    public boolean isInStock() {
        logger.info("Checking if product is in stock");
        try {
            By stockStatus = By.xpath("//span[contains(text(), 'In Stock')]");
            return isElementDisplayed(stockStatus);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get product description
     */
    public String getProductDescription() {
        logger.info("Getting product description");
        try {
            return getText(productDescription);
        } catch (Exception e) {
            logger.warn("Product description not found");
            return "";
        }
    }

    /**
     * Check if add to cart button is enabled
     */
    public boolean isAddToCartButtonEnabled() {
        logger.info("Checking if add to cart button is enabled");
        return driver.findElement(addToCartButton).isEnabled();
    }

    /**
     * Compare this product
     */
    public void compareProduct() {
        logger.info("Comparing product");
        By compareButton = By.xpath("//span[contains(text(), 'Compare')]");
        click(compareButton);
    }

    /**
     * Scroll to reviews section
     */
    public void scrollToReviews() {
        logger.info("Scrolling to reviews section");
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(reviewSection));
    }
}


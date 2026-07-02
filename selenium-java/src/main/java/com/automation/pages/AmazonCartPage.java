package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * Amazon Cart Page - POM for shopping cart page
 */
public class AmazonCartPage extends BasePage {

    // Locators
    private By cartItems = By.xpath("//div[@data-component-type='s-cart-item']");
    private By itemPrice = By.xpath(".//span[@class='a-price-whole']");
    private By itemQuantity = By.xpath(".//input[@aria-label[contains(., 'Quantity')]]");
    private By removeButton = By.xpath(".//input[@value='Delete']");
    private By subtotal = By.xpath("//span[@id='sc-subtotal-amount-buyable']");
    private By proceedToCheckoutButton = By.xpath("//input[@value='Proceed to checkout']");
    private By saveForLaterButton = By.xpath("//input[@value='Save for later']");
    private By emptyCartMessage = By.xpath("//h1[contains(text(), 'Your Amazon Cart is empty')]");
    private By totalPrice = By.xpath("//span[@id='sc-buy-box-ptc-button']");

    /**
     * Constructor
     */
    public AmazonCartPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Get number of items in cart
     */
    public int getCartItemCount() {
        logger.info("Getting cart item count");
        List<WebElement> items = driver.findElements(cartItems);
        logger.info("Number of items in cart: " + items.size());
        return items.size();
    }

    /**
     * Remove item from cart by index
     */
    public void removeItemByIndex(int index) {
        logger.info("Removing item at index: " + index);
        List<WebElement> items = driver.findElements(cartItems);
        if (items.size() > index) {
            click(items.get(index).findElement(removeButton));
        } else {
            logger.error("Item not found at index: " + index);
            throw new RuntimeException("Item not found at index: " + index);
        }
    }

    /**
     * Update item quantity by index
     */
    public void updateQuantityByIndex(int index, String quantity) {
        logger.info("Updating quantity for item at index: " + index + " to: " + quantity);
        List<WebElement> items = driver.findElements(cartItems);
        if (items.size() > index) {
            WebElement quantityInput = items.get(index).findElement(itemQuantity);
            quantityInput.clear();
            quantityInput.sendKeys(quantity);
        }
    }

    /**
     * Get cart subtotal
     */
    public String getSubtotal() {
        logger.info("Getting cart subtotal");
        return getText(subtotal);
    }

    /**
     * Proceed to checkout
     */
    public void proceedToCheckout() {
        logger.info("Proceeding to checkout");
        click(proceedToCheckoutButton);
    }

    /**
     * Save item for later
     */
    public void saveItemForLater(int index) {
        logger.info("Saving item for later at index: " + index);
        List<WebElement> items = driver.findElements(cartItems);
        if (items.size() > index) {
            click(items.get(index).findElement(saveForLaterButton));
        }
    }

    /**
     * Check if cart is empty
     */
    public boolean isCartEmpty() {
        logger.info("Checking if cart is empty");
        return isElementDisplayed(emptyCartMessage);
    }

    /**
     * Get all item prices
     */
    public List<String> getAllItemPrices() {
        logger.info("Getting all item prices");
        List<WebElement> priceElements = driver.findElements(itemPrice);
        List<String> prices = new java.util.ArrayList<>();
        for (WebElement price : priceElements) {
            prices.add(price.getText());
        }
        return prices;
    }

    /**
     * Clear all items from cart
     */
    public void clearCart() {
        logger.info("Clearing all items from cart");
        int cartSize = getCartItemCount();
        for (int i = 0; i < cartSize; i++) {
            removeItemByIndex(0);
        }
    }

    /**
     * Get total price
     */
    public String getTotalPrice() {
        logger.info("Getting total price");
        return getText(totalPrice);
    }
}


package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * Amazon Search Results Page - POM for search results page
 */
public class AmazonSearchResultsPage extends BasePage {

    // Locators
    private By productItems = By.xpath("//div[@data-component-type='s-search-result']");
    private By productTitle = By.xpath(".//h2//a//span");
    private By productPrice = By.xpath(".//span[@class='a-price-whole']");
    private By productRating = By.xpath(".//span[@aria-label[contains(., 'stars')]]");
    private By filterByPrice = By.xpath("//span[contains(text(), 'Price')]");
    private By filterBrand = By.xpath("//span[contains(text(), 'Brands')]");
    private By sortDropdown = By.xpath("//span[@class='a-dropdown-label']");
    private By resultCount = By.xpath("//div[@data-component-type='s-result-info-bar']");

    /**
     * Constructor
     */
    public AmazonSearchResultsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Get number of products displayed
     */
    public int getProductCount() {
        logger.info("Getting product count");
        waitForPageToLoad();
        List<WebElement> products = driver.findElements(productItems);
        logger.info("Number of products found: " + products.size());
        return products.size();
    }

    /**
     * Click on first product
     */
    public void clickFirstProduct() {
        logger.info("Clicking on first product");
        List<WebElement> products = driver.findElements(productItems);
        if (!products.isEmpty()) {
            click(products.get(0).findElement(By.xpath(".//h2//a")));
        } else {
            logger.error("No products found");
            throw new RuntimeException("No products found");
        }
    }

    /**
     * Click on specific product by index
     */
    public void clickProductByIndex(int index) {
        logger.info("Clicking on product at index: " + index);
        List<WebElement> products = driver.findElements(productItems);
        if (products.size() > index) {
            click(products.get(index).findElement(By.xpath(".//h2//a")));
        } else {
            logger.error("Product not found at index: " + index);
            throw new RuntimeException("Product not found at index: " + index);
        }
    }

    /**
     * Get product title by index
     */
    public String getProductTitleByIndex(int index) {
        logger.info("Getting product title at index: " + index);
        List<WebElement> products = driver.findElements(productItems);
        if (products.size() > index) {
            return products.get(index).findElement(productTitle).getText();
        }
        return "";
    }

    /**
     * Get all product titles
     */
    public List<String> getAllProductTitles() {
        logger.info("Getting all product titles");
        waitForPageToLoad();
        List<WebElement> productTitles = driver.findElements(productTitle);
        List<String> titles = new java.util.ArrayList<>();
        for (WebElement title : productTitles) {
            titles.add(title.getText());
        }
        return titles;
    }

    /**
     * Sort by filter
     */
    public void sortBy(String sortOption) {
        logger.info("Sorting by: " + sortOption);
        click(sortDropdown);
        By sortOptionLocator = By.xpath("//a[@href[contains(., '" + sortOption + "')]]");
        click(sortOptionLocator);
    }

    /**
     * Apply price filter
     */
    public void applyPriceFilter(String minPrice, String maxPrice) {
        logger.info("Applying price filter - Min: " + minPrice + ", Max: " + maxPrice);
        // Implementation would depend on actual Amazon UI structure
    }

    /**
     * Check if search results are displayed
     */
    public boolean areSearchResultsDisplayed() {
        logger.info("Checking if search results are displayed");
        return !driver.findElements(productItems).isEmpty();
    }

    /**
     * Get search result count text
     */
    public String getResultCountText() {
        logger.info("Getting result count text");
        return getText(resultCount);
    }
}


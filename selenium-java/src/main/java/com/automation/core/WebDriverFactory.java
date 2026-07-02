package com.automation.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

/**
 * WebDriver Factory - creates and manages WebDriver instances
 */
public class WebDriverFactory {
    private static final Logger logger = LogManager.getLogger(WebDriverFactory.class);

    /**
     * Creates and returns a WebDriver instance based on browser type
     * @param browserName Browser type (chrome, firefox, edge)
     * @param headless Flag to run browser in headless mode
     * @return WebDriver instance
     */
    public static WebDriver createDriver(String browserName, Boolean headless) {
        logger.info("Creating WebDriver for browser: " + browserName);

        WebDriver driver;

        switch (browserName.toLowerCase()) {
            case "chrome":
                driver = createChromeDriver(headless);
                break;
            case "firefox":
                driver = createFirefoxDriver(headless);
                break;
            case "edge":
                driver = createEdgeDriver(headless);
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browserName);
        }

        logger.info("WebDriver created successfully for: " + browserName);
        return driver;
    }

    /**
     * Creates Chrome WebDriver with options
     */
    private static WebDriver createChromeDriver(Boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        if (headless != null && headless) {
            options.addArguments("--headless");
        }

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        return new ChromeDriver(options);
    }

    /**
     * Creates Firefox WebDriver with options
     */
    private static WebDriver createFirefoxDriver(Boolean headless) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();

        if (headless != null && headless) {
            options.addArguments("--headless");
        }

        options.addArguments("--start-maximized");

        return new FirefoxDriver(options);
    }

    /**
     * Creates Edge WebDriver with options
     */
    private static WebDriver createEdgeDriver(Boolean headless) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();

        if (headless != null && headless) {
            options.addArguments("--headless");
        }

        options.addArguments("--start-maximized");

        return new EdgeDriver(options);
    }

    /**
     * Quits the WebDriver instance
     */
    public static void quitDriver(WebDriver driver) {
        if (driver != null) {
            logger.info("Closing WebDriver");
            driver.quit();
        }
    }
}


package com.automation.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration Manager - manages application configuration properties
 */
public class ConfigurationManager {
    private static final Logger logger = LogManager.getLogger(ConfigurationManager.class);
    private static Properties properties;

    static {
        loadProperties();
    }

    /**
     * Loads properties from config.properties file
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = ConfigurationManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                logger.warn("config.properties file not found");
                return;
            }
            properties.load(input);
            logger.info("Configuration properties loaded successfully");
        } catch (IOException e) {
            logger.error("Error loading configuration properties", e);
        }
    }

    /**
     * Gets property value by key
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property not found: " + key);
        }
        return value;
    }

    /**
     * Gets property value with default value
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Gets integer property value
     */
    public static int getIntProperty(String key, int defaultValue) {
        String value = properties.getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            logger.warn("Invalid integer value for property: " + key);
            return defaultValue;
        }
    }

    /**
     * Gets boolean property value
     */
    public static boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = properties.getProperty(key);
        if (value == null) {
            return defaultValue;
        }
        return Boolean.parseBoolean(value);
    }

    /**
     * Gets base URL
     */
    public static String getBaseUrl() {
        return getProperty("base.url", "https://www.amazon.com");
    }

    /**
     * Gets browser name
     */
    public static String getBrowserName() {
        return getProperty("browser.name", "chrome");
    }

    /**
     * Gets headless mode
     */
    public static Boolean getHeadless() {
        return getBooleanProperty("browser.headless", false);
    }

    /**
     * Gets implicit timeout
     */
    public static int getImplicitTimeout() {
        return getIntProperty("browser.implicit.timeout", 10);
    }

    /**
     * Gets explicit timeout
     */
    public static int getExplicitTimeout() {
        return getIntProperty("browser.explicit.timeout", 20);
    }

    /**
     * Gets environment
     */
    public static String getEnvironment() {
        return getProperty("environment", "qa");
    }

    /**
     * Gets screenshot path
     */
    public static String getScreenshotPath() {
        return getProperty("screenshot.path", "test-output/screenshots/");
    }

    /**
     * Gets report path
     */
    public static String getReportPath() {
        return getProperty("report.path", "test-output/reports/");
    }
}


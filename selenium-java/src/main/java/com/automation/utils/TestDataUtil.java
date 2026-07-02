package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.HashMap;
import java.util.Map;

/**
 * Test Data Utility - manages test data
 */
public class TestDataUtil {
    private static final Logger logger = LogManager.getLogger(TestDataUtil.class);
    private static Map<String, Object> testData = new HashMap<>();

    /**
     * Add test data
     */
    public static void addTestData(String key, Object value) {
        logger.info("Adding test data - Key: " + key + ", Value: " + value);
        testData.put(key, value);
    }

    /**
     * Get test data
     */
    public static Object getTestData(String key) {
        Object value = testData.get(key);
        if (value == null) {
            logger.warn("Test data not found for key: " + key);
        }
        return value;
    }

    /**
     * Get test data as string
     */
    public static String getTestDataAsString(String key) {
        Object value = getTestData(key);
        return value != null ? value.toString() : null;
    }

    /**
     * Get test data as integer
     */
    public static Integer getTestDataAsInteger(String key) {
        Object value = getTestData(key);
        if (value != null) {
            if (value instanceof Integer) {
                return (Integer) value;
            } else if (value instanceof String) {
                try {
                    return Integer.parseInt((String) value);
                } catch (NumberFormatException e) {
                    logger.error("Error converting to integer: " + key, e);
                }
            }
        }
        return null;
    }

    /**
     * Remove test data
     */
    public static void removeTestData(String key) {
        logger.info("Removing test data - Key: " + key);
        testData.remove(key);
    }

    /**
     * Clear all test data
     */
    public static void clearAllTestData() {
        logger.info("Clearing all test data");
        testData.clear();
    }

    /**
     * Sample test data for products
     */
    public static Map<String, String> getProductTestData(String productType) {
        Map<String, String> data = new HashMap<>();

        switch (productType.toLowerCase()) {
            case "laptop":
                data.put("name", "Dell XPS 13 Laptop");
                data.put("brand", "Dell");
                data.put("price", "$999");
                data.put("category", "Electronics");
                break;
            case "headphones":
                data.put("name", "Sony WH-1000XM4 Headphones");
                data.put("brand", "Sony");
                data.put("price", "$349");
                data.put("category", "Electronics");
                break;
            case "book":
                data.put("name", "The Alchemist");
                data.put("author", "Paulo Coelho");
                data.put("price", "$12");
                data.put("category", "Books");
                break;
            case "shoe":
                data.put("name", "Nike Air Max 270");
                data.put("brand", "Nike");
                data.put("price", "$150");
                data.put("category", "Shoes");
                break;
            default:
                logger.warn("Unknown product type: " + productType);
        }

        return data;
    }
}


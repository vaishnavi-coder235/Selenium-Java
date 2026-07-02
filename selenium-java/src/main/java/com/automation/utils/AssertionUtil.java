package com.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * Assertion Utility - custom assertions with logging
 */
public class AssertionUtil {
    private static final Logger logger = LogManager.getLogger(AssertionUtil.class);

    /**
     * Assert that two objects are equal
     */
    public static void assertEquals(Object actual, Object expected, String message) {
        logger.info("Asserting equality - Expected: " + expected + ", Actual: " + actual);
        try {
            Assert.assertEquals(actual, expected, message);
            logger.info("Assertion passed - " + message);
        } catch (AssertionError e) {
            logger.error("Assertion failed - " + message, e);
            throw e;
        }
    }

    /**
     * Assert that value is true
     */
    public static void assertTrue(boolean condition, String message) {
        logger.info("Asserting condition is true - " + message);
        try {
            Assert.assertTrue(condition, message);
            logger.info("Assertion passed - " + message);
        } catch (AssertionError e) {
            logger.error("Assertion failed - " + message, e);
            throw e;
        }
    }

    /**
     * Assert that value is false
     */
    public static void assertFalse(boolean condition, String message) {
        logger.info("Asserting condition is false - " + message);
        try {
            Assert.assertFalse(condition, message);
            logger.info("Assertion passed - " + message);
        } catch (AssertionError e) {
            logger.error("Assertion failed - " + message, e);
            throw e;
        }
    }

    /**
     * Assert that object is not null
     */
    public static void assertNotNull(Object object, String message) {
        logger.info("Asserting object is not null - " + message);
        try {
            Assert.assertNotNull(object, message);
            logger.info("Assertion passed - " + message);
        } catch (AssertionError e) {
            logger.error("Assertion failed - " + message, e);
            throw e;
        }
    }

    /**
     * Assert that object is null
     */
    public static void assertNull(Object object, String message) {
        logger.info("Asserting object is null - " + message);
        try {
            Assert.assertNull(object, message);
            logger.info("Assertion passed - " + message);
        } catch (AssertionError e) {
            logger.error("Assertion failed - " + message, e);
            throw e;
        }
    }

    /**
     * Assert that string contains substring
     */
    public static void assertStringContains(String actual, String expected, String message) {
        logger.info("Asserting string contains - Expected substring: " + expected + ", Actual: " + actual);
        try {
            Assert.assertTrue(actual.contains(expected), message);
            logger.info("Assertion passed - " + message);
        } catch (AssertionError e) {
            logger.error("Assertion failed - " + message, e);
            throw e;
        }
    }

    /**
     * Soft assertion - continues test even if assertion fails
     */
    public static void softAssertEquals(Object actual, Object expected, String message) {
        logger.info("Soft asserting equality - Expected: " + expected + ", Actual: " + actual);
        if (!actual.equals(expected)) {
            logger.warn("Soft assertion failed - " + message);
        } else {
            logger.info("Soft assertion passed - " + message);
        }
    }
}


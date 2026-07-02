package com.automation.utils;

import com.automation.core.ConfigurationManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot Utility - handles screenshot capture
 */
public class ScreenshotUtil {
    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);

    /**
     * Takes screenshot and saves to file
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            String screenshotPath = ConfigurationManager.getScreenshotPath();

            // Create directory if not exists
            Files.createDirectories(Paths.get(screenshotPath));

            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = screenshotPath + fileName;

            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(screenshot.toPath(), Paths.get(filePath));

            logger.info("Screenshot saved: " + filePath);
            return filePath;
        } catch (IOException e) {
            logger.error("Error taking screenshot", e);
            return null;
        }
    }

    /**
     * Takes screenshot with custom path
     */
    public static String takeScreenshot(WebDriver driver, String testName, String customPath) {
        try {
            Files.createDirectories(Paths.get(customPath));

            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = customPath + fileName;

            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(screenshot.toPath(), Paths.get(filePath));

            logger.info("Screenshot saved: " + filePath);
            return filePath;
        } catch (IOException e) {
            logger.error("Error taking screenshot", e);
            return null;
        }
    }
}


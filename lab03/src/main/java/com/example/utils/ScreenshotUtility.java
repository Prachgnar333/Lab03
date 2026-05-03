package com.example.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Screenshot Utility - Captures screenshots during test execution
 * Provides methods to take and save screenshots with timestamps
 */
public class ScreenshotUtility {
    private static final String SCREENSHOT_FOLDER = "screenshots/";
    private static final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");

    static {
        // Create screenshots folder if it doesn't exist
        try {
            Files.createDirectories(Paths.get(SCREENSHOT_FOLDER));
        } catch (IOException e) {
            System.out.println("Failed to create screenshots folder: " + e.getMessage());
        }
    }

    /**
     * Capture screenshot with timestamp
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = LocalDateTime.now().format(dateFormat);
            String filename = SCREENSHOT_FOLDER + testName + "_" + timestamp + ".png";

            File destination = new File(filename);
            Files.copy(source.toPath(), destination.toPath());

            System.out.println("Screenshot saved: " + filename);
            return filename;

        } catch (Exception e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Capture screenshot with custom filename
     */
    public static String captureScreenshot(WebDriver driver, String testName, String suffix) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = LocalDateTime.now().format(dateFormat);
            String filename = SCREENSHOT_FOLDER + testName + "_" + suffix + "_" + timestamp + ".png";

            File destination = new File(filename);
            Files.copy(source.toPath(), destination.toPath());

            System.out.println("Screenshot saved: " + filename);
            return filename;

        } catch (Exception e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get screenshot as base64 string (useful for reports)
     */
    public static String getScreenshotAsBase64(WebDriver driver) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            return ts.getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            System.out.println("Failed to get screenshot as base64: " + e.getMessage());
            return null;
        }
    }

    /**
     * Clear all screenshots
     */
    public static void clearScreenshots() {
        try {
            File folder = new File(SCREENSHOT_FOLDER);
            if (folder.exists()) {
                File[] files = folder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        if (file.isFile()) {
                            Files.delete(file.toPath());
                        }
                    }
                }
            }
            System.out.println("Screenshots cleared");
        } catch (IOException e) {
            System.out.println("Failed to clear screenshots: " + e.getMessage());
        }
    }
}

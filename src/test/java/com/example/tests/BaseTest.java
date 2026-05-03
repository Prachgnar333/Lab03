package com.example.tests;

import com.example.utils.DriverManager;
import com.example.utils.ExtentReportManager;
import com.example.utils.ScreenshotUtility;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

/**
 * Base Test Class - Contains common setup and teardown for all tests
 * Initializes WebDriver, Reports, and handles test lifecycle
 */
public class BaseTest {
    protected WebDriver driver;
    private static boolean reportInitialized = false;

    /**
     * Setup before test class
     * Initialize Extent Reports (only once)
     */
    @BeforeClass
    public void beforeClass() {
        // Initialize extent report only once for all test classes
        if (!reportInitialized) {
            ExtentReportManager.initializeReport();
            reportInitialized = true;
        }
    }

    /**
     * Setup before each test method
     * Initialize WebDriver
     */
    @BeforeMethod
    public void beforeMethod() {
        // Initialize WebDriver
        DriverManager.initializeDriver("chrome");
        driver = DriverManager.getDriver();

        // Set browser to maximized
        DriverManager.maximizeWindow();
        DriverManager.deleteAllCookies();

        System.out.println("WebDriver initialized for test");
    }

    /**
     * Teardown after each test method
     * Capture screenshot on failure and close WebDriver
     */
    @AfterMethod
    public void afterMethod(ITestResult result) {
        String testName = result.getName();

        if (result.getStatus() == ITestResult.FAILURE) {
            // Capture screenshot on failure
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver, testName);
            ExtentReportManager.logFail("Test Failed: " + result.getThrowable().getMessage(), screenshotPath);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentReportManager.logPass("Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            ExtentReportManager.logSkip("Test Skipped");
        }

        // Close WebDriver
        DriverManager.quitDriver();
        System.out.println("WebDriver closed for test: " + testName);
    }

    /**
     * Teardown after test class
     */
    @AfterClass
    public void afterClass() {
        System.out.println("Test class completed");
    }
}

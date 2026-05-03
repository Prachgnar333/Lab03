package com.example.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Extent Report Manager - Manages test reporting
 * Creates and manages Extent Reports for test execution results
 */
public class ExtentReportManager {
    private static ExtentReports extent;
    private static ExtentTest test;
    private static final String REPORTS_FOLDER = "reports/";
    private static final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    /**
     * Initialize Extent Reports
     */
    public static void initializeReport() {
        String timestamp = LocalDateTime.now().format(dateFormat);
        String reportPath = REPORTS_FOLDER + "extent-report-" + timestamp + ".html";

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        sparkReporter.config().setTheme(Theme.DARK);
        sparkReporter.config().setDocumentTitle("E-Commerce Automation Test Report");
        sparkReporter.config().setReportName("Automation Test Execution Report");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Tester", "Automation Team");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("OS", System.getProperty("os.name"));

        System.out.println("Extent Report initialized: " + reportPath);
    }

    /**
     * Create new test in report
     */
    public static void createTest(String testName) {
        test = extent.createTest(testName);
    }

    /**
     * Create test with description
     */
    public static void createTest(String testName, String description) {
        test = extent.createTest(testName, description);
    }

    /**
     * Log pass status
     */
    public static void logPass(String message) {
        if (test != null) {
            test.log(Status.PASS, message);
        }
    }

    /**
     * Log fail status with screenshot
     */
    public static void logFail(String message, String screenshotPath) {
        if (test != null) {
            test.log(Status.FAIL, message);
            if (screenshotPath != null && !screenshotPath.isEmpty()) {
                test.addScreenCaptureFromPath(screenshotPath);
            }
        }
    }

    /**
     * Log fail status
     */
    public static void logFail(String message) {
        if (test != null) {
            test.log(Status.FAIL, message);
        }
    }

    /**
     * Log info status
     */
    public static void logInfo(String message) {
        if (test != null) {
            test.log(Status.INFO, message);
        }
    }

    /**
     * Log warning status
     */
    public static void logWarning(String message) {
        if (test != null) {
            test.log(Status.WARNING, message);
        }
    }

    /**
     * Log skip status
     */
    public static void logSkip(String message) {
        if (test != null) {
            test.log(Status.SKIP, message);
        }
    }

    /**
     * Add screenshot to report
     */
    public static void addScreenshot(String screenshotPath) {
        if (test != null && screenshotPath != null && !screenshotPath.isEmpty()) {
            test.addScreenCaptureFromPath(screenshotPath);
        }
    }

    /**
     * Flush report
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("Report flushed and saved");
        }
    }

    /**
     * Get current test object
     */
    public static ExtentTest getTest() {
        return test;
    }

    /**
     * Get extent report object
     */
    public static ExtentReports getExtent() {
        return extent;
    }
}

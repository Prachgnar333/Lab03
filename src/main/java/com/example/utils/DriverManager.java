package com.example.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * WebDriver Manager - Manages WebDriver lifecycle
 * Handles initialization and teardown of WebDriver instances
 */
public class DriverManager {
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    /**
     * Initialize WebDriver based on browser type
     */
    public static void initializeDriver(String browser) {
        WebDriver driver = null;

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-notifications");
                driver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                driver = new FirefoxDriver(firefoxOptions);
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        driverThreadLocal.set(driver);
    }

    /**
     * Get WebDriver instance
     */
    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new RuntimeException("WebDriver is not initialized. Call initializeDriver() first.");
        }
        return driver;
    }

    /**
     * Close WebDriver
     */
    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }

    /**
     * Set implicit wait
     */
    public static void setImplicitWait(long timeoutInSeconds) {
        getDriver().manage().timeouts().implicitlyWait(
                java.time.Duration.ofSeconds(timeoutInSeconds));
    }

    /**
     * Delete all cookies
     */
    public static void deleteAllCookies() {
        getDriver().manage().deleteAllCookies();
    }

    /**
     * Maximize browser window
     */
    public static void maximizeWindow() {
        getDriver().manage().window().maximize();
    }

    /**
     * Navigate to URL
     */
    public static void navigateTo(String url) {
        getDriver().navigate().to(url);
    }

    /**
     * Go back
     */
    public static void goBack() {
        getDriver().navigate().back();
    }

    /**
     * Refresh page
     */
    public static void refresh() {
        getDriver().navigate().refresh();
    }
}

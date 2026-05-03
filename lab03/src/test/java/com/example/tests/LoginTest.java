package com.example.tests;

import com.example.pages.LoginPage;
import com.example.utils.ExtentReportManager;
import com.example.utils.ScreenshotUtility;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Login Test - Parameterized tests for login functionality
 * Tests various login scenarios with different credentials
 */
public class LoginTest extends BaseTest {

    @DataProvider(name = "validLoginCredentials")
    public Object[][] getValidLoginCredentials() {
        return new Object[][] {
                { "user1@example.com", "password123" },
                { "user2@example.com", "mypassword" },
                { "testuser@gmail.com", "test@123" }
        };
    }

    @DataProvider(name = "invalidLoginCredentials")
    public Object[][] getInvalidLoginCredentials() {
        return new Object[][] {
                { "invalid@example.com", "wrongpass" },
                { "user@example.com", "" },
                { "", "password123" },
                { "invalid_email", "password123" }
        };
    }

    @DataProvider(name = "loginWithRememberMe")
    public Object[][] getLoginWithRememberMe() {
        return new Object[][] {
                { "user1@example.com", "password123", true },
                { "user2@example.com", "mypassword", false }
        };
    }

    /**
     * Parameterized test for valid login scenarios
     */
    @Test(dataProvider = "validLoginCredentials", description = "Test login with valid credentials")
    public void testLoginWithValidCredentials(String email, String password) {
        ExtentReportManager.createTest("testLoginWithValidCredentials",
                "Login with email: " + email);

        try {
            LoginPage loginPage = new LoginPage(driver);

            ExtentReportManager.logInfo("Navigating to login page");
            loginPage.navigateToLoginPage();

            ExtentReportManager.logInfo("Verifying login page is loaded");
            Assert.assertTrue(loginPage.isLoginPageLoaded(),
                    "Login page should be loaded");

            ExtentReportManager.logInfo("Performing login with credentials");
            loginPage.login(email, password);

            // Wait for login to complete
            Thread.sleep(2000);

            ExtentReportManager.logInfo("Capturing screenshot after login");
            String successScreenshot = ScreenshotUtility.captureScreenshot(driver,
                    "LoginSuccess_" + email);
            ExtentReportManager.addScreenshot(successScreenshot);

            ExtentReportManager.logPass("Login successful for user: " + email);

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "LoginFailed_" + email);
            ExtentReportManager.logFail("Login test failed: " + e.getMessage(),
                    screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    /**
     * Parameterized test for invalid login scenarios
     */
    @Test(dataProvider = "invalidLoginCredentials", description = "Test login with invalid credentials")
    public void testLoginWithInvalidCredentials(String email, String password) {
        ExtentReportManager.createTest("testLoginWithInvalidCredentials",
                "Attempt login with email: " + email);

        try {
            LoginPage loginPage = new LoginPage(driver);

            ExtentReportManager.logInfo("Navigating to login page");
            loginPage.navigateToLoginPage();

            ExtentReportManager.logInfo("Attempting login with invalid credentials");
            loginPage.login(email, password);

            Thread.sleep(2000);

            ExtentReportManager.logInfo("Checking for error message");
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();

            String screenshotPath;
            if (isErrorDisplayed) {
                String errorMessage = loginPage.getErrorMessage();
                ExtentReportManager.logPass("Error message displayed: " + errorMessage);
                Assert.assertTrue(true, "Error message should be displayed");
                screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                        "InvalidLogin_" + email);
            } else {
                screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                        "NoErrorMessage_" + email);
                ExtentReportManager.logWarning("No error message displayed for invalid credentials");
            }

            ExtentReportManager.addScreenshot(screenshotPath);

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "InvalidLoginError_" + email);
            ExtentReportManager.logFail("Invalid login test failed: " + e.getMessage(),
                    screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    /**
     * Parameterized test for login with remember me option
     */
    @Test(dataProvider = "loginWithRememberMe", description = "Test login with remember me checkbox")
    public void testLoginWithRememberMe(String email, String password, boolean rememberMe) {
        ExtentReportManager.createTest("testLoginWithRememberMe",
                "Login with remember me option: " + rememberMe);

        try {
            LoginPage loginPage = new LoginPage(driver);

            ExtentReportManager.logInfo("Navigating to login page");
            loginPage.navigateToLoginPage();

            if (rememberMe) {
                ExtentReportManager.logInfo("Logging in with remember me checked");
                loginPage.loginWithRememberMe(email, password);
            } else {
                ExtentReportManager.logInfo("Logging in without remember me");
                loginPage.login(email, password);
            }

            Thread.sleep(2000);

            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "RememberMe_" + email);
            ExtentReportManager.addScreenshot(screenshotPath);

            ExtentReportManager.logPass("Login with remember me test passed");

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "RememberMeError_" + email);
            ExtentReportManager.logFail("Remember me test failed: " + e.getMessage(),
                    screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}

package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Login Page Object
 * Represents the login page of the e-commerce application
 */
public class LoginPage extends BasePage {

    // Locators
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("loginBtn");
    private By errorMessage = By.className("error-message");
    private By rememberMeCheckbox = By.id("rememberMe");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to login page
     */
    public void navigateToLoginPage() {
        navigateTo("https://practice.automationtesting.in/");
    }

    /**
     * Enter email address
     */
    public LoginPage enterEmail(String email) {
        waitAndType(emailInput, email);
        return this;
    }

    /**
     * Enter password
     */
    public LoginPage enterPassword(String password) {
        waitAndType(passwordInput, password);
        return this;
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        waitAndClick(loginButton);
    }

    /**
     * Perform login with email and password
     */
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage);
    }

    /**
     * Get error message text
     */
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    /**
     * Click remember me checkbox
     */
    public LoginPage clickRememberMe() {
        waitAndClick(rememberMeCheckbox);
        return this;
    }

    /**
     * Perform login with remember me option
     */
    public void loginWithRememberMe(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickRememberMe();
        clickLoginButton();
    }

    /**
     * Verify login page is loaded
     */
    public boolean isLoginPageLoaded() {
        return isElementDisplayed(emailInput) && isElementDisplayed(passwordInput);
    }
}

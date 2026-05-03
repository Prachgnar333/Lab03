package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * Cart Page Object
 * Represents the shopping cart page of the e-commerce application
 */
public class CartPage extends BasePage {

    // Locators
    private By cartItems = By.className("cart-item");
    private By itemName = By.className("item-name");
    private By itemPrice = By.className("item-price");
    private By itemQuantity = By.className("item-quantity");
    private By removeButton = By.className("remove-item");
    private By cartTotal = By.id("cart-total");
    private By checkoutButton = By.id("checkout-btn");
    private By emptyCartMessage = By.className("empty-cart-message");
    private By continueShopping = By.id("continue-shopping");
    private By updateQuantity = By.className("update-qty");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to cart page
     */
    public void navigateToCartPage() {
        navigateTo("https://practice.automationtesting.in/cart/");
    }

    /**
     * Get list of all cart items
     */
    public List<WebElement> getCartItems() {
        return driver.findElements(cartItems);
    }

    /**
     * Get number of items in cart
     */
    public int getCartItemCount() {
        return getCartItems().size();
    }

    /**
     * Get item price
     */
    public String getItemPrice(int itemIndex) {
        List<WebElement> items = getCartItems();
        if (itemIndex < items.size()) {
            return items.get(itemIndex).findElement(itemPrice).getText();
        }
        return null;
    }

    /**
     * Get item quantity
     */
    public String getItemQuantity(int itemIndex) {
        List<WebElement> items = getCartItems();
        if (itemIndex < items.size()) {
            return items.get(itemIndex).findElement(itemQuantity).getAttribute("value");
        }
        return null;
    }

    /**
     * Remove item from cart by index
     */
    public void removeItem(int itemIndex) {
        List<WebElement> items = getCartItems();
        if (itemIndex < items.size()) {
            items.get(itemIndex).findElement(removeButton).click();
        }
    }

    /**
     * Update item quantity
     */
    public void updateItemQuantity(int itemIndex, int newQuantity) {
        List<WebElement> items = getCartItems();
        if (itemIndex < items.size()) {
            WebElement qtyInput = items.get(itemIndex).findElement(itemQuantity);
            qtyInput.clear();
            qtyInput.sendKeys(String.valueOf(newQuantity));
            items.get(itemIndex).findElement(updateQuantity).click();
        }
    }

    /**
     * Get cart total
     */
    public String getCartTotal() {
        return getText(cartTotal);
    }

    /**
     * Click checkout button
     */
    public void clickCheckoutButton() {
        waitAndClick(checkoutButton);
    }

    /**
     * Click continue shopping button
     */
    public void clickContinueShopping() {
        waitAndClick(continueShopping);
    }

    /**
     * Check if cart is empty
     */
    public boolean isCartEmpty() {
        return isElementDisplayed(emptyCartMessage);
    }

    /**
     * Verify cart page is loaded
     */
    public boolean isCartPageLoaded() {
        return isElementDisplayed(checkoutButton) || isElementDisplayed(emptyCartMessage);
    }

    /**
     * Verify item exists in cart
     */
    public boolean isItemInCart(String itemName) {
        List<WebElement> items = getCartItems();
        for (WebElement item : items) {
            if (item.findElement(this.itemName).getText().contains(itemName)) {
                return true;
            }
        }
        return false;
    }
}

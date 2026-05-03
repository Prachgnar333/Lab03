package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * Product Page Object
 * Represents the product listing page of the e-commerce application
 */
public class ProductPage extends BasePage {

    // Locators
    private By productList = By.className("product-item");
    private By productName = By.className("product-title");
    private By productPrice = By.className("price");
    private By addToCartButton = By.xpath("//button[contains(text(), 'Add to Cart')]");
    private By filterPrice = By.id("filter-price");
    private By sortBy = By.id("sort-by");
    private By searchInput = By.id("search");
    private By cartIcon = By.className("cart-icon");
    private By cartCount = By.className("cart-count");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to products page
     */
    public void navigateToProductsPage() {
        navigateTo("https://practice.automationtesting.in/shop/");
    }

    /**
     * Get list of all products
     */
    public List<WebElement> getProductList() {
        return driver.findElements(productList);
    }

    /**
     * Get product count
     */
    public int getProductCount() {
        return getProductList().size();
    }

    /**
     * Add product to cart by index
     */
    public void addProductToCart(int productIndex) {
        List<WebElement> products = getProductList();
        if (productIndex < products.size()) {
            products.get(productIndex).findElement(addToCartButton).click();
        }
    }

    /**
     * Add product to cart by name
     */
    public void addProductToCartByName(String productName) {
        List<WebElement> products = getProductList();
        for (WebElement product : products) {
            if (product.findElement(this.productName).getText().contains(productName)) {
                product.findElement(addToCartButton).click();
                break;
            }
        }
    }

    /**
     * Get product price by name
     */
    public String getProductPrice(String productName) {
        List<WebElement> products = getProductList();
        for (WebElement product : products) {
            if (product.findElement(this.productName).getText().contains(productName)) {
                return product.findElement(this.productPrice).getText();
            }
        }
        return null;
    }

    /**
     * Search for product
     */
    public void searchProduct(String searchTerm) {
        waitAndType(searchInput, searchTerm);
        driver.findElement(searchInput).sendKeys(org.openqa.selenium.Keys.ENTER);
    }

    /**
     * Filter products by price
     */
    public void filterByPrice(String priceRange) {
        waitAndClick(filterPrice);
        // Implementation depends on actual UI
    }

    /**
     * Sort products
     */
    public void sortProducts(String sortOption) {
        waitAndClick(sortBy);
        // Implementation depends on actual UI
    }

    /**
     * Get cart item count
     */
    public int getCartItemCount() {
        String count = getText(cartCount);
        return Integer.parseInt(count.replaceAll("\\D", ""));
    }

    /**
     * Click on cart icon
     */
    public void clickCartIcon() {
        waitAndClick(cartIcon);
    }

    /**
     * Verify product page loaded
     */
    public boolean isProductPageLoaded() {
        return isElementDisplayed(productList);
    }
}

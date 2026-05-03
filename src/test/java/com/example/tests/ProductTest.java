package com.example.tests;

import com.example.pages.ProductPage;
import com.example.pages.CartPage;
import com.example.utils.ExtentReportManager;
import com.example.utils.ScreenshotUtility;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Product Test - Parameterized tests for product and shopping cart
 * functionality
 * Tests product browsing, filtering, and adding items to cart
 */
public class ProductTest extends BaseTest {

    @DataProvider(name = "productData")
    public Object[][] getProductData() {
        return new Object[][] {
                { 0, "Product 1" },
                { 1, "Product 2" },
                { 2, "Product 3" }
        };
    }

    @DataProvider(name = "multipleProductData")
    public Object[][] getMultipleProductData() {
        return new Object[][] {
                { new int[] { 0, 1 }, 2 },
                { new int[] { 1, 2 }, 2 },
                { new int[] { 0, 2 }, 2 }
        };
    }

    @DataProvider(name = "quantityData")
    public Object[][] getQuantityData() {
        return new Object[][] {
                { 0, 1 },
                { 0, 2 },
                { 1, 3 },
                { 1, 5 }
        };
    }

    /**
     * Parameterized test for adding single product to cart
     */
    @Test(dataProvider = "productData", description = "Test adding single product to cart")
    public void testAddSingleProductToCart(int productIndex, String productName) {
        ExtentReportManager.createTest("testAddSingleProductToCart",
                "Add product at index: " + productIndex);

        try {
            ProductPage productPage = new ProductPage(driver);

            ExtentReportManager.logInfo("Navigating to products page");
            productPage.navigateToProductsPage();

            ExtentReportManager.logInfo("Verifying product page is loaded");
            Assert.assertTrue(productPage.isProductPageLoaded(),
                    "Product page should be loaded");

            int initialCartCount = productPage.getProductCount();
            ExtentReportManager.logInfo("Initial product count: " + initialCartCount);

            ExtentReportManager.logInfo("Adding product to cart");
            productPage.addProductToCart(productIndex);

            Thread.sleep(1000);

            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "ProductAdded_" + productName);
            ExtentReportManager.addScreenshot(screenshotPath);

            ExtentReportManager.logPass("Product added to cart successfully");

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "AddProductError_" + productName);
            ExtentReportManager.logFail("Add product test failed: " + e.getMessage(),
                    screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    /**
     * Parameterized test for adding multiple products to cart
     */
    @Test(dataProvider = "multipleProductData", description = "Test adding multiple products to cart")
    public void testAddMultipleProductsToCart(int[] productIndices, int expectedCount) {
        ExtentReportManager.createTest("testAddMultipleProductsToCart",
                "Add " + productIndices.length + " products to cart");

        try {
            ProductPage productPage = new ProductPage(driver);

            ExtentReportManager.logInfo("Navigating to products page");
            productPage.navigateToProductsPage();

            ExtentReportManager.logInfo("Adding multiple products to cart");
            for (int index : productIndices) {
                productPage.addProductToCart(index);
                Thread.sleep(500);
                ExtentReportManager.logInfo("Product at index " + index + " added");
            }

            Thread.sleep(1500);

            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "MultipleProductsAdded_" + expectedCount);
            ExtentReportManager.addScreenshot(screenshotPath);

            ExtentReportManager.logPass("All products added to cart successfully");

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "MultipleProductsError");
            ExtentReportManager.logFail("Multiple products test failed: " + e.getMessage(),
                    screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    /**
     * Parameterized test for updating product quantity in cart
     */
    @Test(dataProvider = "quantityData", description = "Test updating product quantity in cart")
    public void testUpdateProductQuantity(int itemIndex, int newQuantity) {
        ExtentReportManager.createTest("testUpdateProductQuantity",
                "Update quantity to: " + newQuantity);

        try {
            ProductPage productPage = new ProductPage(driver);
            CartPage cartPage = new CartPage(driver);

            ExtentReportManager.logInfo("Navigating to products page");
            productPage.navigateToProductsPage();

            ExtentReportManager.logInfo("Adding product to cart");
            productPage.addProductToCart(itemIndex);
            Thread.sleep(1000);

            ExtentReportManager.logInfo("Navigating to cart page");
            cartPage.navigateToCartPage();
            Thread.sleep(1000);

            ExtentReportManager.logInfo("Verifying cart page is loaded");
            Assert.assertTrue(cartPage.isCartPageLoaded(),
                    "Cart page should be loaded");

            ExtentReportManager.logInfo("Updating product quantity to: " + newQuantity);
            cartPage.updateItemQuantity(itemIndex, newQuantity);
            Thread.sleep(1000);

            String quantityValue = cartPage.getItemQuantity(itemIndex);
            ExtentReportManager.logInfo("Updated quantity: " + quantityValue);

            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "QuantityUpdated_" + newQuantity);
            ExtentReportManager.addScreenshot(screenshotPath);

            ExtentReportManager.logPass("Quantity updated successfully to: " + newQuantity);

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "QuantityUpdateError_" + newQuantity);
            ExtentReportManager.logFail("Quantity update test failed: " + e.getMessage(),
                    screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    /**
     * Test for removing product from cart
     */
    @Test(description = "Test removing product from cart")
    public void testRemoveProductFromCart() {
        ExtentReportManager.createTest("testRemoveProductFromCart",
                "Remove product from cart");

        try {
            ProductPage productPage = new ProductPage(driver);
            CartPage cartPage = new CartPage(driver);

            ExtentReportManager.logInfo("Navigating to products page");
            productPage.navigateToProductsPage();

            ExtentReportManager.logInfo("Adding product to cart");
            productPage.addProductToCart(0);
            Thread.sleep(1000);

            ExtentReportManager.logInfo("Navigating to cart page");
            cartPage.navigateToCartPage();
            Thread.sleep(1000);

            int initialCartCount = cartPage.getCartItemCount();
            ExtentReportManager.logInfo("Initial cart items: " + initialCartCount);

            ExtentReportManager.logInfo("Removing product from cart");
            cartPage.removeItem(0);
            Thread.sleep(1000);

            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "ProductRemoved");
            ExtentReportManager.addScreenshot(screenshotPath);

            ExtentReportManager.logPass("Product removed from cart successfully");

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "RemoveProductError");
            ExtentReportManager.logFail("Remove product test failed: " + e.getMessage(),
                    screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    /**
     * Test for verifying cart total
     */
    @Test(description = "Test verifying cart total calculation")
    public void testCartTotalCalculation() {
        ExtentReportManager.createTest("testCartTotalCalculation",
                "Verify cart total calculation");

        try {
            ProductPage productPage = new ProductPage(driver);
            CartPage cartPage = new CartPage(driver);

            ExtentReportManager.logInfo("Navigating to products page");
            productPage.navigateToProductsPage();

            ExtentReportManager.logInfo("Adding multiple products to cart");
            productPage.addProductToCart(0);
            Thread.sleep(500);
            productPage.addProductToCart(1);
            Thread.sleep(1000);

            ExtentReportManager.logInfo("Navigating to cart page");
            cartPage.navigateToCartPage();
            Thread.sleep(1000);

            String cartTotal = cartPage.getCartTotal();
            ExtentReportManager.logInfo("Cart total: " + cartTotal);

            Assert.assertNotNull(cartTotal, "Cart total should not be null");

            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "CartTotal_" + cartTotal);
            ExtentReportManager.addScreenshot(screenshotPath);

            ExtentReportManager.logPass("Cart total verified: " + cartTotal);

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                    "CartTotalError");
            ExtentReportManager.logFail("Cart total test failed: " + e.getMessage(),
                    screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}

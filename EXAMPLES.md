# Implementation Examples - E-Commerce Automation Framework

## Example 1: Creating a New Page Object

### Step 1: Create Checkout Page

```java
package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    // Locators
    private By firstNameInput = By.id("firstName");
    private By lastNameInput = By.id("lastName");
    private By emailInput = By.id("email");
    private By addressInput = By.id("address");
    private By placeOrderButton = By.id("placeOrderBtn");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToCheckout() {
        navigateTo("https://practice.automationtesting.in/checkout/");
    }

    public CheckoutPage enterFirstName(String firstName) {
        waitAndType(firstNameInput, firstName);
        return this;
    }

    public CheckoutPage enterLastName(String lastName) {
        waitAndType(lastNameInput, lastName);
        return this;
    }

    public CheckoutPage enterEmail(String email) {
        waitAndType(emailInput, email);
        return this;
    }

    public CheckoutPage enterAddress(String address) {
        waitAndType(addressInput, address);
        return this;
    }

    public void placeOrder() {
        waitAndClick(placeOrderButton);
    }

    public boolean isCheckoutPageLoaded() {
        return isElementDisplayed(firstNameInput);
    }
}
```

---

## Example 2: Creating Parameterized Tests

### Checkout Tests with Multiple Addresses

```java
package com.example.tests;

import com.example.pages.CheckoutPage;
import com.example.utils.ExtentReportManager;
import com.example.utils.ScreenshotUtility;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @DataProvider(name = "checkoutData")
    public Object[][] getCheckoutData() {
        return new Object[][] {
            {"John", "Doe", "john@example.com", "123 Main St, City, ZIP"},
            {"Jane", "Smith", "jane@example.com", "456 Oak Ave, Town, ZIP"},
            {"Bob", "Johnson", "bob@example.com", "789 Pine Rd, Village, ZIP"}
        };
    }

    @Test(dataProvider = "checkoutData", description = "Test checkout with different addresses")
    public void testCheckoutWithDifferentAddresses(String firstName, String lastName,
                                                    String email, String address) {
        ExtentReportManager.createTest("testCheckout",
            "Checkout for: " + firstName + " " + lastName);

        try {
            CheckoutPage checkoutPage = new CheckoutPage(driver);

            ExtentReportManager.logInfo("Navigating to checkout");
            checkoutPage.navigateToCheckout();

            Assert.assertTrue(checkoutPage.isCheckoutPageLoaded(),
                "Checkout page should be loaded");

            ExtentReportManager.logInfo("Entering checkout details");
            checkoutPage.enterFirstName(firstName)
                       .enterLastName(lastName)
                       .enterEmail(email)
                       .enterAddress(address)
                       .placeOrder();

            Thread.sleep(2000);

            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                "Checkout_" + firstName);
            ExtentReportManager.addScreenshot(screenshotPath);

            ExtentReportManager.logPass("Checkout successful for: " + firstName);

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
                "CheckoutFailed_" + firstName);
            ExtentReportManager.logFail("Checkout failed: " + e.getMessage(),
                screenshotPath);
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}
```

---

## Example 3: Complex Test Scenarios

### Search and Filter Test

```java
@DataProvider(name = "searchFilters")
public Object[][] getSearchFilters() {
    return new Object[][] {
        {"laptop", "price_low_to_high"},
        {"phone", "price_high_to_low"},
        {"tablet", "newest_first"}
    };
}

@Test(dataProvider = "searchFilters", description = "Test search with filters")
public void testSearchWithFilters(String searchTerm, String sortOption) {
    ExtentReportManager.createTest("testSearchWithFilters",
        "Search: " + searchTerm + " | Sort: " + sortOption);

    try {
        ProductPage productPage = new ProductPage(driver);

        ExtentReportManager.logInfo("Navigating to products");
        productPage.navigateToProductsPage();

        ExtentReportManager.logInfo("Searching for: " + searchTerm);
        productPage.searchProduct(searchTerm);

        Thread.sleep(1000);

        int productCount = productPage.getProductCount();
        ExtentReportManager.logInfo("Found " + productCount + " products");

        ExtentReportManager.logInfo("Applying sort: " + sortOption);
        productPage.sortProducts(sortOption);

        Thread.sleep(1000);

        String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
            "SearchResults_" + searchTerm);
        ExtentReportManager.addScreenshot(screenshotPath);

        ExtentReportManager.logPass("Search and filter successful");
        Assert.assertTrue(productCount > 0, "Should find products");

    } catch (Exception e) {
        String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
            "SearchError_" + searchTerm);
        ExtentReportManager.logFail("Search test failed: " + e.getMessage(),
            screenshotPath);
        Assert.fail("Test failed: " + e.getMessage());
    }
}
```

---

## Example 4: Extended Test with Multiple Operations

### Complete Shopping Workflow

```java
@Test(description = "Complete shopping workflow")
public void testCompleteShoppingWorkflow() {
    ExtentReportManager.createTest("testCompleteWorkflow",
        "Complete shopping from login to checkout");

    try {
        // Step 1: Login
        ExtentReportManager.logInfo("Step 1: User Login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();
        loginPage.login("user@example.com", "password123");
        Thread.sleep(1500);

        ScreenshotUtility.captureScreenshot(driver, "Step1_LoggedIn");
        ExtentReportManager.logPass("✓ User logged in successfully");

        // Step 2: Browse Products
        ExtentReportManager.logInfo("Step 2: Browse Products");
        ProductPage productPage = new ProductPage(driver);
        productPage.navigateToProductsPage();
        Assert.assertTrue(productPage.isProductPageLoaded());

        int productCount = productPage.getProductCount();
        ExtentReportManager.logInfo("Products found: " + productCount);

        ScreenshotUtility.captureScreenshot(driver, "Step2_ProductsPage");
        ExtentReportManager.logPass("✓ Products page loaded");

        // Step 3: Add Products to Cart
        ExtentReportManager.logInfo("Step 3: Add Products to Cart");
        productPage.addProductToCart(0);
        Thread.sleep(500);
        productPage.addProductToCart(1);
        Thread.sleep(1500);

        ScreenshotUtility.captureScreenshot(driver, "Step3_CartItems");
        ExtentReportManager.logPass("✓ Products added to cart");

        // Step 4: Review Cart
        ExtentReportManager.logInfo("Step 4: Review Shopping Cart");
        CartPage cartPage = new CartPage(driver);
        cartPage.navigateToCartPage();
        Thread.sleep(1000);

        int cartItems = cartPage.getCartItemCount();
        String cartTotal = cartPage.getCartTotal();

        ExtentReportManager.logInfo("Cart items: " + cartItems);
        ExtentReportManager.logInfo("Cart total: " + cartTotal);

        ScreenshotUtility.captureScreenshot(driver, "Step4_CartReview");
        ExtentReportManager.logPass("✓ Cart reviewed: " + cartItems + " items, Total: " + cartTotal);

        // Step 5: Checkout
        ExtentReportManager.logInfo("Step 5: Proceed to Checkout");
        cartPage.clickCheckoutButton();
        Thread.sleep(2000);

        ScreenshotUtility.captureScreenshot(driver, "Step5_Checkout");
        ExtentReportManager.logPass("✓ Checkout initiated");

        ExtentReportManager.logPass("✓✓✓ Complete workflow successful!");

    } catch (Exception e) {
        String screenshotPath = ScreenshotUtility.captureScreenshot(driver,
            "WorkflowError");
        ExtentReportManager.logFail("Workflow failed: " + e.getMessage(),
            screenshotPath);
        Assert.fail("Test failed: " + e.getMessage());
    }
}
```

---

## Example 5: Advanced Features - Custom Wait with Conditions

### Custom Wait in BasePage

```java
// Add to BasePage.java
protected void waitForPageToLoad() {
    wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.tagName("body")));
}

protected void waitForJavaScriptToComplete() {
    wait.until((WebDriver driver) ->
        ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete")
    );
}

// Usage in test
productPage.navigateToProductsPage();
productPage.waitForPageToLoad();
productPage.waitForJavaScriptToComplete();
```

---

## Example 6: Multiple Data Sets with Complex Objects

```java
public class OrderData {
    public String firstName;
    public String lastName;
    public String email;
    public String[] productIds;

    public OrderData(String firstName, String lastName, String email, String[] productIds) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.productIds = productIds;
    }
}

@DataProvider(name = "complexOrderData")
public Object[][] getComplexOrderData() {
    return new Object[][] {
        {new OrderData("John", "Doe", "john@example.com", new String[]{"P001", "P002"})},
        {new OrderData("Jane", "Smith", "jane@example.com", new String[]{"P003", "P004", "P005"})},
        {new OrderData("Bob", "Wilson", "bob@example.com", new String[]{"P001", "P006"})}
    };
}

@Test(dataProvider = "complexOrderData")
public void testOrderWithMultipleProducts(OrderData orderData) {
    // Test implementation with complex objects
}
```

---

## Example 7: Running Tests in Parallel

Update testng.xml:

```xml
<suite name="Parallel Test Suite" parallel="methods" thread-count="3">
    <test name="Login Tests">
        <classes>
            <class name="com.example.tests.LoginTest"/>
        </classes>
    </test>

    <test name="Product Tests">
        <classes>
            <class name="com.example.tests.ProductTest"/>
        </classes>
    </test>
</suite>
```

---

## Tips for Success

1. **Always extend BasePage** - Inherit common waits and methods
2. **Use Data Providers** - Parameterize with multiple datasets
3. **Log Everything** - Use ExtentReportManager.logInfo()
4. **Capture Screenshots** - On failures and key steps
5. **Handle Waits** - Use explicit waits, not Thread.sleep()
6. **Return 'this'** - For fluent interface in page objects
7. **Organize Tests** - Group related tests in test classes
8. **Keep Test Data** - In @DataProvider methods, not hardcoded

---

**These examples demonstrate the framework's flexibility for real-world automation testing!**

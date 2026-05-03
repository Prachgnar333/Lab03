# E-Commerce UI Automation Testing Lab 03

## Overview

This lab demonstrates a professional e-commerce UI automation testing framework built with:

- **Selenium WebDriver** - For web browser automation
- **TestNG** - For test framework and parameterization
- **Page Object Model** - For maintainable test code
- **Extent Reports** - For comprehensive test reporting
- **Screenshots** - Automatic screenshot capture on test failures

## Project Structure

```
lab03/
├── src/
│   ├── main/java/com/example/
│   │   ├── pages/           # Page Object Models
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── ProductPage.java
│   │   │   └── CartPage.java
│   │   └── utils/           # Utility Classes
│   │       ├── DriverManager.java
│   │       ├── ScreenshotUtility.java
│   │       └── ExtentReportManager.java
│   ├── test/java/com/example/
│   │   └── tests/          # Test Classes
│   │       ├── BaseTest.java
│   │       ├── LoginTest.java
│   │       └── ProductTest.java
│   └── test/resources/
│       └── testng.xml      # TestNG Configuration
├── pom.xml                 # Maven Configuration
├── screenshots/            # Screenshots (auto-generated)
└── reports/               # Test Reports (auto-generated)
```

## Key Features

### 1. Page Object Model (POM)

- **BasePage.java**: Parent class containing common methods
  - `waitForElement()` - Explicit wait for element visibility
  - `waitAndClick()` - Wait and click element
  - `waitAndType()` - Wait and type text
  - `getText()` - Get element text
  - `isElementDisplayed()` - Check element visibility

- **LoginPage.java**: Login page operations
  - `navigateToLoginPage()` - Navigate to login
  - `login()` - Perform login
  - `loginWithRememberMe()` - Login with remember me option
  - `isErrorMessageDisplayed()` - Check error messages

- **ProductPage.java**: Product listing operations
  - `getProductList()` - Get all products
  - `addProductToCart()` - Add product to cart
  - `searchProduct()` - Search for product
  - `sortProducts()` - Sort products
  - `getProductPrice()` - Get product price

- **CartPage.java**: Shopping cart operations
  - `getCartItems()` - Get cart items
  - `removeItem()` - Remove item from cart
  - `updateItemQuantity()` - Update product quantity
  - `getCartTotal()` - Get cart total
  - `clickCheckoutButton()` - Proceed to checkout

### 2. Parameterized Tests with TestNG

#### Login Test (LoginTest.java)

- **testLoginWithValidCredentials**: Tests login with 3 different valid credential sets
  - Data-driven testing using @DataProvider
  - Validates successful login
- **testLoginWithInvalidCredentials**: Tests login failure scenarios
  - Tests invalid email/password combinations
  - Verifies error message display

- **testLoginWithRememberMe**: Tests remember me functionality
  - Tests with and without remember me option
  - 2 different parameter combinations

#### Product Test (ProductTest.java)

- **testAddSingleProductToCart**: Parameterized test for adding products
  - Tests adding products at different indices
- **testAddMultipleProductsToCart**: Tests adding multiple products
  - Tests adding 2-3 products in one session

- **testUpdateProductQuantity**: Parameterized quantity update test
  - Tests various quantity values (1, 2, 3, 5)
  - 4 different parameter combinations

- **testRemoveProductFromCart**: Tests product removal
- **testCartTotalCalculation**: Verifies cart total calculation

### 3. Utility Classes

#### DriverManager.java

- Manages WebDriver lifecycle
- Supports Chrome, Firefox, and Edge browsers
- Thread-safe driver management
- Methods:
  - `initializeDriver(browser)` - Initialize WebDriver
  - `getDriver()` - Get WebDriver instance
  - `quitDriver()` - Close WebDriver
  - `maximizeWindow()` - Maximize window
  - `deleteAllCookies()` - Clear cookies

#### ScreenshotUtility.java

- Automatic screenshot capture
- Saves with timestamp
- Methods:
  - `captureScreenshot(driver, testName)` - Capture screenshot
  - `getScreenshotAsBase64(driver)` - Get as base64 string
  - `clearScreenshots()` - Delete all screenshots

#### ExtentReportManager.java

- HTML test reporting
- Multiple log levels: PASS, FAIL, INFO, WARNING, SKIP
- Methods:
  - `initializeReport()` - Initialize Extent Reports
  - `createTest(testName)` - Create new test
  - `logPass(message)` - Log pass status
  - `logFail(message, screenshot)` - Log fail with screenshot
  - `addScreenshot(path)` - Add screenshot to report
  - `flushReport()` - Generate and save report

### 4. Test Configuration

#### BaseTest.java

- Contains setup and teardown methods
- `@BeforeClass` - Initialize Extent Reports (once)
- `@BeforeMethod` - Initialize WebDriver
- `@AfterMethod` - Handle failures and close WebDriver
- Automatic screenshot capture on test failure

#### testng.xml

- Test suite configuration
- Organizes tests into logical groups
- Can run tests sequentially or in parallel

## Running Tests

### Prerequisites

- Java 11 or higher
- Maven installed
- Chrome/Firefox/Edge browser

### Build Project

```bash
mvn clean compile
```

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=ProductTest
```

### Run Specific Test Method

```bash
mvn test -Dtest=LoginTest#testLoginWithValidCredentials
```

### Run from TestNG XML

```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

## Test Reports

### Extent Report

- Location: `reports/extent-report-*.html`
- Contains:
  - Test execution summary
  - Pass/Fail statistics
  - Screenshots for failures
  - Detailed logs
  - System information

### Screenshots

- Location: `screenshots/`
- Named pattern: `{TestName}_{Timestamp}.png`
- Automatically captured on test failure

## Parameterization Examples

### Login Test Parameters

```
Email: user1@example.com | Password: password123
Email: user2@example.com | Password: mypassword
Email: testuser@gmail.com | Password: test@123
```

### Product Test Parameters

- Single product addition: Product indices 0, 1, 2
- Multiple products: [0,1], [1,2], [0,2]
- Quantity update: (0,1), (0,2), (1,3), (1,5)

## Key TestNG Features Used

1. **@DataProvider**: Provides test data

   ```java
   @DataProvider(name = "validLoginCredentials")
   public Object[][] getValidLoginCredentials() { ... }

   @Test(dataProvider = "validLoginCredentials")
   public void testLoginWithValidCredentials(String email, String password) { ... }
   ```

2. **@Test**: Marks test methods

   ```java
   @Test(description = "Test adding product to cart")
   ```

3. **@BeforeClass/@AfterClass**: Class-level setup/teardown

4. **@BeforeMethod/@AfterMethod**: Test method setup/teardown

## Best Practices Implemented

1. ✅ **Page Object Model**: Separated page logic from test logic
2. ✅ **Data-Driven Testing**: Tests parameterized with multiple datasets
3. ✅ **Explicit Waits**: Used WebDriverWait instead of Thread.sleep
4. ✅ **Error Handling**: Try-catch blocks with screenshot capture
5. ✅ **Test Reporting**: Comprehensive logging and screenshots
6. ✅ **Thread Safety**: Thread-local WebDriver management
7. ✅ **DRY Principle**: Reusable methods in BasePage
8. ✅ **Fluent Interface**: Method chaining for readability

## Common Issues and Solutions

### Issue: WebDriver not found

**Solution**: WebDriverManager automatically downloads drivers. Check internet connection.

### Issue: Tests timing out

**Solution**: Increase wait timeout in BasePage (currently 10 seconds)

### Issue: Screenshots not captured

**Solution**: Ensure `screenshots/` folder is created with proper permissions

### Issue: Extent Report not generated

**Solution**: Check `reports/` folder permissions and ensure Extent dependency is installed

## Extending the Framework

### Adding New Page

1. Create class extending BasePage
2. Define locators as private By variables
3. Implement page methods
4. Use in test classes

### Adding New Test

1. Create test class extending BaseTest
2. Use @DataProvider for parameterization
3. Use ExtentReportManager for logging
4. Run with `mvn test`

### Custom Wait Conditions

```java
// Add to BasePage
protected void waitForCustomCondition(ExpectedCondition<?> condition) {
    wait.until(condition);
}
```

## Dependencies

- **Selenium WebDriver**: 4.15.0
- **TestNG**: 7.8.1
- **WebDriverManager**: 5.7.0
- **Extent Reports**: 5.1.1

## Author Notes

This framework provides a solid foundation for e-commerce UI automation testing with:

- Maintainable code structure
- Reusable components
- Professional reporting
- Data-driven testing approach
- Scalable architecture for adding more tests

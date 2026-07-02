# Amazon Portal Automation - Selenium Java Framework

## Overview
This is a production-ready **Selenium WebDriver automation framework** built with **Java** for testing Amazon Portal-like e-commerce websites. It follows industry best practices including Page Object Model (POM), TestNG, and comprehensive logging.

## Project Structure

```
amazon-portal-automation/
├── pom.xml                                    # Maven configuration
├── testng.xml                                 # TestNG configuration
├── README.md                                  # This file
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/automation/
│   │   │       ├── base/
│   │   │       │   ├── BaseTest.java          # Base test class
│   │   │       │   └── BasePage.java          # Base page object
│   │   │       ├── core/
│   │   │       │   ├── WebDriverFactory.java  # WebDriver creation
│   │   │       │   └── ConfigurationManager.java # Config management
│   │   │       ├── pages/
│   │   │       │   ├── AmazonHomePage.java
│   │   │       │   ├── AmazonSearchResultsPage.java
│   │   │       │   ├── AmazonProductDetailsPage.java
│   │   │       │   └── AmazonCartPage.java
│   │   │       └── utils/
│   │   │           ├── ScreenshotUtil.java
│   │   │           ├── TestDataUtil.java
│   │   │           ├── AssertionUtil.java
│   │   │           └── WaitUtil.java
│   │   └── resources/
│   │       ├── config.properties              # Configuration file
│   │       └── log4j2.xml                     # Logging configuration
│   └── test/
│       └── java/
│           └── com/automation/tests/
│               ├── LoginTest.java
│               ├── SearchTest.java
│               ├── ProductTest.java
│               ├── CartTest.java
│               ├── AccountTest.java
│               ├── CheckoutTest.java
│               └── FilterTest.java
└── [test-output/]                             # Generated test reports

```

## Key Technologies

- **Selenium WebDriver**: 4.15.0 - Web automation
- **TestNG**: 7.8.1 - Test framework
- **Maven**: Build tool
- **Log4j2**: 2.21.1 - Logging framework
- **WebDriverManager**: 5.6.3 - Automatic driver management
- **ExtentReports**: 5.1.1 - Test reporting

## Installation & Setup

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- Chrome/Firefox/Edge browser

### Step 1: Clone/Download the Project
```bash
git clone <repository-url>
cd amazon-portal-automation
```

### Step 2: Install Dependencies
```bash
mvn clean install
```

This will download all dependencies defined in `pom.xml`.

### Step 3: Verify Installation
```bash
mvn --version
java -version
```

## Configuration

### Update config.properties
Edit `src/main/resources/config.properties` to customize test execution:

```properties
# Browser Configuration
browser.name=chrome              # Options: chrome, firefox, edge
browser.headless=false            # Set to true for headless mode
browser.windowSize=1920x1080      # Browser window size
browser.implicit.timeout=10       # Implicit wait in seconds
browser.explicit.timeout=20       # Explicit wait in seconds

# Application URLs
base.url=https://www.amazon.com
environment=qa                    # Environment (qa, test, prod)

# Screenshots
screenshot.on.failure=true
screenshot.path=test-output/screenshots/

# Reports
report.path=test-output/reports/
```

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=LoginTest
```

### Run Multiple Test Classes
```bash
mvn test -Dtest=LoginTest,SearchTest,ProductTest
```

### Run Tests in Parallel
Update `testng.xml`:
```xml
<suite name="Suite" parallel="methods" thread-count="4">
```

### Run with Specific Browser
```bash
mvn test -Dbrowser=firefox
```

### Run in Headless Mode
Update `config.properties`:
```properties
browser.headless=true
```

## Test Classes Overview

### 1. **LoginTest**
- Navigate to home page
- Verify sign-in link
- URL verification
- Test data management

### 2. **SearchTest**
- Search for products
- Verify search results
- Get product count
- Get product titles
- Click product by index

### 3. **ProductTest**
- Get product title, price, rating
- Check stock status
- Verify add-to-cart availability
- Add product to cart
- Scroll to reviews

### 4. **CartTest**
- Add product to cart
- Get cart subtotal
- Get product prices
- Remove items
- Update quantity
- Get cart total

### 5. **AccountTest**
- Access account menu
- Navigate to orders
- Verify page URLs and titles

### 6. **CheckoutTest**
- Proceed to checkout
- Verify subtotal calculation
- Verify cart count
- Add multiple items

### 7. **FilterTest**
- Apply price filters
- Verify search result count
- Sort results
- Verify product titles

## Page Object Model (POM)

### BasePage Class
Contains common methods for all page objects:
- `waitForElementToBeVisible()`
- `waitForElementToBeClickable()`
- `click()`, `type()`, `getText()`
- `selectDropdownByVisibleText()`
- Navigation methods

### Page Objects
- **AmazonHomePage**: Home page interactions
- **AmazonSearchResultsPage**: Search results handling
- **AmazonProductDetailsPage**: Product page interactions
- **AmazonCartPage**: Shopping cart operations

## Utilities

### ScreenshotUtil
```java
ScreenshotUtil.takeScreenshot(driver, "testName");
```

### TestDataUtil
```java
TestDataUtil.addTestData("key", "value");
String value = TestDataUtil.getTestDataAsString("key");
Map<String, String> data = TestDataUtil.getProductTestData("laptop");
```

### AssertionUtil
```java
AssertionUtil.assertEquals(actual, expected, "message");
AssertionUtil.assertTrue(condition, "message");
AssertionUtil.assertStringContains(string, substring, "message");
```

### WaitUtil
```java
WaitUtil.waitForElementVisible(driver, locator, timeoutSeconds);
WaitUtil.waitForElementClickable(driver, locator, timeoutSeconds);
WaitUtil.waitForPageTitle(driver, title, timeoutSeconds);
```

## Logging

### Log Levels
- **INFO**: General information
- **WARN**: Warning messages
- **ERROR**: Error messages
- **DEBUG**: Debug information

### View Logs
- Console: Real-time logs
- File: `logs/automation.log`
- Rolling files: `logs/automation-YYYY-MM-DD-*.log.gz`

## Test Reports

Test reports are generated in:
```
test-output/reports/
test-output/screenshots/
```

## Best Practices

1. **Always use waits** - Use explicit waits instead of Thread.sleep()
2. **Page Object Model** - Keep UI elements and test logic separate
3. **DRY Principle** - Reuse common methods from BasePage
4. **Meaningful Assertions** - Use clear assertion messages
5. **Logging** - Utilize logger for debugging
6. **Data Management** - Use TestDataUtil for test data
7. **Error Handling** - Implement proper exception handling
8. **Screenshots** - Capture screenshots on failure

## Troubleshooting

### WebDriver Issues
```bash
# Clear driver cache
mvn clean

# Update WebDriverManager
mvn dependency:resolve
```

### Test Failures
1. Check logs: `logs/automation.log`
2. Review screenshots: `test-output/screenshots/`
3. Verify element locators
4. Check element visibility/clickability waits

### Headless Mode Issues
```properties
browser.headless=true
```

## Continuous Integration

### Jenkins Integration
```groovy
stage('Test') {
    steps {
        sh 'mvn clean test'
    }
}
```

### GitHub Actions
```yaml
- name: Run Tests
  run: mvn clean test
```

## Maven Commands Reference

```bash
mvn clean                     # Clean project
mvn compile                   # Compile code
mvn test                      # Run tests
mvn test -X                   # Run with debug info
mvn dependency:tree           # Show dependencies
mvn dependency:resolve        # Resolve dependencies
mvn package                   # Create JAR
mvn install                   # Install to local repository
```

## Adding New Tests

1. Create test class in `src/test/java/com/automation/tests/`
2. Extend `BaseTest`
3. Use page objects from `pages` package
4. Add `@Test` annotation with priority
5. Use logging and assertions

### Example Test
```java
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;

public class NewTest extends BaseTest {
    
    @Test(priority = 1, description = "Test description")
    public void testMethod() {
        logger.info("Test started");
        AmazonHomePage homePage = new AmazonHomePage(driver);
        // Test implementation
        logger.info("Test completed");
    }
}
```

## Adding New Page Objects

1. Create class in `src/main/java/com/automation/pages/`
2. Extend `BasePage`
3. Define locators as private By variables
4. Implement methods using BasePage methods

### Example Page Object
```java
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewPage extends BasePage {
    
    private By element1 = By.id("element1");
    
    public NewPage(WebDriver driver) {
        super(driver);
    }
    
    public void clickElement() {
        click(element1);
    }
}
```

## Execution Environment

The framework works with:
- Windows, Mac, Linux
- Chrome, Firefox, Edge browsers
- Headless and GUI modes
- Local and remote execution

## Support

For issues and questions:
1. Check logs: `logs/automation.log`
2. Review test reports: `test-output/reports/`
3. Verify configuration in `config.properties`
4. Check element locators in page objects

## License

© 2024 Amazon Portal Automation Framework

## Author

Created: 2024
Version: 1.0.0

---

**Happy Testing! 🚀**


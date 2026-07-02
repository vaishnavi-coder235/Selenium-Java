# Quick Start Guide

## Get Started in 5 Minutes ⚡

### Prerequisite: Have Java 11+ and Maven installed
```powershell
java -version
mvn -version
```

### Step 1: Navigate to Project
```powershell
cd C:\Users\VJamge\selenium-java
```

### Step 2: Install Dependencies
```powershell
mvn clean install
```

### Step 3: Run Tests
```powershell
# Run all tests
mvn test

# View results
explorer test-output\reports\
explorer test-output\screenshots\
```

---

## Common Commands

```powershell
# Run all tests
mvn clean test

# Run specific test
mvn test -Dtest=LoginTest

# Run headless (CI/CD)
mvn test -Dbrowser=chrome -Dheadless=true

# Run with Firefox
mvn test -Dbrowser=firefox

# Run specific test methods
mvn test -Dtest=LoginTest#testNavigateToHomePage

# Skip tests
mvn clean install -DskipTests

# Show dependencies
mvn dependency:tree

# Run with debug info
mvn test -X
```

---

## Project Structure

```
C:\Users\VJamge\selenium-java\
├── pom.xml                              # Maven config
├── testng.xml                           # Test config
├── README.md                            # Full documentation
├── SETUP.md                             # Setup guide
├── src/main/java/com/automation/
│   ├── base/                           # Base classes
│   ├── core/                           # WebDriver & Config
│   ├── pages/                          # Page Objects
│   └── utils/                          # Utilities
├── src/test/java/com/automation/tests/  # Test Classes
├── src/main/resources/
│   ├── config.properties               # Configuration
│   └── log4j2.xml                      # Logging setup
└── test-output/                        # Reports & Screenshots
```

---

## Page Objects Available

- **AmazonHomePage**: Search, navigation
- **AmazonSearchResultsPage**: Results filtering, product selection
- **AmazonProductDetailsPage**: Product info, add to cart
- **AmazonCartPage**: Cart management

---

## Test Classes

| Test | Purpose | Tests Count |
|------|---------|------------|
| LoginTest | Home page & data mgmt | 5 |
| SearchTest | Product search | 6 |
| ProductTest | Product details | 7 |
| CartTest | Shopping cart | 6 |
| AccountTest | Account features | 4 |
| CheckoutTest | Checkout flow | 4 |
| FilterTest | Search filters | 6 |

**Total: 38 test cases**

---

## Key Features

✅ Page Object Model (POM)  
✅ TestNG Framework  
✅ Selenium WebDriver 4  
✅ Comprehensive Logging  
✅ Screenshot on Failure  
✅ Configuration Management  
✅ Custom Assertions & Waits  
✅ Test Data Management  
✅ Parallel Execution  
✅ Headless Mode Support  

---

## Configuration (Optional)

Edit `src/main/resources/config.properties`:

```properties
browser.name=chrome                    # Browser: chrome, firefox, edge
browser.headless=false                 # Change for CI/CD
browser.implicit.timeout=10            # Implicit wait (seconds)
browser.explicit.timeout=20            # Explicit wait (seconds)
base.url=https://www.amazon.com       # Target URL
screenshot.on.failure=true             # Screenshot on fail
```

---

## Troubleshooting

### Tests Not Running?
```powershell
# Reinstall dependencies
mvn clean install -U

# Check Java version (need 11+)
java -version
```

### Driver Issues?
```powershell
# WebDriverManager auto-downloads drivers
# If issues: clear cache and reinstall
mvn clean install -U
```

### Slow Tests?
```powershell
# Run in headless mode (faster)
mvn test -Dheadless=true

# Reduce parallel execution
# Edit testng.xml: thread-count="2"
```

### Element Not Found?
1. Check browser compatibility
2. Increase wait times in config.properties
3. Verify element locators in page objects
4. Review logs: `logs/automation.log`
5. Check screenshots: `test-output/screenshots/`

---

## View Reports

```powershell
# Open test reports
explorer test-output\reports\

# View logs
type logs\automation.log

# View screenshots
explorer test-output\screenshots\
```

---

## IDE Integration

### IntelliJ IDEA
1. File → Open → Select project
2. Right-click test file → Run
3. Or: Run → Edit Configurations → Add TestNG

### Eclipse
1. Import → Existing Maven Projects
2. Right-click test → Run As → TestNG Test

### VS Code
1. Install "Extension Pack for Java"
2. Open Test Explorer
3. Click "Run Test"

---

## Writing New Tests

### Create Test Class
```java
package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.AmazonHomePage;
import org.testng.annotations.Test;

public class MyTest extends BaseTest {
    
    @Test(priority = 1, description = "My test")
    public void testSomething() {
        logger.info("Test started");
        AmazonHomePage home = new AmazonHomePage(driver);
        // Add test logic
        logger.info("Test passed");
    }
}
```

### Run New Test
```powershell
mvn test -Dtest=MyTest
```

---

## Adding New Page Object

```java
package com.automation.pages;

import com.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewPage extends BasePage {
    
    private By element = By.id("elementId");
    
    public NewPage(WebDriver driver) {
        super(driver);
    }
    
    public void interact() {
        click(element);
    }
}
```

---

## Utilities Available

### ScreenshotUtil
```java
ScreenshotUtil.takeScreenshot(driver, "testName");
```

### TestDataUtil
```java
TestDataUtil.addTestData("key", "value");
String value = TestDataUtil.getTestDataAsString("key");
```

### AssertionUtil
```java
AssertionUtil.assertTrue(condition, "message");
AssertionUtil.assertEquals(actual, expected, "message");
```

### WaitUtil
```java
WaitUtil.waitForElementVisible(driver, locator, 10);
WaitUtil.waitForPageTitle(driver, "title", 5);
```

---

## CI/CD Setup

### GitHub Actions
```yaml
name: Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: 11
      - run: mvn clean test
```

### Jenkins
```groovy
stage('Test') {
    steps {
        sh 'mvn clean test'
    }
}
```

---

## Next Steps

1. ✅ Run: `mvn clean test`
2. ✅ View reports
3. ✅ Add new tests
4. ✅ Create page objects
5. ✅ Integrate with CI/CD

---

## Support

📖 Full documentation: `README.md`  
⚙️ Setup guide: `SETUP.md`  
📋 Logs: `logs/automation.log`  
🖼️ Screenshots: `test-output/screenshots/`  
📊 Reports: `test-output/reports/`  

---

**Ready to automate? Run: `mvn clean test` 🚀**


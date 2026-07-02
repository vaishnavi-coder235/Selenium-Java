# Architecture & Design Documentation

## Framework Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                    TEST EXECUTION LAYER                         │
│                  (Test Classes - src/test/java)                 │
├─────────────────────────────────────────────────────────────────┤
│  LoginTest  │ SearchTest │ ProductTest │ CartTest │ AccountTest │
│  (5 tests)  │ (6 tests)  │  (7 tests)  │(6 tests)│  (4 tests)  │
│             │            │             │         │             │
│ CheckoutTest │ FilterTest │                                    │
│  (4 tests)   │ (6 tests)  │                                    │
└─────────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────────┐
│               PAGE OBJECT LAYER (POM)                           │
│            (Page Objects - src/main/java/pages)                │
├─────────────────────────────────────────────────────────────────┤
│  AmazonHomePage  │ AmazonSearchResultsPage │ AmazonProductPage │
│  - searchProduct │ - getProductCount      │ - getPrice        │
│  - clickCart     │ - clickFirstProduct    │ - addToCart       │
│  - clickSignIn   │ - getAllProductTitles  │ - isInStock       │
│                  │ - applyPriceFilter     │ - scrollToReviews │
│                                                                   │
│  AmazonCartPage                                                 │
│  - getCartItemCount    - removeItemByIndex                     │
│  - updateQuantity      - proceedToCheckout                     │
│  - getSubtotal         - clearCart                             │
└─────────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────────┐
│              BASE PAGE & TEST LAYER                             │
│         (Base Classes - src/main/java/base)                    │
├─────────────────────────────────────────────────────────────────┤
│  BasePage                                  │  BaseTest         │
│  ┌─────────────────────────────────────┐ │ ┌────────────────┐│
│  │ - waitForElementVisible()           │ │ │ - setUp()      ││
│  │ - waitForElementClickable()         │ │ │ - tearDown()   ││
│  │ - click()                           │ │ │ - driver       ││
│  │ - type()                            │ │ │ - logger       ││
│  │ - getText()                         │ │ │ - baseURL      ││
│  │ - selectDropdown()                  │ │ │                ││
│  │ - isElementDisplayed()              │ │ └────────────────┘│
│  │ - getPageTitle()                    │ │                    │
│  │ - getCurrentURL()                   │ │                    │
│  │ - waitForPageToLoad()               │ │                    │
│  └─────────────────────────────────────┘ │                    │
│                                             │                    │
└─────────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────────┐
│           FRAMEWORK CORE LAYER                                  │
│        (Core Classes - src/main/java/core)                     │
├─────────────────────────────────────────────────────────────────┤
│  WebDriverFactory                   │  ConfigurationManager    │
│  ┌─────────────────────────────────┐ │ ┌─────────────────────┐│
│  │ - createDriver()                │ │ │ - getProperty()     ││
│  │  ├─ createChromeDriver()        │ │ │ - getBrowserName()  ││
│  │  ├─ createFirefoxDriver()       │ │ │ - getBaseUrl()      ││
│  │  └─ createEdgeDriver()          │ │ │ - getTimeout()      ││
│  │ - quitDriver()                  │ │ │ - getEnvironment()  ││
│  │ - configureOptions()            │ │ │ - getHeadless()     ││
│  └─────────────────────────────────┘ │ │ - getScreenshotPath()│
│                                        │ │ - getReportPath()   ││
│                                        │ └─────────────────────┘│
└─────────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────────┐
│              UTILITIES LAYER                                    │
│       (Utilities - src/main/java/utils)                        │
├─────────────────────────────────────────────────────────────────┤
│ ScreenshotUtil      │ TestDataUtil          │ AssertionUtil    │
│ - takeScreenshot()  │ - addTestData()       │ - assertEquals() │
│                     │ - getTestData()       │ - assertTrue()   │
│                     │ - clearTestData()     │ - assertFalse()  │
│                     │ - getProductData()    │ - assertNull()   │
│                     │                       │ - softAssert()   │
│                                                                   │
│ WaitUtil                                                        │
│ - waitForElementVisible()      - waitForURLContains()         │
│ - waitForElementClickable()    - staticWait()                 │
│ - waitForElementPresence()     - waitForPageTitle()           │
│ - waitForElementInvisibility()                                │
└─────────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────────┐
│             EXTERNAL DEPENDENCIES                               │
├─────────────────────────────────────────────────────────────────┤
│  Selenium 4.15.0  │ TestNG 7.8.1  │ Log4j2 2.21.1             │
│  WebDriver        │ Test Framework │ Logging Framework         │
│                                                                   │
│  WebDriverManager 5.6.3   │  ExtentReports 5.1.1                │
│  Auto Driver Management   │  Test Reporting                     │
└─────────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────────┐
│                  SELENIUM WEBDRIVER                             │
│              (Browser Automation)                               │
├─────────────────────────────────────────────────────────────────┤
│  Chrome     │  Firefox      │  Edge        │  Headless         │
│  (Local)    │  (Local)      │  (Local)     │  (CI/CD)          ���
└─────────────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────────────┐
│            TARGET APPLICATION                                  │
│         (Amazon Portal / Website)                              │
├──────────────────���──────────────────────────────────────────────┤
│  https://www.amazon.com                                        │
└─────────────────────────────────────────────────────────────────┘
```

---

## Test Execution Flow

```
START
  ↓
[Read Configuration]
  ├─ Browser Type
  ├─ URL
  ├─ Timeouts
  └─ Environment
  ↓
[TestNG -> Listener.onStart()]
  ├─ Log suite start
  └─ Display metadata
  ↓
[For Each Test Class]
  ├─ BaseTest.setUp()
  │  ├─ Create WebDriver (WebDriverFactory)
  │  ├─ Load Configuration (ConfigurationManager)
  │  ├─ Navigate to URL
  │  └─ Set Implicit Timeouts
  ↓
  ├─ Execute Test Method
  │  ├─ Create Page Objects
  │  ├─ Interact with Elements
  │  │  ├─ Click (BasePage.click)
  │  │  ├─ Type (BasePage.type)
  │  │  ├─ Wait (WaitUtil)
  │  │  └─ Assert (AssertionUtil)
  │  ├─ Verify Results
  │  └─ Log Actions (Log4j2)
  ↓
  ├─ Listener.onTestSuccess() OR onTestFailure()
  │  ├─ If Failed: ScreenshotUtil.takeScreenshot()
  │  ├─ Log results
  │  └─ Cleanup TestDataUtil
  ↓
  ├─ BaseTest.tearDown()
  │  ├─ Take Screenshot (if configured)
  │  ├─ Close WebDriver
  │  └─ Log cleanup
  ↓
[TestNG -> Listener.onFinish()]
  ├─ Log suite completion
  ├─ Success count
  ├─ Failure count
  └��� Skip count
  ↓
[Generate Reports]
  ├─ TestNG HTML Report
  ├─ Screenshots
  └─ Logs
  ↓
END
```

---

## Data Flow Diagram

```
┌─────────────────────────────────────────────────────────────────��┐
│                    TEST DATA SOURCES                            │
├──────────────────────────────────────────────────────────────────┤
│  config.properties  │  Test Method Parameters  │  TestDataUtil  │
│  ├─ Browser Type   │  @Parameters annotation  │  ├─ Hardcoded │
│  ├─ Base URL       │  from testng.xml         │  └─ Templates │
│  └─ Timeouts       │                          │                 │
└──────────────────────────────────────────────────────────────────┘
              ↓                      ↓                    ↓
         [Config Read]          [Parameter Read]   [Data Loaded]
              ↓                      ↓                    ↓
┌──────────────────────────────────────────────────────────────────┐
│                  CONFIGURATION MANAGER                          │
│  - getProperty()                                               │
│  - getBrowserName()                                            │
│  - getBaseUrl()                                                │
│  - getTimeout()                                                │
└──────────────────────────────────────────────────────────────────┘
              ↓
┌──────────────────────────────────────────────────────────────────┐
│                  WEBDRIVER FACTORY                              │
│  - Creates appropriate WebDriver                               │
│  - Configures browser options                                  │
│  - Returns WebDriver instance                                  │
└──────────────────────────────────────────────────────────────────┘
              ↓
┌──────────────────────────────────────────────────────────────────┐
│                    TEST EXECUTION                               │
│  - Page Objects interact with browser                          │
│  - Elements located and interacted                             │
│  - Data compared with assertions                               │
│  - Results logged                                              │
└──────────────────────────────────────────────────────────────────┘
              ↓
┌──────────────────────────────────────────────────────────────────┐
│                    RESULT HANDLING                              │
│  ├─ Success → Log, continue                                    │
│  ├─ Failure → Screenshot, log error, continue                 │
│  └─ Skip → Log skip reason, continue                          │
└──────────────────────────────────────────────────────────────────┘
              ↓
┌──────────────────────────────────────────────────────────────────┐
│                    REPORT GENERATION                            │
│  ├─ Test Results (PASS/FAIL/SKIP)                             │
│  ├─ Execution Logs (logs/)                                    │
│  ├─ Screenshots (test-output/screenshots/)                    │
│  └─ HTML Reports (test-output/reports/)                       │
└──────────────────────────────────────────────────────────────────┘
```

---

## Class Hierarchy

```
java.lang.Object
│
├── BaseTest (Base Class for ALL Tests)
│   ├── LoginTest
│   ├── SearchTest
│   ├── ProductTest
│   ├── CartTest
│   ├── AccountTest
│   ├── CheckoutTest
│   └── FilterTest
│
├── BasePage (Base Class for ALL Page Objects)
│   ├── AmazonHomePage
│   ├── AmazonSearchResultsPage
│   ├── AmazonProductDetailsPage
│   └── AmazonCartPage
│
└── Utility Classes (Static/Singleton)
    ├── WebDriverFactory (Factory Pattern)
    ├── ConfigurationManager (Singleton Pattern)
    ├── ScreenshotUtil (Utility Pattern)
    ├── TestDataUtil (Utility Pattern)
    ├── AssertionUtil (Utility Pattern)
    └── WaitUtil (Utility Pattern)
```

---

## Dependency Injection Flow

```
┌─────────────────────────────────────────────┐
│  Test Class Execution                       │
│  @BeforeClass → setUp()                    │
└─────────────────────────────────────────────┘
           ↓
┌─────────────────────────────────────────────┐
│  WebDriverFactory.createDriver()            │
│  Returns: WebDriver instance                │
└─────────────────────────────────────────────┘
           ↓ (Injected)
┌─────────────────────────────────────────────┐
│  BaseTest (driver stored)                   │
└─────────────────────────────────────────────┘
           ↓ (Passed to)
┌─────────────────────────────────────────────┐
│  Page Object Creation                       │
│  new AmazonHomePage(driver)                │
│  → super(driver) → PageFactory.init()       │
└─────────────────────────────────────────────┘
           ↓ (Elements initialized)
┌─────────────────────────────────────────────┐
│  Page Object Ready for Use                  │
│  All @FindBy elements initialized           │
└─────────────────────────────────────────────┘
```

---

## Configuration Hierarchy

```
System Properties (Highest)
          ↑
        Maven Props
          ↑
Environment Variables
          ↑
    config.properties (Lowest)

Resolution Order:
1. Check System Property
2. Check Maven Parameter
3. Check Environment Variable
4. Load from config.properties
5. Use Default Value
```

---

## Error Handling Strategy

```
Test Execution
       ↓
   Exception?
       ↓
   ┌──────────────────┐
   │   YES            │   NO
   ↓                  ↓
Take Screenshot    Assert Pass
   ↓                  ↓
Log Error          Log Success
   ↓                  ↓
Mark FAIL          Mark PASS
   ↓                  ↓
Cleanup            Cleanup
   ↓                  ↓
Report             Report
```

---

## Logging Architecture

```
Log4j2 Configuration
       ↓
   ┌────────────────────────────┐
   │    Appenders               │
   ├────────────────────────────┤
   │ 1. Console                 │
   │    └─ Real-time display   │
   │                            │
   │ 2. File                    │
   │    └─ logs/automation.log │
   │                            │
   │ 3. Rolling File            │
   │    └─ Automatic rotation   │
   │       when size > 10MB     │
   └────────────────────────────┘
           ↓
     Pattern Layout
       ↓
[TIME] [THREAD] [LEVEL] [CLASS] [MESSAGE]
```

---

## Parallel Execution Model

```
┌─ Suite Configuration
│  ├─ parallel="methods"
│  ├─ thread-count="2"
│  └─ timeout="30000"
│
└─ Test Execution
   ├─ Test Method 1  ─┐
   ├─ Test Method 2  ─┼─→ [Thread Pool]
   ├─ Test Method 3  ─┤    (Max 2 threads)
   ├─ Test Method 4  ─┤
   └─ Test Method 5  ─┘
        
   Sequential Wait Until All Complete
        ↓
   Aggregate Results
        ↓
   Generate Report
```

---

## Page Object Model Implementation

```
┌─────────────────────────────────────────────┐
│  AmazonHomePage extends BasePage            │
├─────────────────────────────────────────────┤
│ Locators (Private)                         │
│ ├─ searchBox = By.id(...)                  │
│ ├─ searchButton = By.id(...)               │
│ └─ cartIcon = By.id(...)                   │
│                                            │
│ Methods (Public)                           │
│ ├─ searchProduct()                         │
│ ├─ clickCart()                             │
│ └─ clickSignIn()                           │
│                                            │
│ Uses BasePage Methods                      │
│ ├─ click()                                 │
│ ├─ type()                                  │
│ ├─ waitForElement...()                     │
│ └─ getText()                               │
└───────────────────────────���─────────────────┘

Usage in Test:
AmazonHomePage home = new AmazonHomePage(driver);
home.searchProduct("laptop");
```

---

## Design Patterns Used

### 1. Page Object Model (POM)
- Encapsulates web elements
- Reduces duplication
- Improves maintainability

### 2. Factory Pattern
- WebDriverFactory creates drivers
- Centralized driver creation
- Easy to add new browsers

### 3. Singleton Pattern
- ConfigurationManager
- Load properties once
- Reuse throughout tests

### 4. Base Class Pattern
- BaseTest for common setup/teardown
- BasePage for common element methods
- Inheritance-based code reuse

### 5. Listener Pattern
- TestListener implements ITestListener
- Listens to test events
- Logs and screenshots on failure

### 6. Utility Pattern
- Static methods in util classes
- No instantiation needed
- Easy access: ClassName.method()

---

## Performance Optimization

```
┌─ Parallel Execution
│  ├─ Multiple threads
│  ├─ Faster completion
│  └─ Increased resource usage
│
├─ Headless Mode
│  ├─ No GUI rendering
│  ├─ Faster execution
│  └─ Suitable for CI/CD
│
├─ WebDriverManager
│  ├─ Auto-caches drivers
│  ├─ No re-download
│  └─ Faster startup
│
└─ SmartWaits
   ├─ Explicit waits
   ├─ No fixed sleeps
   └─ Optimal performance
```

---

## Integration Points

```
┌──────────────────┐
│   Git Version    │
│    Control       │
│   (.gitignore)   │
└──────────────────┘
        ↑
┌──────────────────┐
│    Framework     │
└──────────────────┘
        ↑
┌─────────────────────────────────────┐
│   Build Tool (Maven)                │
│   ├─ pom.xml                        │
│   ├─ Dependency Resolution          │
│   └─ Plugin Execution               │
└─────────────────────────────────────┘
        ↑
┌─────────────────────────────────────┐
│   Test Framework (TestNG)           │
│   ├─ testng.xml                     │
│   ├─ Test Execution                 │
│   └─ Report Generation              │
└─────────────────────────────────────┘
        ↑
┌───────���─────────────────────────────┐
│   CI/CD Pipeline                    │
│   ├─ Jenkins                        │
│   ├─ GitHub Actions                 │
│   └─ GitLab CI                      │
└─────────────────────────────────────┘
```

---

This architecture provides:
✅ Scalability
✅ Maintainability
✅ Reusability
✅ Readability
✅ Professional Quality
✅ Enterprise Standards


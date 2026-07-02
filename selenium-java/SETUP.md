# Setup Guide - Amazon Portal Automation Framework

## Quick Start (5 minutes)

### 1. Prerequisites
- **Java 11+**: [Download](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6+**: [Download](https://maven.apache.org/download.cgi)
- **Git**: [Download](https://git-scm.com/download/win) (optional)

### 2. Verify Installation
```powershell
# Check Java
java -version

# Check Maven
mvn -version
```

### 3. Navigate to Project
```powershell
cd C:\Users\VJamge\selenium-java
```

### 4. Install Dependencies
```powershell
mvn clean install
```

### 5. Run Tests
```powershell
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=LoginTest

# Run in headless mode
mvn test -Dbrowser=chrome
```

---

## Detailed Setup

### Step 1: Java Installation

#### Windows
1. Download JDK from [Oracle](https://www.oracle.com/java/technologies/downloads/)
2. Run installer
3. Accept license and proceed
4. Note installation path (e.g., `C:\Program Files\Java\jdk-11`)
5. Set JAVA_HOME environment variable:
   - Open System Properties → Environment Variables
   - Add new System variable:
     - Name: `JAVA_HOME`
     - Value: `C:\Program Files\Java\jdk-11`
6. Add to PATH: `%JAVA_HOME%\bin`

#### Verify
```powershell
java -version
javac -version
```

### Step 2: Maven Installation

#### Windows
1. Download Maven from [Apache](https://maven.apache.org/download.cgi)
2. Extract to folder (e.g., `C:\tools\maven-3.9.0`)
3. Set MAVEN_HOME environment variable:
   - Name: `MAVEN_HOME`
   - Value: `C:\tools\maven-3.9.0`
4. Add to PATH: `%MAVEN_HOME%\bin`

#### Verify
```powershell
mvn -version
```

### Step 3: Git Installation (Optional)

#### Windows
1. Download from [Git](https://git-scm.com/download/win)
2. Run installer with default settings
3. Verify: `git --version`

### Step 4: IDE Setup (Optional)

#### Option A: IntelliJ IDEA
1. Download from [JetBrains](https://www.jetbrains.com/idea/download/)
2. Install and open
3. File → Open → Select project folder
4. Maven dependencies auto-download

#### Option B: Eclipse
1. Download from [Eclipse](https://www.eclipse.org/downloads/)
2. Install and open
3. Import → Existing Maven Projects
4. Select project folder
5. Finish

#### Option C: VS Code
1. Install VS Code
2. Install extensions:
   - Extension Pack for Java
   - Test Explorer UI
   - Maven for Java
3. Open project folder

---

## Project Setup

### 1. Clone/Download Project
```powershell
# Clone from repository
git clone <repo-url>
cd amazon-portal-automation

# Or download as ZIP and extract
```

### 2. Project Structure Verification
```
C:\Users\VJamge\selenium-java\
├── pom.xml
├── testng.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/com/automation/...
│   │   └── resources/
│   └── test/
│       └── java/com/automation/tests/
└── logs/
```

### 3. Download Dependencies
```powershell
mvn clean install
```

This downloads:
- Selenium WebDriver
- TestNG
- Log4j2
- WebDriverManager
- And other dependencies

### 4. Update Configuration

Edit `src/main/resources/config.properties`:

```properties
# Browser settings
browser.name=chrome                    # or firefox, edge
browser.headless=false                 # Change to true for CI/CD

# Application URL
base.url=https://www.amazon.com

# Timeouts
browser.implicit.timeout=10
browser.explicit.timeout=20

# Logging
log.level=INFO
log.file.path=logs/

# Reports
screenshot.path=test-output/screenshots/
report.path=test-output/reports/
```

---

## Running Tests

### Basic Execution

```powershell
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=LoginTest

# Run specific test method
mvn test -Dtest=LoginTest#testNavigateToHomePage

# Run multiple classes
mvn test -Dtest=LoginTest,SearchTest,ProductTest

# Run tests matching pattern
mvn test -Dtest=*Test
```

### Advanced Execution

```powershell
# Run with different browser
mvn test -Dbrowser=firefox

# Run in headless mode
mvn test -Dheadless=true

# Run with specific environment
mvn test -Denvironment=qa

# Run with debug logging
mvn test -X

# Run with custom timeout
mvn test -Dtimeout=30

# Run skip tests
mvn clean package -DskipTests

# Run only if tests pass
mvn clean test && mvn package
```

### TestNG Configuration

Edit `testng.xml` for test execution strategy:

```xml
<!-- Run sequentially -->
<suite name="Suite" parallel="none">

<!-- Run in parallel by methods -->
<suite name="Suite" parallel="methods" thread-count="4">

<!-- Run in parallel by classes -->
<suite name="Suite" parallel="classes" thread-count="2">

<!-- Run in parallel by suites -->
<suite name="Suite" parallel="suites" thread-count="2">
```

---

## Maven Commands

### Common Commands

```powershell
# Clean previous build
mvn clean

# Compile code
mvn compile

# Run tests
mvn test

# Build package
mvn package

# Install locally
mvn install

# Full lifecycle
mvn clean install

# Skip tests during build
mvn clean install -DskipTests

# Show dependency tree
mvn dependency:tree

# Download sources
mvn dependency:sources

# Check for vulnerabilities
mvn dependency:check
```

### Troubleshooting Maven

```powershell
# Clear Maven cache
mvn clean
rmdir /s .m2\repository

# Update Maven cache
mvn clean install -U

# Check plugin updates
mvn versions:display-plugin-updates

# Validate POM
mvn pom:help
```

---

## Verifying Installation

### 1. Check Java
```powershell
java -version
# Output: java version "11.0.x" or higher

javac -version
# Output: javac version "11.0.x" or higher
```

### 2. Check Maven
```powershell
mvn -version
# Output: Apache Maven 3.6.x or higher

mvn dependency:sources
# Should download sources successfully
```

### 3. Run Sample Test
```powershell
cd C:\Users\VJamge\selenium-java
mvn clean test -Dtest=LoginTest
# Should pass tests
```

### 4. Check Logs
```powershell
# View logs
type logs\automation.log

# View screenshots
dir test-output\screenshots\

# View reports
explorer test-output\reports\
```

---

## Troubleshooting

### Issue: "Java not found"
**Solution:**
1. Verify Java installation: `java -version`
2. Set JAVA_HOME: Control Panel → System Variables
3. Add to PATH: `%JAVA_HOME%\bin`
4. Restart terminal/IDE

### Issue: "Maven command not found"
**Solution:**
1. Verify Maven installation: `mvn -version`
2. Set MAVEN_HOME in System Variables
3. Add `%MAVEN_HOME%\bin` to PATH
4. Restart terminal/IDE

### Issue: "Dependencies not downloading"
**Solution:**
```powershell
# Clear Maven cache
mvn clean

# Delete cache folder
rmdir /s C:\Users\<username>\.m2\repository

# Reinstall dependencies
mvn clean install -U
```

### Issue: "ChromeDriver version mismatch"
**Solution:**
```powershell
# WebDriverManager handles driver automatically
# If issues persist, update dependencies:
mvn clean install -U

# Or download driver manually from:
# https://chromedriver.chromium.org/
```

### Issue: "Tests timing out"
**Solution:**
Edit `config.properties`:
```properties
browser.implicit.timeout=15
browser.explicit.timeout=30
browser.pageload.timeout=45
```

### Issue: "Cannot find element"
**Solution:**
1. Increase wait times in `config.properties`
2. Verify element locators in page objects
3. Check if page loaded completely
4. Review logs and screenshots

---

## Environment Variables (Windows)

### Set Java Path
1. Open System Properties
2. Click "Environment Variables"
3. Under "System variables", click "New"
4. Variable name: `JAVA_HOME`
5. Variable value: `C:\Program Files\Java\jdk-11`

### Set Maven Path
1. Same as above
2. Variable name: `MAVEN_HOME`
3. Variable value: `C:\tools\maven-3.9.0`

### Update PATH
1. Select "Path" variable
2. Click "Edit"
3. Add new entries:
   - `%JAVA_HOME%\bin`
   - `%MAVEN_HOME%\bin`

---

## IDE Specific Setup

### IntelliJ IDEA
1. Open project
2. File → Project Structure
3. Set Project SDK to Java 11+
4. Maven dependencies auto-download
5. Right-click test file → Run

### Eclipse
1. Import as Maven project
2. Project → Properties
3. Set Compiler Compliance to 11
4. Maven → Update Project
5. Right-click test → Run As → TestNG Test

### VS Code
1. Install Java Extension Pack
2. Open Terminal
3. Verify: `mvn -version`
4. Run tests:
   - Open Test Explorer
   - Or: `mvn test` in terminal

---

## Next Steps

1. ✅ Verify installation
2. ✅ Review project structure
3. ✅ Update configuration
4. ✅ Run sample test
5. ✅ Review logs and reports
6. ✅ Study page object pattern
7. ✅ Create new test cases
8. ✅ Integrate with CI/CD

---

## Reference Links

- [Java Documentation](https://docs.oracle.com/en/java/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/)
- [Log4j2 Documentation](https://logging.apache.org/log4j/2.x/)

---

**Installation Complete! 🎉**

Run `mvn test` to start automating!


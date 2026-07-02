# Maven Commands Reference

## Quick Commands

```powershell
# Clean and install all dependencies
mvn clean install

# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=LoginTest

# Run specific test method
mvn test -Dtest=LoginTest#testNavigateToHomePage

# Skip tests
mvn clean install -DskipTests

# View dependencies
mvn dependency:tree
```

---

## Advanced Test Execution

```powershell
# Run multiple test classes
mvn test -Dtest=LoginTest,SearchTest,ProductTest

# Run tests with pattern
mvn test -Dtest=*Test

# Run with custom parameters
mvn test -Dbrowser=firefox -Dheadless=true

# Run with specific environment
mvn test -Denvironment=qa

# Run with debug info
mvn test -X

# Run with verbose output
mvn test -e

# Run tests in parallel
mvn test -Dthreads=4
```

---

## Build Commands

```powershell
# Compile source code
mvn compile

# Compile test code
mvn test-compile

# Package application
mvn package

# Install to local repository
mvn install

# Deploy to remote repository
mvn deploy

# Clean build
mvn clean

# Full clean build
mvn clean install

# Build with sources
mvn clean install -DskipTests source:jar javadoc:jar
```

---

## Dependency Management

```powershell
# Display dependency tree
mvn dependency:tree

# Display dependency tree with specific depth
mvn dependency:tree -DoutputFile=target/dependencies.txt

# List dependencies by module
mvn dependency:tree -Dverbose

# Check for duplicate dependencies
mvn dependency:analyze

# Download dependencies
mvn dependency:resolve

# Download sources
mvn dependency:sources

# Download javadoc
mvn dependency:resolve -Dclassifier=javadoc

# Purge all local dependencies
mvn dependency:purge-local-repository
```

---

## Verification Commands

```powershell
# Validate POM
mvn validate

# Check plugin updates
mvn versions:display-plugin-updates

# Check dependency updates
mvn versions:display-dependency-updates

# Enforce dependency convergence
mvn enforcer:enforce
```

---

## Troubleshooting Commands

```powershell
# Clear Maven cache
mvn clean

# Update all dependencies
mvn clean install -U

# Force dependency resolution
mvn dependency:resolve -Dforce

# Offline mode
mvn install -o

# Check for errors in POM
mvn help:validate

# Display active profile
mvn help:active-profiles

# Display effective POM
mvn help:effective-pom

# Display effective settings
mvn help:effective-settings
```

---

## Logging & Output

```powershell
# Quiet output
mvn clean test -q

# Batch mode
mvn clean test -B

# No transfer progress
mvn clean test -B -ntp

# Fail at end (run all tests)
mvn test --fail-at-end

# Color output
mvn test -l build.log
```

---

## Profile-Based Commands

```powershell
# List available profiles
mvn help:all-profiles

# Run with specific profile
mvn test -Pprofile-name

# Run with multiple profiles
mvn test -Pprofile1,profile2

# Show active profile
mvn help:active-profiles
```

---

## Surefire (Test Runner) Commands

```powershell
# Run only one test
mvn test -Dtest=TestClassName

# Run multiple tests
mvn test -Dtest=TestClass1,TestClass2

# Run test with pattern matching
mvn test -Dtest=Test*

# Exclude tests
mvn test -Dexclude=**/*IntegrationTest.java

# Run with specific thread count
mvn test -Duse.threads=true -DthreadCount=4

# Run tests in parallel
mvn verify -Dparallel=methods -DthreadCount=10

# Rerun failed tests
mvn test -DrunOrder=reverseFailingFirst
```

---

## Project Information

```powershell
# Display active profiles
mvn help:active-profiles

# Display effective POM
mvn help:effective-pom

# Display effective settings
mvn help:effective-settings

# Display goals for plugin
mvn help:describe -Dplugin=org.apache.maven.plugins:maven-compiler-plugin

# Display full plugin info
mvn help:describe -Dplugin=org.apache.maven.plugins:maven-surefire-plugin -Ddetail
```

---

## Common Workflows

### Fresh Build & Test
```powershell
mvn clean install && mvn test
```

### Build without Tests
```powershell
mvn clean install -DskipTests
```

### Run Tests Only
```powershell
mvn test
```

### Run Tests with Reports
```powershell
mvn clean test && mvn surefire-report:report
```

### Continuous Testing
```powershell
mvn test -Dwatch=true
```

### Build & Package
```powershell
mvn clean package
```

### Full Build Cycle
```powershell
mvn clean install verify
```

---

## Performance Tips

```powershell
# Skip unnecessary downloads
mvn install -o

# Increase heap space
mvn -Xmx1024m clean test

# Run offline (skip remote repos)
mvn install -o

# Parallel builds
mvn clean install -T 1C  # 1 thread per core
mvn clean install -T 2   # Fixed 2 threads

# Skip source attachment
mvn clean install -DskipSource=true

# Skip tests for faster build
mvn clean install -DskipTests
```

---

## Debug Mode

```powershell
# Full debug output
mvn -X test

# Show exception stacktrace
mvn -e test

# Debug with breakpoints (requires IDE)
mvnDebug test

# Log all events
mvn test -Dorg.slf4j.simpleLogger.defaultLogLevel=debug
```

---

## CI/CD Commands

```powershell
# Batch mode (no interactivity)
mvn -B clean install

# Non-interactive, non-transitive
mvn -B -ntp clean install

# Fail fast on first error
mvn test --fail-fast

# Fail at end (complete all tests)
mvn test --fail-at-end

# Continue on build failure
mvn test --file-err-resume
```

---

## Examples for This Project

```powershell
# Run all tests
mvn clean test

# Run Login tests only
mvn test -Dtest=LoginTest

# Run Search and Product tests
mvn test -Dtest=SearchTest,ProductTest

# Run all *Test classes
mvn test -Dtest=*Test

# Run specific test method
mvn test -Dtest=LoginTest#testNavigateToHomePage

# Run with Firefox browser
mvn test -Dbrowser=firefox

# Run in headless mode
mvn test -Dheadless=true

# Run with debug logging
mvn test -X

# Run tests in parallel (4 threads)
mvn test -Dthreads=4

# Skip tests during build
mvn clean install -DskipTests

# Check dependencies
mvn dependency:tree

# Update all dependencies
mvn clean install -U
```

---

## Helpful Aliases (Windows PowerShell)

```powershell
# Add to PowerShell profile
# Profile location: $PROFILE

# Alias for common commands
Set-Alias -Name mvnt -Value "mvn test"
Set-Alias -Name mvnci -Value "mvn clean install"
Set-Alias -Name mvnr -Value "mvn clean install -DskipTests"

# Function for test execution
function mvntest { mvn test -Dtest=$args[0] }
```

---

## Useful Maven Plugins

```xml
<!-- In pom.xml -->

<!-- Surefire Plugin (Testing) -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId>
    <version>3.1.2</version>
</plugin>

<!-- Failsafe Plugin (Integration Tests) -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-failsafe-plugin</artifactId>
    <version>3.1.2</version>
</plugin>

<!-- Shade Plugin (Fat JAR) -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.5.0</version>
</plugin>

<!-- Compiler Plugin -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <version>3.11.0</version>
</plugin>

<!-- Source Plugin -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-source-plugin</artifactId>
    <version>3.3.0</version>
</plugin>

<!-- Javadoc Plugin -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-javadoc-plugin</artifactId>
    <version>3.5.0</version>
</plugin>
```

---

## Offline Mode

```powershell
# Download all dependencies first
mvn dependency:go-offline

# Then run offline
mvn clean install -o

# Check if offline mode works
mvn clean verify -o --file-err-resume
```

---

## System Properties

```powershell
# Pass JVM properties
mvn test -Dproperty.name=value

# Set multiple properties
mvn test -Dprop1=value1 -Dprop2=value2

# Set file encoding
mvn test -Dfile.encoding=UTF-8

# Set locale
mvn test -Duser.language=en -Duser.country=US
```

---

## Help Commands

```powershell
# Maven help
mvn help

# Maven version
mvn --version

# Plugin help
mvn help:describe -Dplugin=org.apache.maven.plugins:maven-surefire-plugin

# List goals
mvn surefire:help

# Describe specific goal
mvn help:describe -Dplugin=org.apache.maven.plugins:maven-surefire-plugin -Dmojo=test
```

---

## Quick Reference Table

| Command | Purpose |
|---------|---------|
| `mvn clean` | Remove target directory |
| `mvn compile` | Compile source code |
| `mvn test` | Run unit tests |
| `mvn package` | Package project |
| `mvn install` | Install to local repo |
| `mvn deploy` | Deploy to remote repo |
| `mvn clean install` | Full build cycle |
| `mvn test -Dtest=Class` | Run specific test |
| `mvn -X test` | Debug mode |
| `mvn -o install` | Offline mode |
| `mvn help:describe` | Plugin help |
| `mvn dependency:tree` | Show dependencies |

---

## For This Project

```powershell
# First time setup
cd C:\Users\VJamge\selenium-java
mvn clean install

# Run all tests
mvn test

# Run specific test
mvn test -Dtest=LoginTest

# Generate reports
mvn test && mvn surefire-report:report

# Check dependencies
mvn dependency:tree

# Debug failed test
mvn test -Dtest=LoginTest -X

# Run in CI mode
mvn clean install -B -ntp
```

---

Happy Testing! 🚀


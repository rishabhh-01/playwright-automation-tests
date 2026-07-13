# Playwright Automation Tests

A fresh Playwright + Cucumber BDD test automation framework for browser testing.

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher ✓ (Already installed)
- Gradle 9.6+ ✓ (Already installed)

### Setup

1. Navigate to project directory:
```bash
cd ~/Documents/workspace/playwright-automation-tests
```

2. Initialize Gradle wrapper:
```bash
gradle wrapper --gradle-version=9.6.1
```

3. Install Playwright browsers:
```bash
./gradlew playwrightInstall
```

4. Run tests:
```bash
./gradlew test
```

## 📁 Project Structure

```
playwright-automation-tests/
├── src/
│   ├── main/java/com/paypay/automation/
│   │   ├── core/
│   │   │   ├── PlaywrightManager.java    # Browser management
│   │   │   └── TestContext.java          # Shared test context
│   │   ├── pages/
│   │   │   ├── BasePage.java             # Base page with common methods
│   │   │   ├── GoogleHomePage.java       # Example page object
│   │   │   └── GoogleSearchResultsPage.java
│   │   └── utils/                        # Utility classes
│   └── test/
│       ├── java/com/paypay/automation/
│       │   ├── runners/
│       │   │   └── TestRunner.java       # Main Cucumber runner
│       │   └── steps/
│       │       ├── Hooks.java            # Before/After hooks
│       │       └── GoogleSearchSteps.java # Step definitions
│       └── resources/
│           ├── features/
│           │   └── google_search.feature # Cucumber feature files
│           ├── config/
│           │   └── test.properties       # Test configuration
│           └── logback-test.xml          # Logging configuration
├── build.gradle                          # Gradle build file
├── settings.gradle                       # Gradle settings
└── .gitignore                            # Git ignore rules
```

## 🧪 Running Tests

### Run all tests
```bash
./gradlew test
```

### Run with specific browser
```bash
./gradlew test -Dbrowser=chromium  # Default
./gradlew test -Dbrowser=firefox
./gradlew test -Dbrowser=webkit
```

### Run in headed mode (see browser)
```bash
./gradlew test -Dheadless=false
```

### Run tests with specific tags
```bash
# Run only smoke tests
./gradlew smokeTest

# Run only regression tests
./gradlew regressionTest

# Custom tag filter
./gradlew test -Dcucumber.filter.tags="@search and not @ignore"
```

### Run specific feature file
```bash
./gradlew test -Dcucumber.features="src/test/resources/features/google_search.feature"
```

## 📊 Test Reports

After running tests, view reports at:

**Cucumber HTML Report:**
```bash
open build/reports/cucumber/cucumber-report.html
```

**JUnit Test Report:**
```bash
open build/reports/tests/test/index.html
```

**Logs:**
```bash
cat build/test.log
```

## 🎯 Key Features

### 1. **Page Object Model (POM)**
Organized page objects with reusable methods:
```java
public class GoogleHomePage extends BasePage {
    public GoogleSearchResultsPage search(String query) {
        fill(SEARCH_INPUT, query);
        pressKey("Enter");
        return new GoogleSearchResultsPage(page);
    }
}
```

### 2. **Cucumber BDD**
Write tests in plain English:
```gherkin
Feature: Google Search
  Scenario: Successful search
    Given I am on Google home page
    When I search for "Playwright Java"
    Then I should see search results
```

### 3. **Automatic Screenshots on Failure**
Screenshots are automatically captured when tests fail and saved to `screenshots/` directory.

### 4. **Thread-Safe Context**
Share data between steps safely:
```java
context.set("searchQuery", "Playwright");
String query = context.get("searchQuery");
```

### 5. **Multiple Browser Support**
Easily switch between Chromium, Firefox, and WebKit.

### 6. **Parallel Execution Ready**
Framework is designed for parallel test execution (uncomment Courgette-JVM in build.gradle).

## 📝 Writing Your First Test

### 1. Create a Feature File
`src/test/resources/features/login.feature`:
```gherkin
@smoke
Feature: User Login
  Scenario: Successful login
    Given I navigate to login page
    When I enter username "testuser" and password "password123"
    And I click login button
    Then I should see the dashboard
```

### 2. Create Step Definitions
`src/test/java/com/paypay/automation/steps/LoginSteps.java`:
```java
@Given("I navigate to login page")
public void i_navigate_to_login_page() {
    loginPage = new LoginPage(PlaywrightManager.getPage());
    loginPage.navigate();
}
```

### 3. Create Page Object
`src/main/java/com/paypay/automation/pages/LoginPage.java`:
```java
public class LoginPage extends BasePage {
    private static final String USERNAME_INPUT = "#username";
    private static final String PASSWORD_INPUT = "#password";
    private static final String LOGIN_BUTTON = "#login-btn";
    
    public void login(String username, String password) {
        fill(USERNAME_INPUT, username);
        fill(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
    }
}
```

## 🔧 Configuration

### Browser Settings
Edit `src/test/resources/config/test.properties`:
```properties
browser=chromium
headless=true
default.timeout=30000
```

### Logging
Edit `src/test/resources/logback-test.xml` to adjust log levels.

## 🛠️ Gradle Tasks

| Task | Description |
|------|-------------|
| `./gradlew playwrightInstall` | Install Playwright browsers |
| `./gradlew test` | Run all tests |
| `./gradlew smokeTest` | Run smoke tests only |
| `./gradlew regressionTest` | Run regression tests only |
| `./gradlew clean` | Clean build directory |
| `./gradlew build` | Build project |
| `./gradlew tasks` | List all available tasks |

## 🐛 Debugging

### Enable Playwright Debug Mode
```bash
export PWDEBUG=1
./gradlew test
```

### Run with Slow Motion
Set in `PlaywrightManager.java`:
```java
.setSlowMo(1000)  // 1 second delay between actions
```

### Enable Video Recording
Set in `PlaywrightManager.java`:
```java
.setRecordVideoDir(java.nio.file.Paths.get("videos/"))
```

## 📚 Resources

- [Playwright Java Documentation](https://playwright.dev/java/)
- [Cucumber Documentation](https://cucumber.io/docs/cucumber/)
- [Playwright API Reference](https://playwright.dev/java/docs/api/class-playwright)

## 🤝 Best Practices

1. **Use Page Objects** - Keep locators and page logic in page classes
2. **One Scenario = One Test** - Keep scenarios focused and independent
3. **Use Tags** - Organize tests with tags (@smoke, @regression, @api)
4. **Meaningful Names** - Use descriptive names for methods and variables
5. **Wait Wisely** - Use explicit waits, avoid Thread.sleep()
6. **Clean Up** - Close browsers in @After hooks
7. **Assertions** - Use clear assertion messages

## 📋 Example Test Run

```bash
$ ./gradlew test -Dheadless=false

> Task :test

GoogleSearchTest > Successful search with results PASSED
GoogleSearchTest > Search for PayPay PASSED
GoogleSearchTest > Search for multiple queries PASSED

BUILD SUCCESSFUL in 45s
```

## 🎨 Customization

### Add More Browsers
In `build.gradle`, install additional browsers:
```bash
./gradlew playwrightInstall -PplaywrightBrowsers=chromium,firefox,webkit
```

### Add Parallel Execution
Uncomment Courgette-JVM dependencies in `build.gradle` and create parallel runners.

### Add API Testing
The framework includes Rest-Assured. Create API step definitions in `steps/` directory.

## 📄 License

This is a test automation framework template. Customize as needed for your project.

---

**Happy Testing! 🚀**

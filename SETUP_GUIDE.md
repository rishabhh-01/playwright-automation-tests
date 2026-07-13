# Fresh Playwright Setup Guide

## ✅ What Was Created

A complete Playwright + Cucumber BDD test automation framework from scratch with:

### Core Framework Components

1. **PlaywrightManager** - Singleton browser management
   - Thread-safe page and context management
   - Support for Chromium, Firefox, and WebKit
   - Automatic screenshot capture
   - Headless/headed mode switching

2. **TestContext** - Shared data between steps
   - Thread-safe context for parallel execution
   - Store and retrieve test data across steps

3. **BasePage** - Reusable page object methods
   - Common actions (click, fill, wait, etc.)
   - Logging for all actions
   - Screenshot capabilities

4. **Hooks** - Test lifecycle management
   - BeforeAll/AfterAll for browser setup/teardown
   - Before/After for scenario-level management
   - Automatic screenshots on failure

### Example Implementation

- **GoogleHomePage** - Example page object
- **GoogleSearchResultsPage** - Example page object
- **GoogleSearchSteps** - Example step definitions
- **google_search.feature** - Example Cucumber scenarios

### Build Configuration

- **build.gradle** - Complete Gradle configuration with:
  - Playwright 1.49.0
  - Cucumber 7.20.1
  - JUnit 5
  - Rest-Assured (for API testing)
  - Custom tasks for smoke and regression tests

## 📂 Project Structure

```
playwright-automation-tests/
├── build.gradle                 ✓ Created
├── settings.gradle              ✓ Created
├── .gitignore                   ✓ Created
├── gradle/wrapper/              ✓ Created (Gradle 9.6.1)
├── README.md                    ✓ Created (Full documentation)
├── SETUP_GUIDE.md              ✓ This file
│
├── src/main/java/com/paypay/automation/
│   ├── core/
│   │   ├── PlaywrightManager.java    ✓ Browser management
│   │   └── TestContext.java          ✓ Shared context
│   ├── pages/
│   │   ├── BasePage.java             ✓ Base page class
│   │   ├── GoogleHomePage.java       ✓ Example page
│   │   └── GoogleSearchResultsPage.java ✓ Example page
│   └── utils/                        (Empty - for your utilities)
│
└── src/test/
    ├── java/com/paypay/automation/
    │   ├── runners/
    │   │   └── TestRunner.java       ✓ Cucumber runner
    │   └── steps/
    │       ├── Hooks.java             ✓ Test hooks
    │       └── GoogleSearchSteps.java ✓ Example steps
    └── resources/
        ├── features/
        │   └── google_search.feature  ✓ Example scenarios
        ├── config/
        │   └── test.properties        ✓ Configuration
        └── logback-test.xml           ✓ Logging config
```

## 🚀 Installation Status

### ✅ Completed
- [x] Project directory created
- [x] All source files created
- [x] build.gradle configured
- [x] Gradle wrapper initialized (9.6.1)
- [x] Playwright browsers installing (in progress)

### ⏳ In Progress
- [ ] Playwright browser installation (running in background)

## 🎯 Next Steps

### 1. Wait for Playwright Installation to Complete
The installation is running in the background. You'll be notified when it completes.

### 2. Verify Installation
```bash
cd ~/Documents/workspace/playwright-automation-tests
ls -la ~/Library/Caches/ms-playwright/
```

### 3. Run Your First Test
```bash
cd ~/Documents/workspace/playwright-automation-tests

# Run in headless mode (default)
./gradlew test

# Run with visible browser
./gradlew test -Dheadless=false

# Run only smoke tests
./gradlew smokeTest
```

### 4. View Test Reports
```bash
# Open Cucumber HTML report
open build/reports/cucumber/cucumber-report.html

# Open JUnit test report
open build/reports/tests/test/index.html

# View logs
cat build/test.log
```

## 📝 Creating Your Own Tests

### Step 1: Create a Feature File

Create `src/test/resources/features/login.feature`:

```gherkin
@smoke
Feature: User Login
  
  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I enter username "testuser"
    And I enter password "Test@123"
    And I click the login button
    Then I should see the dashboard
    And I should see welcome message "Welcome, testuser"
```

### Step 2: Create a Page Object

Create `src/main/java/com/paypay/automation/pages/LoginPage.java`:

```java
package com.paypay.automation.pages;

import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {
    
    // Locators
    private static final String USERNAME_INPUT = "#username";
    private static final String PASSWORD_INPUT = "#password";
    private static final String LOGIN_BUTTON = "button[type='submit']";
    
    public LoginPage(Page page) {
        super(page);
    }
    
    public void navigate() {
        navigateTo("https://your-app.com/login");
    }
    
    public void enterUsername(String username) {
        fill(USERNAME_INPUT, username);
    }
    
    public void enterPassword(String password) {
        fill(PASSWORD_INPUT, password);
    }
    
    public DashboardPage clickLogin() {
        click(LOGIN_BUTTON);
        return new DashboardPage(page);
    }
    
    public DashboardPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }
}
```

### Step 3: Create Step Definitions

Create `src/test/java/com/paypay/automation/steps/LoginSteps.java`:

```java
package com.paypay.automation.steps;

import com.paypay.automation.core.PlaywrightManager;
import com.paypay.automation.core.TestContext;
import com.paypay.automation.pages.LoginPage;
import com.paypay.automation.pages.DashboardPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;

public class LoginSteps {
    
    private final TestContext context;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    
    public LoginSteps(TestContext context) {
        this.context = context;
    }
    
    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage = new LoginPage(PlaywrightManager.getPage());
        loginPage.navigate();
    }
    
    @When("I enter username {string}")
    public void i_enter_username(String username) {
        loginPage.enterUsername(username);
    }
    
    @When("I enter password {string}")
    public void i_enter_password(String password) {
        loginPage.enterPassword(password);
    }
    
    @When("I click the login button")
    public void i_click_the_login_button() {
        dashboardPage = loginPage.clickLogin();
    }
    
    @Then("I should see the dashboard")
    public void i_should_see_the_dashboard() {
        assertTrue(dashboardPage.isDashboardDisplayed());
    }
}
```

### Step 4: Run Your Test

```bash
./gradlew test -Dcucumber.filter.tags="@smoke"
```

## 🔧 Configuration

### Browser Settings

Run with different browsers:
```bash
# Chromium (default)
./gradlew test -Dbrowser=chromium

# Firefox
./gradlew test -Dbrowser=firefox

# WebKit (Safari)
./gradlew test -Dbrowser=webkit
```

### Headless Mode

```bash
# Headless (default) - faster, no UI
./gradlew test -Dheadless=true

# Headed - see the browser
./gradlew test -Dheadless=false
```

### Test Tags

Organize your tests with Cucumber tags:

```gherkin
@smoke @login @priority-high
Scenario: Critical login test
  ...

@regression @api
Scenario: API validation test
  ...
```

Run specific tags:
```bash
# Run smoke tests only
./gradlew test -Dcucumber.filter.tags="@smoke"

# Run all except ignored
./gradlew test -Dcucumber.filter.tags="not @ignore"

# Run smoke AND login tests
./gradlew test -Dcucumber.filter.tags="@smoke and @login"

# Run smoke OR regression tests
./gradlew test -Dcucumber.filter.tags="@smoke or @regression"
```

## 🐛 Debugging

### 1. Enable Playwright Inspector
```bash
export PWDEBUG=1
./gradlew test
```

### 2. Slow Down Execution
Edit `PlaywrightManager.java`:
```java
.setSlowMo(1000)  // 1 second delay
```

### 3. Take Manual Screenshots
In your step definition:
```java
PlaywrightManager.takeScreenshot("my-screenshot");
```

### 4. Enable Video Recording
Edit `PlaywrightManager.java`:
```java
.setRecordVideoDir(java.nio.file.Paths.get("videos/"))
```

### 5. View Detailed Logs
```bash
./gradlew test --info
```

## 📊 Reports

After running tests, reports are generated at:

1. **Cucumber HTML Report**: `build/reports/cucumber/cucumber-report.html`
2. **JUnit Test Report**: `build/reports/tests/test/index.html`
3. **Cucumber JSON**: `build/reports/cucumber/cucumber-report.json`
4. **Test Logs**: `build/test.log`
5. **Screenshots**: `screenshots/` (on failure)

## 🎨 Advanced Features

### Parallel Execution

To enable parallel execution, uncomment in `build.gradle`:
```gradle
testImplementation 'io.github.prashant-ramcharan:courgette-jvm:6.18.1'
testRuntimeOnly 'org.junit.vintage:junit-vintage-engine:5.10.2'
```

Then create a parallel runner.

### API Testing

The framework includes Rest-Assured. Create API step definitions:

```java
@When("I call the user API")
public void i_call_the_user_api() {
    Response response = given()
        .baseUri("https://api.example.com")
        .when()
        .get("/users/1");
    
    context.set("apiResponse", response);
}

@Then("the status code should be {int}")
public void the_status_code_should_be(int expectedStatus) {
    Response response = context.get("apiResponse");
    assertEquals(expectedStatus, response.statusCode());
}
```

### Data Tables in Cucumber

```gherkin
Scenario: Register multiple users
  Given I am on the registration page
  When I register users with the following data:
    | username | email              | password   |
    | user1    | user1@example.com | Pass@123   |
    | user2    | user2@example.com | Pass@456   |
  Then all users should be registered successfully
```

### Scenario Outline (Data-Driven)

```gherkin
Scenario Outline: Login with different credentials
  Given I am on the login page
  When I enter username "<username>" and password "<password>"
  Then I should see "<result>"

  Examples:
    | username  | password  | result            |
    | valid     | valid123  | Dashboard         |
    | invalid   | wrong     | Invalid credentials |
    | empty     |           | Required field    |
```

## 🛠️ Troubleshooting

### Issue: Tests fail with "Browser not found"
**Solution:**
```bash
./gradlew playwrightInstall
```

### Issue: Tests hang or timeout
**Solution:**
- Increase timeout in `test.properties`
- Run in headless mode: `-Dheadless=true`
- Check network connectivity

### Issue: Screenshots not saving
**Solution:**
```bash
mkdir -p screenshots
chmod 755 screenshots
```

### Issue: Gradle daemon issues
**Solution:**
```bash
./gradlew --stop
./gradlew clean build
```

## 📚 Learning Resources

- **This Project's README.md** - Complete reference
- [Playwright Java Docs](https://playwright.dev/java/)
- [Cucumber Documentation](https://cucumber.io/docs/cucumber/)
- [Playwright API Reference](https://playwright.dev/java/docs/api/class-playwright)

## ✅ Verification Checklist

After setup completes:

- [ ] Gradle wrapper works: `./gradlew --version`
- [ ] Playwright installed: `ls ~/Library/Caches/ms-playwright/`
- [ ] Tests run: `./gradlew test -Dheadless=false`
- [ ] Reports generated: Check `build/reports/`
- [ ] Screenshots work: Check `screenshots/` after a failed test

## 🎓 Best Practices

1. **One Page Object = One Page/Component**
2. **Keep Step Definitions Simple** - Complex logic goes in page objects
3. **Use Meaningful Scenario Names** - Clear intent
4. **Tag Your Tests** - Organize by type, priority, feature
5. **Clean Test Data** - Reset state between scenarios
6. **Explicit Waits** - Never use Thread.sleep()
7. **Assertions in Step Definitions** - Not in page objects
8. **Logging** - Log important actions for debugging

## 🚀 You're Ready!

Your fresh Playwright automation framework is set up and ready to use. Start by:

1. Running the example Google search test
2. Creating your own feature file
3. Building page objects for your application
4. Writing step definitions
5. Running and refining your tests

**Happy Testing!** 🎉

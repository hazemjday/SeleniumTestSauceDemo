# Swag Labs E2E Test Suite

End-to-end BDD test suite for [saucedemo.com](https://www.saucedemo.com), covering login, shopping cart, checkout, and logout flows. Built with Java 17, Selenium 4, Cucumber 7, and Allure Reports.

---

## Tech Stack

| Tool | Version |
|------|---------|
| Java | 17 |
| Maven | 3.6+ |
| Selenium | 4.21.0 |
| Cucumber | 7.18.0 |
| JUnit Platform Suite | 1.10.2 |
| Allure Cucumber7 JVM | 2.27.0 |
| AspectJ Weaver | 1.9.21 |

---

## Prerequisites

- **Java 17+** — `java -version`
- **Maven 3.6+** — `mvn -version`
- **Google Chrome** — latest stable
- **ChromeDriver** — managed automatically by Selenium 4
- **Allure CLI** — only needed to run `allure serve` outside Maven ([install guide](https://allurereport.org/docs/install/))

---

## Project Structure

```
selenium-proj/
├── pom.xml
└── src/test/
    ├── resources/
    │   └── cucumber.properties          # Plugin configuration (Allure, HTML, JSON)
    └── java/com/tests/
        ├── runner/
        │   └── CucumberRunner.java      # JUnit Platform Suite entry point
        ├── hooks/
        │   └── Hooks.java               # WebDriver setup and teardown (@Before/@After)
        ├── features/
        │   ├── login.feature
        │   ├── shoppingCart.feature
        │   ├── checkout.feature
        │   └── logout.feature
        ├── steps/
        │   ├── LoginSteps.java
        │   ├── CartSteps.java
        │   ├── CheckoutSteps.java
        │   └── LogoutSteps.java
        ├── pages/                       # Page Object Model classes
        │   ├── LoginPage.java
        │   ├── InventoryPage.java
        │   ├── CartPage.java
        │   ├── CheckoutStepOnePage.java
        │   ├── CheckoutStepTwoPage.java
        │   └── CheckoutCompletePage.java
        └── data/
            └── UserDataProvider.java    # Shared user credentials
```

---

## Test Coverage

### Login (`login.feature`)

| Scenario | Coverage |
|----------|----------|
| Successful login | 5 valid users via Scenario Outline |
| Locked out user | Error message asserted |
| Empty username | Validation message asserted |
| Wrong password | Validation message asserted |

### Shopping Cart (`shoppingCart.feature`)

| Scenario | Coverage |
|----------|----------|
| Cart empty by default | No badge displayed |
| Add multiple items | Badge count verified |
| Remove an item | Badge disappears |
| Cart persists on navigation | Item count on cart page |

### Checkout (`checkout.feature`)

| Scenario | Coverage |
|----------|----------|
| Valid checkout | Order summary displayed |
| Missing first name | Error message asserted |
| Missing last name | Error message asserted |
| Missing zip code | Error message asserted |
| Order totals | Item total, tax (8%), and final total verified |
| Complete order | Confirmation page reached |

### Logout (`logout.feature`)

| Scenario | Coverage |
|----------|----------|
| Logout from inventory | Redirected to login page |
| Session invalidated | Direct URL to inventory redirects to login |

---

## Running the Tests

```bash
# Run all scenarios
mvn clean test

# Run all scenarios and generate Masterthought HTML report
mvn clean verify

# Open Allure report in the browser
mvn allure:serve

# Generate static Allure HTML (target/site/allure-maven-plugin/)
mvn allure:report
```

---

## Reports

After `mvn clean verify`, three reports are produced:

| Report | Location |
|--------|----------|
| Allure (interactive) | `target/allure-results/` — open with `mvn allure:serve` |
| Cucumber HTML | `target/cucumber-reports/cucumber.html` |
| Masterthought HTML | `target/cucumber-html-reports/overview-features.html` |

---

## Design Patterns

**BDD with Gherkin** — test intent is written in plain English in `.feature` files. Step definitions in `steps/` wire each Gherkin step to page actions.

**Page Object Model** — each application page has a dedicated class under `pages/` that exposes semantic methods (`login()`, `clickCheckout()`) and hides all locators and WebDriver calls.

**Cucumber Hooks** — `Hooks.java` manages the ChromeDriver lifecycle with `@Before`/`@After`, replacing JUnit `@BeforeEach`/`@AfterEach` which are not available in Cucumber scenarios.

**Explicit waits** — all page classes use `WebDriverWait` with `ExpectedConditions` to handle dynamic elements and page transitions reliably.

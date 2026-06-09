# Swag Labs E2E Test Suite

End-to-end Selenium test suite for [saucedemo.com](https://www.saucedemo.com), covering the full purchase flow across all six built-in user types. Built with Java 17, JUnit 5, and Allure Reports.

---

## Tech Stack

| Tool | Version |
|------|---------|
| Java | 17 |
| Maven | 3.6+ |
| Selenium | 4.21.0 |
| JUnit Jupiter | 5.11.0 |
| Allure JUnit5 | 2.27.0 |
| AspectJ Weaver | 1.9.21 |

---

## Prerequisites

- **Java 17+** — `java -version`
- **Maven 3.6+** — `mvn -version`
- **Google Chrome** — latest stable
- **ChromeDriver** — Selenium 4 manages this automatically
- **Allure CLI** — only needed for `allure serve` outside Maven ([install guide](https://allurereport.org/docs/install/))

---

## Project Structure

```
selenium-proj/
├── pom.xml
└── src/test/java/com/tests/
    ├── AppTest.java                  # Parameterized test entry point
    ├── base/
    │   └── BaseTest.java             # WebDriver setup and teardown
    ├── data/
    │   └── UserDataProvider.java     # All 6 user credentials + expected outcomes
    ├── pages/                        # Page Object Model classes
    │   ├── LoginPage.java
    │   ├── InventoryPage.java
    │   ├── CartPage.java
    │   ├── CheckoutStepOnePage.java
    │   ├── CheckoutStepTwoPage.java
    │   ├── CheckoutCompletePage.java
    │   └── LogoutPage.java
    └── tests/
        └── E2EFlowTest.java          # Step methods with @Step Allure annotations
```

---

## Test Coverage

The suite runs one parameterized test (`fullE2EFlow`) for each of the six saucedemo users:

| User | Password | Expected |
|------|----------|----------|
| `standard_user` | `secret_sauce` | Full flow passes |
| `locked_out_user` | `secret_sauce` | Blocked at login |
| `problem_user` | `secret_sauce` | Full flow — sort bug detected |
| `performance_glitch_user` | `secret_sauce` | Full flow — slow login |
| `error_user` | `secret_sauce` | Checkout form submit blocked |
| `visual_user` | `secret_sauce` | Full flow — fake prices on checkout |

### E2E Flow Steps

| Step | What is tested |
|------|----------------|
| 1 | Login — success path and locked-out error message |
| 2 | Inventory sort by price low → high (ascending order assertion) |
| 3 | Add 2 cheapest items to cart, verify cart badge = 2 |
| 4 | Cart page — item count and total price match |
| 5 | Checkout form — fill first name, last name, zip and submit |
| 6 | Order summary — item total, 8% tax, and final total |
| 8 | Order confirmation — "Thank you" message, navigate back home, cart empty |
| 9 | Logout via burger menu, verify session cleared |
| 10 | Browser back button blocked after logout (security check) |

---

## Running the Tests

```bash
# Run the full suite (results go to target/allure-results/)
mvn clean test

# Generate a static HTML report in target/site/allure-maven-plugin/
mvn allure:report

# Generate and open a live report in the browser
mvn allure:serve
```

---

## Design Patterns

**Page Object Model** — each page of the application has a dedicated class under `pages/`. Page classes expose only semantic action methods (`login()`, `sortByPriceLowToHigh()`, `clickCheckout()`) and hide all locators and WebDriver calls.

**Parameterized tests** — `@ParameterizedTest` + `@MethodSource` drives a single test method with all six user datasets. Adding a new user requires one line in `UserDataProvider`.

**Allure @Step** — step methods in `E2EFlowTest` are annotated with `@Step`, so each Allure report entry shows the full nested step hierarchy with parameters.

**Explicit waits** — all page classes use `WebDriverWait` with `ExpectedConditions` instead of `Thread.sleep` for locating elements, except for deliberate UI stabilization pauses around slow transitions.

---

## Known Bugs (Detected by the Suite)

These are intentional bugs in saucedemo.com that the tests identify and log without failing hard (to allow the full run to complete):

| User | Bug |
|------|-----|
| `locked_out_user` | Blocked at login — expected, asserted |
| `problem_user` | Price sort may display items out of order |
| `error_user` | Last name field on checkout form is broken; form submit blocked |
| `visual_user` | Checkout summary shows inflated item prices |

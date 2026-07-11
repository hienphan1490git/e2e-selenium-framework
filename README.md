# Selenium E2E Automation Framework

## Overview

This project is an End-to-End (E2E) Automation Testing Framework developed using Java, Selenium WebDriver, TestNG, and Maven.

The framework follows the **Page Object Model (POM)** design pattern and supports:

- Cross-browser execution (Chrome, Firefox, Edge)
- Headless execution
- Retry mechanism for flaky tests
- Screenshot capture on test failure
- Externalized configuration
- JSON test data
- Logging
- Maven command-line execution

The application under test is:

https://www.saucedemo.com/

---

# Technology Stack

| Technology | Version |
|------------|----------|
| Java | 26 |
| Selenium WebDriver | 4.34.0 |
| TestNG | 7.11.0 |
| Maven | Latest |
| WebDriverManager | 6.1.0 |
| Jackson Databind | 2.19.1 |
| Log4j2 | 2.25.1 |
| Commons IO | 2.16.1 |

---

# Project Structure

```
e2e-selenium-framework
│
├── reports
│   └── screenshots
│
├── src
│   ├── main
│   │   ├── java
│   │   │
│   │   ├── config
│   │   ├── constants
│   │   ├── driver
│   │   ├── locators
│   │   ├── models
│   │   ├── pages
│   │   └── utils
│   │
│   └── resources
│
│
├── test
│   ├── java
│   │   ├── base
│   │   ├── listeners
│   │   └── tests
│   │
│   └── resources
│       ├── testdata
│       └── qaConfig.properties
│
├── pom.xml
├── README.md
└── .gitignore
```

---

# Framework Features

### Page Object Model

Each page is implemented as a separate Page Object.

Examples:

- LoginPage
- ProductsPage
- CartPage
- CheckoutPage
- CheckoutCompletedPage

---

### Driver Factory

Supports multiple browsers:

- Chrome
- Firefox
- Edge

Browser can be selected using Maven command line.

---

### Headless Execution

Framework supports running tests without opening the browser UI.

Example:

```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

---

### Test Data

Test data is stored outside the test code.

Location:

```
src/test/resources/testdata
```

JSON is used for:

- Login users
- Customer information
- Checkout data

---

### Configuration

Framework configuration is stored in

```
src/test/resources/qaConfig.properties
```

Example:

```properties
baseUrl=https://www.saucedemo.com/
retry.count=2
```

---

### Retry Failed Tests

Failed tests can be retried automatically.

Retry count is configurable through

```properties
retry.count=2
```

---

### Screenshot on Failure

When a test fails, the framework automatically captures a screenshot.

Location:

```
reports/screenshots
```

---

### Logging

Execution logs are generated using Log4j2.

Important execution steps are logged, for example:

- Open URL
- Login
- Add Product
- Checkout
- Verify Result

---

# Running Tests

## Default (Chrome)

```bash
mvn clean test
```

---

## Chrome

```bash
mvn clean test -Dbrowser=chrome
```

---

## Chrome Headless

```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

---

## Firefox

```bash
mvn clean test -Dbrowser=firefox
```

---

## Firefox Headless

```bash
mvn clean test -Dbrowser=firefox -Dheadless=true
```

---

## Edge

```bash
mvn clean test -Dbrowser=edge
```

---

## Edge Headless

```bash
mvn clean test -Dbrowser=edge -Dheadless=true
```

---

# Test Reports

After execution, Maven generates reports in

```
target/surefire-reports
```

The reports include:

- Passed tests
- Failed tests
- Execution summary
- Stack traces

---

# Browser Support

| Browser | Supported |
|----------|-----------|
| Chrome | Yes |
| Firefox | Yes |
| Edge | Yes |

---

# Design Patterns

This framework uses:

- Page Object Model (POM)
- Factory Pattern (DriverFactory)
- Data-Driven Testing (JSON)
- Listener Pattern (TestNG Listener)

---

# Future Improvements

The following enhancements can be added in future versions:

- Extent Reports
- Allure Reports
- Parallel Execution
- Jenkins Integration
- GitHub Actions
- Docker Execution
- Selenium Grid

---

# Author

Developed by:

**Hien**

Senior QA Engineer

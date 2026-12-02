# Selenium Practice

A Java learning project for practicing browser automation with **Selenium WebDriver** and **TestNG**. Examples range from basic browser interactions to data-driven login checks and a longer shopping workflow.

## What’s inside

- **Browser automation:** Google page checks and form interactions with the Test Automation Practice site.
- **End-to-end workflow:** account creation, adding products to the cart, checkout, and account deletion on Automation Exercise.
- **TestNG examples:** lifecycle annotations, groups, parameters, data providers, assertions, dependencies, invocation counts, expected exceptions, and timeouts.
- **Maven setup:** Selenium and TestNG dependencies, with TestNG suite XML files for running selected examples.

## Tech stack

- Java 26
- Maven
- Selenium Java 4.54.0
- TestNG 7.12.0

## Project layout

```text
src/
├── main/java/learn/             # Standalone Selenium form and shopping workflows
├── main/resources/              # Maven archetype metadata and template files
├── test/java/demo/              # Browser checks, parameterized and data-driven tests
├── test/java/testNGfeatures/    # TestNG feature demonstrations
├── testng.xml                   # Main TestNG example suite
└── parameter_testng.xml         # Suite for the parameterized Google test
pom.xml                          # Maven dependencies and build/test configuration
```

## Prerequisites

- JDK 26 (the Maven compiler release is set to 26)
- Maven
- Chrome or Brave installed
- Internet access for the browser tests, which visit public websites

Some examples set a **Windows-specific Brave executable path** directly in Java. Update the `options.setBinary(...)` value in the relevant files for your machine, or remove that setting to use the default Chrome browser. `DataProviderTest` uses `ChromeDriver` without a custom browser path.

## Run the tests

Clone the project and run a TestNG suite from the repository root:

```bash
git clone https://github.com/Dinesh8778/selenium-practice.git
cd selenium-practice
mvn clean test "-Dsurefire.suiteXmlFiles=src/testng.xml"
```

Run the parameterized Google example separately:

```bash
mvn clean test "-Dsurefire.suiteXmlFiles=src/parameter_testng.xml"
```

The main suite includes examples designed to demonstrate TestNG behavior, including a deliberate assertion mismatch, a failing dependency, and a timeout case. Consequently, a failing suite result can be expected when those demonstrations run. The browser tests also depend on current behavior of the external sites and a working local browser setup.

## Examples at a glance

| Area | Examples |
| --- | --- |
| WebDriver basics | Google title/logo checks; form fields, radio buttons, checkboxes, and dropdowns |
| TestNG fundamentals | Setup/teardown annotations and test groups |
| Data-driven tests | `@DataProvider` login cases for SauceDemo |
| TestNG controls | Parameters, invocation count, dependencies, assertions, expected exceptions, and timeouts |
| End-to-end flow | Registration, shopping cart, checkout, and account cleanup |

## Notes

This is a practice and learning repository. The examples interact with live websites and may need locator, browser, or test-data updates if those sites change. Use only test accounts and non-sensitive data when experimenting.

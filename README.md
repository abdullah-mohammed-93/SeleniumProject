# SeleniumProject

A Java-based Web UI automation testing project for the **[DemoBlaze](https://www.demoblaze.com/)** demo e-commerce website. The project uses Selenium WebDriver and JUnit 5 to automate browser interactions and verify selected website features.

## Project Overview

The automation suite covers the main DemoBlaze user journey and selected interface features:

- User sign-up and login
- Home page navigation and navigation links
- Contact and About Us dialogs
- Home page carousel
- Product categories (Phones, Laptops, and Monitors)
- Cart page and cart item operations
- Place Order dialog and purchase confirmation
- About Us video player controls

This repository is a learning and academic automation project. Tests interact with the DemoBlaze demonstration website only.

## Technologies

| Technology | Usage |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver 4.29.0 | Browser automation |
| JUnit Jupiter 5.11.4 | Test framework and assertions |
| Apache Maven | Dependency and build management |
| Google Chrome | Browser under test |
| Eclipse IDE | Development environment |
| Git and GitHub | Version control and collaboration |

## Project Structure

```text
SeleniumProject/
├── pom.xml
└── src/
    └── test/
        └── java/
            ├── base/
            │   └── BaseTest.java
            ├── pages/
            │   ├── AboutUsPage.java
            │   ├── CartPage.java
            │   ├── HomePage.java
            │   ├── LoginPage.java
            │   └── SignUpPage.java
            └── tests/
                ├── AboutUsPageTest.java
                ├── CartPageTest.java
                ├── HomeTests.java
                └── SignUpTests.java
```

### Package responsibilities

- **base** — shared WebDriver setup and teardown support.
- **pages** — Page Object Model classes. Each page class groups the locators and actions related to a website page or dialog.
- **tests** — JUnit test classes containing automated scenarios and assertions.

## Test Coverage

The current source tree contains the following test classes:

| Test class | Main coverage |
|---|---|
| `HomeTests` | Sign-up, login, navigation, Contact, About Us, carousel, categories, cart navigation, product navigation, and logout |
| `AboutUsPageTest` | About Us dialog, video player, playback, mute, seeking, fullscreen, and closing the dialog |
| `CartPageTest` | Cart table, adding/deleting products, order dialog, empty/partial form validation, and purchase confirmation |
| `SignUpTests` | Opening the sign-up dialog and entering sample credentials |

There are **34 methods annotated with `@Test` in the current source files** (15 in `HomeTests`, 8 in `AboutUsPageTest`, 10 in `CartPageTest`, and 1 in `SignUpTests`). This is a source-code count, not a claim that all 34 tests have passed. In particular, the current `SignUpTests` method enters values but does not yet submit the form or assert an outcome.

## Test Design Techniques

The project requirements call for Equivalence Partitioning (EP) and Boundary Value Analysis (BVA).

- **Equivalence Partitioning (EP)** divides input data into valid and invalid groups and selects representative values from each group.
- **Boundary Value Analysis (BVA)** tests values at, immediately below, and immediately above applicable input limits.

The current repository contains form-validation scenarios for the Place Order form, including empty and partially completed fields. However, a complete, explicit EP/BVA table and verified input limits are not currently documented in the source tree. No unsupported field-length or numeric limits are assumed here. Add the documented partitions, boundaries, representative data, and expected outcomes once they have been confirmed from the application requirements and behavior.

## Implementation Notes

- Page interactions are organized using the Page Object Model.
- JUnit 5 annotations such as `@Test`, `@BeforeEach`, `@AfterEach`, `@BeforeAll`, and `@AfterAll` are used in the current test classes.
- Explicit waits using `WebDriverWait` and Selenium expected conditions are used in the page classes and tests.
- Assertions from JUnit Jupiter verify expected UI states, messages, URLs, and purchase confirmation.
- Some tests currently use `Thread.sleep()` to make browser actions visible during execution.

**Current implementation note:** the repository is still being refined against the course requirements. For example, `HomeTests` currently shares one browser session across ordered tests, while `BaseTest.tearDown()` currently has `driver.quit()` commented out. Some other test classes use fixed delays. These areas should be updated before describing the entire suite as fully independent, repeatable, and compliant with per-test browser cleanup.

## Prerequisites

Install the following before running the tests:

1. Java Development Kit (JDK) 17.
2. Apache Maven.
3. Google Chrome.
4. Eclipse IDE (or another Java IDE with Maven support).

Check the installations:

```bash
java -version
mvn -version
```

## Setup

Clone the repository:

```bash
git clone https://github.com/abdullah-mohammed-93/SeleniumProject.git
cd SeleniumProject
```

Import the project into Eclipse:

1. Select **File → Import**.
2. Choose **Maven → Existing Maven Projects**.
3. Select the cloned `SeleniumProject` folder.
4. Finish the import.
5. Right-click the project and select **Maven → Update Project**.

The Maven dependencies are declared in `pom.xml`. Selenium Manager (included with modern Selenium releases) can manage the browser driver in supported environments; ensure Chrome is installed and the machine can access the required driver downloads.

## Running the Tests

Run the full test suite from the project root:

```bash
mvn clean test
```

Run a specific test class:

```bash
mvn -Dtest=HomeTests test
mvn -Dtest=AboutUsPageTest test
mvn -Dtest=CartPageTest test
mvn -Dtest=SignUpTests test
```

Maven Surefire reports are normally generated under:

```text
target/surefire-reports/
```

Review the generated reports to determine the actual number of passed, failed, and skipped tests. No execution totals are stated in this README because a verified full-suite execution result has not been added to the repository yet.

## GitHub Collaboration

Repository: [abdullah-mohammed-93/SeleniumProject](https://github.com/abdullah-mohammed-93/SeleniumProject)

The default branch currently configured for this repository is `master`.

Branches currently visible in the repository:

- `master`
- `Gedo-Abdullahh`
- `Hazem-Osama`

Merged pull requests currently visible:

- [PR #1 — Hazem osama](https://github.com/abdullah-mohammed-93/SeleniumProject/pull/1), merged into `master`.
- [PR #2 — Gedo](https://github.com/abdullah-mohammed-93/SeleniumProject/pull/2), merged into `master`.

The repository currently shows two feature branches and two merged pull requests. Add the remaining team members, their assigned features, branches, and pull requests here when those details are available; do not infer individual contributions from branch names alone.

### Suggested workflow for contributors

1. Update the local `master` branch.
2. Create a separate feature branch for the assigned feature.
3. Implement and run the related tests.
4. Commit changes with a clear message.
5. Push the feature branch and open a pull request into `master`.
6. Review the pull request and resolve any issues before merging.
7. Update the local `master` branch and run the integrated test suite.

## Current Status and Next Improvements

- [x] Maven project with Java 17 configuration.
- [x] Selenium WebDriver and JUnit Jupiter dependencies.
- [x] Page Object Model classes for the implemented areas.
- [x] Automated tests for home page, About Us, and cart functionality.
- [ ] Complete the EP/BVA documentation using confirmed application rules and limits.
- [ ] Make every test independent and ensure the browser is closed after each test.
- [ ] Replace fixed sleeps with explicit waits wherever possible, retaining a delay only when it is genuinely needed for observing a UI behavior.
- [ ] Complete the sign-up test with submission and assertions.
- [ ] Run the full suite and record verified passed/failed/skipped totals.
- [ ] Add execution screenshots and complete the team contribution details.

## Responsible Testing

This project is intended for the DemoBlaze demo website. Do not use real personal information, real payment details, or production systems. Do not perform load, stress, excessive-loop, or parallel traffic testing.

---

**Repository:** https://github.com/abdullah-mohammed-93/SeleniumProject  
**Website under test:** https://www.demoblaze.com/

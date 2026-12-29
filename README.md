# OrangeHRM Selenium Automation

## Project Overview

This project automates functional testing of the OrangeHRM web application using Java, Selenium WebDriver, TestNG, and Maven.

The project follows the Page Object Model (POM) design pattern to improve code reusability, maintainability, and test organization.

## Technologies Used

- Java 21
- Selenium WebDriver 4.27.0
- TestNG 7.11.0
- Maven
- Eclipse IDE
- Chrome Browser
- Extent Reports 5.1.2
- Git and GitHub

## Project Structure

```text
OrangeHRM_Automation
│
├── src/main/java
│   └── com.orangehrm
│       ├── base
│       │   └── BaseTest.java
│       ├── listeners
│       │   └── TestListener.java
│       ├── pages
│       │   ├── LoginPage.java
│       │   └── DashBoardPage.java
│       └── utilities
│           └── ExtentManager.java
│
├── src/test/java
│   └── com.orangehrm.tests
│       ├── LoginTest.java
│       ├── DashBoardTest.java
│       └── FirstTest.java
│
├── reports
├── screenshots
├── pom.xml
├── testing.xml
└── .gitignore
```

## Test Scenarios

### Login Module
- Verify successful login.
- Verify invalid login credentials.
- Verify login with empty fields.
- Verify username required validation.
- Verify password required validation.
- Verify password masking.
- Verify login button availability.
- Verify forgot password navigation.

### Dashboard Module
- Verify dashboard URL.
- Verify dashboard heading.
- Verify Admin navigation.
- Verify PIM navigation.
- Verify Leave navigation.
- Verify Time navigation.
- Verify User Management navigation.
- Verify Add User functionality and success message.

## Framework Features

- Page Object Model (POM).
- TestNG annotations and assertions.
- Explicit waits for synchronization.
- Reusable browser setup and teardown.
- TestNG XML suite execution.
- Automatic failure screenshot capture.
- Extent HTML execution reports.
- Maven dependency management.

## How to Run the Tests

1. Clone the repository.
2. Import the project into Eclipse as an Existing Maven Project.
3. Update Maven dependencies.
4. Ensure Java 21 and Chrome are installed.
5. Run `testing.xml` as a TestNG Suite.

Alternatively, execute the suite using Maven if TestNG suite execution is configured in the Maven build.

## Test Reports

Extent Reports generates an HTML execution report at:

`reports/OrangeHRMReport.html`

Failure screenshots are saved in the `screenshots` directory.

These generated folders are excluded from Git using `.gitignore`.

## Application Under Test

[OrangeHRM Demo Application](https://opensource-demo.orangehrmlive.com/)

## Author

QA Automation Testing Project


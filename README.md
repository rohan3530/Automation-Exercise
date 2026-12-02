
# Automation Exercise - Selenium Automation Framework

## Project Overview
This project automates the registration and other functional test scenarios of the Automation Exercise website using Selenium WebDriver with Java.

## Tech Stack
- Java
- Selenium WebDriver
- Maven
- TestNG
- Apache POI
- Page Object Model (POM)
- Excel Data-Driven Testing (DDT)

## Framework Design
The project follows the Page Object Model (POM) design pattern to maintain reusable and maintainable test scripts.

## Project Structure

```text
automation_exercise
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.automationexercise
│   │           ├── base
│   │           ├── pages
│   │           └── utils
│   │
│   └── test
│       └── java
│           └── com.automationexercise
│               └── tests
│
├── TestData
│   └── RegistrationData.xlsx
│
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

## Test Data Management
- Test data is maintained in Excel files.
- Apache POI is used to read Excel data.
- TestNG DataProvider is used to execute tests with multiple data sets.

## How to Run the Project

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate to the project:

```bash
cd automation_exercise
```

Execute tests:

```bash
mvn clean test
```

## Reporting
Test execution results are generated using TestNG and Maven Surefire reports.

## Author
Automation Testing Project

Automatic Jenkins Build Trigger Testing

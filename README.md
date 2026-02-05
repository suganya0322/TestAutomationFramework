# TestAutomation Framework

This project is a UI test automation framework using Java, Maven, Selenium WebDriver, and Cucumber BDD. It is designed for maintainability and CI/CD integration (e.g., Jenkins).

## Project Structure
- `src/main/java` - Page Objects and core framework code
- `src/test/java` - Step Definitions, Test Runners
- `src/test/resources` - Cucumber Feature Files

## Prerequisites
- Java 11 or higher
- Maven 3.6+

## Configuration

The framework uses property files to manage environment-specific settings. These can be found in src/test/resources.

### Key Properties:
```
app.url: The base URL of the application under test (e.g., SIT environment).
browser: Defines the target browser (Supported values: chrome, edge).
timeout.seconds: Global explicit/implicit wait configuration.
```

## Setup
1. Clone the repository
2. Run `mvn clean install` to build and execute tests

## Running Tests
```
mvn clear test
```

## CI/CD
- Integrate with Jenkins or other CI tools using the Maven build command above.

## Dependencies
- Selenium WebDriver
- Cucumber Java
- Cucumber JUnit
- WebDriverManager

## Author
- Suganya Balakrishnan

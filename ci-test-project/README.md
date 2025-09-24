# CI Test Project

This is a test project designed to demonstrate CI build failures for testing the DependaFix GitHub App.

## Project Structure

- **Main Classes**: `Calculator.java` and `Service.java` with intentional compilation errors
- **Tests**: `CalculatorTest.java` with test cases
- **CI/CD**: GitHub Actions workflow that will fail due to compilation errors

## Intentional Issues

This project contains several intentional compilation errors to test CI failure detection:

1. **Calculator.java**:
   - Undefined variable in `divide()` method
   - Missing return statement

2. **Service.java**:
   - Call to undefined method `undefinedMethod()`
   - Reference to undefined variable `version`

3. **Tests**:
   - Some tests will fail due to the compilation errors in the main classes

## GitHub Actions Workflow

The `.github/workflows/ci.yml` file defines a CI pipeline that:
- Builds the project with Maven
- Runs tests
- Performs code quality checks
- Uploads build artifacts

## Expected CI Behavior

When this project is built, the CI will fail due to:
- Compilation errors in the main source files
- Test failures caused by the compilation errors
- Code quality check failures

This makes it perfect for testing the DependaFix app's ability to detect and analyze CI build failures.

## Usage

1. Push this project to a GitHub repository
2. Create a pull request with dependency version changes
3. The CI will fail, allowing you to test the DependaFix analysis

## Dependencies

- Java 11
- Maven 3.6+
- JUnit 4.13.2
- Spring Core 5.3.21

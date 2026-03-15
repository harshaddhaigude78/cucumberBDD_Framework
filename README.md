# Hybrid BDD Test Automation Framework for Flipkart

A comprehensive, scalable test automation framework built with Java, Selenium, Cucumber, RestAssured, and TestNG for automating UI and API testing of the Flipkart e-commerce platform.

## 🚀 Features

- **Hybrid Framework**: Combines BDD (Behavior-Driven Development) with Page Object Model
- **UI Automation**: Selenium WebDriver for browser-based testing
- **API Testing**: RestAssured for backend API validation
- **Data-Driven Testing**: Support for Excel and CSV data sources
- **Cross-Browser Testing**: WebDriverManager for automatic driver management
- **CI/CD Ready**: GitHub Actions integration for continuous testing
- **Reporting**: HTML and JSON test reports
- **Scalable Architecture**: Modular design for easy maintenance and extension

## 🛠️ Technology Stack

- **Language**: Java 21
- **Build Tool**: Maven
- **Testing Frameworks**:
  - Cucumber (BDD)
  - TestNG (Test Execution)
  - Selenium WebDriver (UI Automation)
  - RestAssured (API Testing)
- **Data Handling**: Apache POI, CSV
- **Reporting**: Cucumber HTML Reports
- **CI/CD**: GitHub Actions

## 📁 Project Structure

```
cucumberBDD_Framework/
├── .github/
│   └── workflows/
│       └── main.yml                    # GitHub Actions CI/CD pipeline
├── src/
│   ├── main/java/
│   │   └── org/example/
│   │       └── Main.java               # Main class (placeholder)
│   └── test/
│       ├── java/
│       │   ├── Feature/                # Cucumber feature files
│       │   │   ├── api.feature         # API test scenarios
│       │   │   └── sample.feature      # UI test scenarios
│       │   ├── StepDefination/         # Step definition classes
│       │   │   ├── ApiStepDefinitions.java
│       │   │   └── StepDefinationSteps.java
│       │   ├── cucumberOptions/
│       │   │   └── TestNGRunner.java   # TestNG runner configuration
│       │   ├── pageObjectModel/        # Page Object Model classes
│       │   │   ├── basePage.java       # Base page with common methods
│       │   │   ├── homePage.java       # Home page interactions
│       │   │   └── loginPage.java      # Login page interactions
│       │   └── utilities/
│       │       └── ExcelReader.java    # Data reading utilities
│       └── resources/
│           └── testdata/
│               └── loginData.csv       # Test data files
├── target/                             # Build output directory
├── pom.xml                             # Maven configuration
├── README.md                           # Project documentation
└── .gitignore                          # Git ignore rules
```

## 🏗️ Framework Architecture

### Page Object Model (POM)
- **basePage.java**: Contains common WebDriver setup and utility methods
- **loginPage.java**: Handles login page elements and actions
- **homePage.java**: Manages home page and product search/add-to-cart functionality

### BDD with Cucumber
- Feature files define test scenarios in Gherkin syntax
- Step definitions implement the actual test logic
- Supports Scenario Outlines for data-driven testing

### Data-Driven Testing
- CSV and Excel support for test data management
- External data sources for parameterized testing

### API Testing
- RestAssured for HTTP request/response validation
- JSON response parsing and assertions

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- Maven 3.6+
- Git

### Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/cucumberBDD_Framework.git
   cd cucumberBDD_Framework
   ```

2. **Install dependencies**:
   ```bash
   mvn clean install
   ```

3. **Run tests**:
   ```bash
   mvn test
   ```

### Running Specific Test Types

- **Run all tests**:
  ```bash
  mvn test
  ```

- **Run only UI tests**:
  ```bash
  mvn test -Dcucumber.filter.tags="@SmokeTest"
  ```

- **Run only API tests**:
  ```bash
  mvn test -Dcucumber.filter.tags="@APITest"
  ```

## 📊 Test Scenarios

### UI Test Scenarios
1. **Login to Flipkart**: Validates user authentication with multiple data sets
2. **Add Product to Cart**: Tests product search and cart addition functionality

### API Test Scenarios
1. **API Response Validation**: Verifies API endpoints return correct status codes and data

## 🔧 Configuration

### Test Data
- Update `src/test/resources/testdata/loginData.csv` for login credentials
- Modify locators in Page Object classes for UI changes

### Browser Configuration
- WebDriverManager automatically handles browser driver downloads
- Supports Chrome, Firefox, Edge, and Safari

### Test Execution
- Modify `TestNGRunner.java` for different test configurations
- Update `pom.xml` for dependency versions

## 📈 Reporting

### Cucumber Reports
- HTML reports: `target/cucumber-report.html`
- JSON reports: `target/cucumber.json`

### CI/CD Integration
- GitHub Actions workflow automatically runs tests on push/PR
- Test results are uploaded as artifacts

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 Best Practices Implemented

- **Page Object Model**: Separation of test logic from page-specific code
- **Explicit Waits**: Robust element waiting strategies
- **Exception Handling**: Graceful error handling in test methods
- **Modular Design**: Reusable components and utilities
- **Data Separation**: External test data management
- **Version Control**: Git-based source code management

## 🐛 Troubleshooting

### Common Issues

1. **WebDriver Issues**: Ensure WebDriverManager is properly configured
2. **Locator Failures**: Update selectors in Page Object classes for UI changes
3. **Dependency Conflicts**: Check Maven dependency versions
4. **Test Data Issues**: Verify CSV/Excel file formats and paths

### Debug Mode
```bash
mvn test -Dmaven.surefire.debug=true
```

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👤 Author

**Harshad**
- GitHub: [harshaddhaigude78](https://github.com/harshaddhaigude78)
- LinkedIn: [Your LinkedIn Profile](https://linkedin.com/in/your-profile)
- Email: your.email@example.com

## 🙏 Acknowledgments

- Selenium WebDriver
- Cucumber BDD Framework
- RestAssured
- TestNG
- Apache POI
- WebDriverManager

---

⭐ **Star this repo if you find it helpful!**

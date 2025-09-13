# EcommerceAutomation

## How to Run the Project (Step-by-Step)

### 1. Prerequisites
- Java JDK 17 or higher installed
- Maven installed
- Google Chrome browser installed
- ChromeDriver matching your Chrome version (download from https://chromedriver.chromium.org/downloads)
- Place `chromedriver.exe` at `C:\WebDriver\bin\chromedriver.exe`

### 2. Project Structure
```
EcommerceAutomation/
├── pom.xml
├── README.md
├── src/
│   └── test/
│       ├── base/
│       │   └── BaseTest.java
│       ├── pages/
│       │   ├── CartPage.java
│       │   ├── LoginPage.java
│       │   ├── PaymentPage.java
│       │   ├── ProductPage.java
│       │   └── SearchPage.java
│       └── tests/
│           └── AmazonE2ETest.java
```

### 3. Install Dependencies
Open a terminal in the project folder and run:
```
mvn clean install
```

### 4. Run the Tests
Run the following command in the terminal:
```
mvn test
```

### 5. View Test Reports
After running, check the test reports in:
```
target/surefire-reports/
```

### 6. Troubleshooting
- If you see ChromeDriver errors, make sure the version matches your Chrome browser and is placed at `C:\WebDriver\bin\chromedriver.exe`.
- If you see element not found errors, Amazon may have changed their page structure or is blocking automation.
- For more help, check the screenshot at `target/login_page_screenshot.png` after a test run.

---
**For any issues, please provide error details and screenshots for faster support.**

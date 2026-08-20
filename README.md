# 🚀 Selenium Project - Java + TestNG

A complete Selenium WebDriver test automation project using **Java**, **TestNG**, **Maven**, and **Page Object Model (POM)** design pattern.

## 📁 Project Structure

```
selenium-project/
├── pom.xml                              # Maven dependencies & plugins
├── src/
│   ├── main/java/
│   │   ├── pages/
│   │   │   ├── LoginPage.java           # Login page - Page Object
│   │   │   └── SuccessPage.java         # Success page - Page Object
│   │   └── utils/
│   │       ├── ConfigReader.java        # Config properties reader
│   │       ├── DriverManager.java       # WebDriver manager (Thread-safe)
│   │       └── ScreenshotUtil.java      # Screenshot on failure
│   └── test/
│       ├── java/tests/
│       │   ├── BaseTest.java            # Base class (setup/teardown)
│       │   └── LoginTest.java           # Login test cases
│       └── resources/
│           ├── config.properties        # Configuration file
│           └── testng.xml               # TestNG suite file
└── .gitignore
```

## 🛠️ Tech Stack

| Tool               | Purpose                        |
|--------------------|--------------------------------|
| Java 11+           | Programming Language           |
| Selenium 4.21.0    | Browser Automation             |
| TestNG 7.10.2      | Test Framework                 |
| Maven              | Build & Dependency Management  |
| WebDriverManager   | Auto Browser Driver Setup      |
| Extent Reports     | HTML Test Reports              |
| Page Object Model  | Design Pattern                 |

## ⚙️ Prerequisites

- **Java JDK 11+** installed
- **Maven 3.6+** installed
- **Chrome / Firefox / Edge** browser installed

## 🚀 How to Run

### Run all tests:
```bash
mvn clean test
```

### Run specific test class:
```bash
mvn test -Dtest=LoginTest
```

### Run with specific browser:
```bash
mvn test -Dbrowser=firefox
```

## 📝 Test Cases

| # | Test Case                | Description                              |
|---|--------------------------|------------------------------------------|
| 1 | testSuccessfulLogin      | Valid credentials se login hona chahiye   |
| 2 | testSuccessMessage       | Login ke baad success message dikhna chahiye |
| 3 | testInvalidUsername      | Galat username se error aana chahiye      |
| 4 | testInvalidPassword      | Galat password se error aana chahiye      |
| 5 | testEmptyCredentials     | Empty fields se error aana chahiye        |
| 6 | testLogout               | Login ke baad logout hona chahiye         |

## 🔧 Configuration

Edit `src/test/resources/config.properties`:
```properties
browser=chrome
base.url=https://practicetestautomation.com/practice-test-login/
implicit.wait=10
```

## 📸 Screenshots

Failed test cases ke screenshots automatically `screenshots/` folder mein save hote hain.

## 📄 License

This project is open source.

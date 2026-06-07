# Proekt_4_Advanced_Selenium_FINAL

## 📌 Project Overview

This project is an advanced Selenium WebDriver automation framework built using Java, TestNG, and Maven.
It is designed to demonstrate real-world QA automation skills including Page Object Model, data-driven testing, file handling, and advanced browser interactions.

The project is based on:
https://the-internet.herokuapp.com

---

## 🛠 Technologies Used

* Java 17+
* Selenium WebDriver 4.x
* TestNG
* Maven
* Apache POI (Excel handling)
* OpenCSV (CSV handling)
* ExtentReports (HTML reporting)

---

## 📁 Project Structure

```
Proekt_4_Advanced_Selenium_FINAL
│
├── src
│   ├── main/java
│   │   ├── pages
│   │   ├── utils
│   │   └── listeners
│   │
│   └── test/java
│       ├── base
│       └── tests
│
├── src/test/resources
│   ├── testdata
│   │   ├── login_data.xlsx
│   │   └── test_data.csv
│   └── testfiles
│
├── downloads
├── screenshots
├── reports
├── pom.xml
├── testng.xml
└── README.md
```

---

## 🚀 How to Run the Project

### 1. Clone repository

```bash
git clone https://github.com/YOUR_USERNAME/Proekt_4_Advanced_Selenium_FINAL.git
```

### 2. Navigate to project

```bash
cd Proekt_4_Advanced_Selenium_FINAL
```

### 3. Run tests using Maven

```bash
mvn clean test
```

OR run using TestNG suite:

```bash
testng.xml
```

---

## 🧪 Test Coverage

This framework covers:

* Dynamic Loading Tests
* File Upload & Download Tests
* Drag and Drop Tests
* JavaScript Alerts Tests
* iFrame Handling Tests
* Multiple Window Handling Tests
* Login Tests (Data-Driven using Excel & CSV)

---

## 📊 Data-Driven Testing

* Excel file: `login_data.xlsx`
* CSV file: `test_data.csv`
* Uses Apache POI + OpenCSV
* Supports multiple test scenarios (valid & invalid login)

---

## 📸 Reporting & Logs

* ExtentReports HTML report generated in `/reports`
* Screenshots captured automatically on test failure
* Logs available in console output

---

## ⚙️ Features Implemented

✔ Page Object Model (POM)
✔ Data-driven testing (Excel + CSV)
✔ Explicit waits (no Thread.sleep)
✔ File upload/download handling
✔ Alerts handling
✔ iFrame handling
✔ Multiple windows handling
✔ Retry mechanism for failed tests
✔ TestNG listeners
✔ ExtentReports integration

---

## 👨‍💻 Author

Automation QA Project — Selenium Advanced Framework

---

## ✅ How to Verify Project Works

Run:

```bash
mvn clean test
```

Expected:

* All tests executed
* No compilation errors
* Reports generated in `/reports`
* Screenshots saved in `/screenshots`

# Alfagift Mobile Automation

This repository contains a mobile UI automation testing framework for the **Alfagift** Android application. 
It uses **Java**, **Appium**, **Cucumber (BDD)**, and **TestNG**.

## Prerequisites

To run this automation suite, you need to have the following installed on your machine:
* **Java Development Kit (JDK) 11 or higher**
* **Apache Maven**
* **Android SDK** (Make sure `ANDROID_HOME` is set properly)
* **Appium Server** (`npm install -g appium`)
* An active **Android Emulator** or a connected **Real Android Device** with USB Debugging enabled

## Project Structure

This framework uses the Page Object Model (POM) design pattern alongside Behavior-Driven Development (BDD).
* `src/test/java/base/` - Contains driver setup, capabilities configuration, and teardown logic (`BaseTest`).
* `src/test/java/pages/` - Page Object classes for interactions with individual screens (`LoginPage`, `LogoutPage`, `ItemPage`).
* `src/test/java/stepdefinitions/` - Cucumber step definitions mapping feature steps to Java code (`LoginSteps`, `LogoutSteps`, `AddNewItem`).
* `src/test/java/runner/` - TestNG runner class (`TestRunner`) to hook Cucumber definitions.
* `src/test/resources/features/` - Cucumber `.feature` files written in Gherkin syntax.

## Setup Instructions

1. **Clone the repository:**
   ```bash
   git clone <repository_url>
   cd mobile-automation-main
   ```

2. **Start Appium Server:**
   Before running any tests, ensure your Appium server is up and running in a separate terminal:
   ```bash
   appium
   ```

3. **Verify Device Connection:**
   Ensure your Android device or emulator is recognized by ADB:
   ```bash
   adb devices
   ```
   *(Update the `BaseTest.java` class with your specific device UDID / OS Version if required).*

## Running the Tests

You can run the entire test suite directly using Maven from the project root directory.

Run tests via Maven:
```bash
mvn test
```

This command will trigger the Maven Surefire Plugin to execute `testng.xml`, which in turn kicks off the `runner.TestRunner` class executing all configured Cucumber feature files.

## Running Tests via IDE (IntelliJ / Eclipse)

1. Open the project in your IDE.
2. Ensure Maven dependencies are fully indexed and downloaded.
3. You can right-click the `testng.xml` file or the `runner.TestRunner` class and select **Run**.
4. Alternatively, you can run individual `*.feature` files directly via their context menu.

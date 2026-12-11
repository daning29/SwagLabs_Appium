# SwagLabs Appium Automation

Automated mobile testing project for the Swag Labs Android application using **Java, Appium, Selenium WebDriver, and TestNG**.

## Table of Contents

- [Project Overview](#project-overview)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup](#setup)
- [Android Device Setup](#android-device-setup)
- [Run Tests](#run-tests)
- [Test Scenarios](#test-scenarios)
- [Reports](#reports)
- [Troubleshooting](#troubleshooting)
- [Screenshots](#screenshots)

## Project Overview

This project contains mobile UI automation tests for the Swag Labs application. Appium provides the mobile automation interface, while Selenium WebDriver APIs are used through the Appium Java Client. TestNG is included as the test framework.

The repository currently contains these test classes:

| Test class | Area |
|---|---|
| `LoginTest` | Login |
| `ProductTest` | Product |
| `CheckoutTest` | Checkout |
| `LogoutTest` | Logout |

The exact test steps, test data, and expected results are defined in the Java test classes and page/object repository classes.

## Tech Stack

Versions below reflect the dependencies declared in the current `pom.xml`, unless otherwise noted.

| Technology | Version / Notes | Purpose |
|---|---|---|
| Java | 21 (compiler source/target) | Programming language |
| Appium Java Client | 9.5.0 | Android mobile automation |
| Selenium | 4.34.0 (`selenium-java`, `selenium-api`, `selenium-remote-driver`) | WebDriver APIs |
| Selenium Support | 4.33.0 | Selenium support utilities |
| TestNG | 7.11.0 | Test framework |
| Allure TestNG | 2.29.1 | Allure integration |
| ExtentReports | 5.1.2 | Test reporting library |
| Maven | Install separately; version depends on local setup | Build and dependency management |
| Android SDK / ADB | Install Android platform tools | Android device connection |
| Appium Server | Install separately; version depends on local setup | Mobile automation server |
| UiAutomator2 driver | Install through Appium | Android automation backend |

## Project Structure

The repository currently uses this layout:

```text
SwagLabs_Appium/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── config/
│   │       │   └── BaseTest.java
│   │       ├── objectRepository/
│   │       └── utils/
│   └── test/
│       └── testCases/
│           ├── CheckoutTest.java
│           ├── LoginTest.java
│           ├── LogoutTest.java
│           └── ProductTest.java
├── allure-results/
├── .gitignore
└── pom.xml
```

> Note: `src/test/testCases` is not Maven's default test-source directory (`src/test/java`). The current `pom.xml` should be checked for custom test-source configuration before relying on Maven to discover and execute these tests. A successful `mvn test-compile` alone does not prove that TestNG tests were executed.

## Prerequisites

Install and configure the following tools:

1. **JDK 21**
   - Set `JAVA_HOME` to the JDK 21 installation directory.
   - Add `%JAVA_HOME%\bin` to the Windows `Path`.
2. **Apache Maven**
   - Install Maven and add `%MAVEN_HOME%\bin` to `Path`.
   - The repository currently does not include `mvnw.cmd` or `.mvn/wrapper`.
3. **Git**
   - Required to clone the repository.
4. **Android SDK Platform Tools**
   - Ensure `adb` is available in the terminal.
5. **Appium Server and UiAutomator2**
   - Install Appium Server and the UiAutomator2 driver.
6. **Android device or emulator**
   - Enable Developer Options and USB debugging for a physical Android device.

Check the installations:

```powershell
java -version
javac -version
mvn -version
adb version
adb devices -l
appium --version
appium driver list --installed
```

## Setup

### 1. Clone the repository

```bash
git clone https://github.com/daning29/SwagLabs_Appium.git
cd SwagLabs_Appium
```

### 2. Open the project

Open the cloned root folder in IntelliJ IDEA or Visual Studio Code.

### 3. Import Maven dependencies

Make sure the IDE recognizes the root `pom.xml` as a Maven project, then reload Maven dependencies.

From the project root, compile the project:

```bash
mvn clean test-compile
```

The expected build result is `BUILD SUCCESS`. This is a compilation result; it is not by itself evidence that the mobile tests passed.

## Android Device Setup

### 1. Connect a device

For a physical device:

- Enable Developer Options.
- Enable USB debugging.
- Connect the device through USB.
- Accept the USB debugging authorization prompt on the device.

Verify the connection:

```bash
adb devices -l
```

The device should have the status `device`, not `unauthorized` or `offline`.

### 2. Install and start Appium

Install Appium Server if it is not already available:

```bash
npm install -g appium
```

Install the Android UiAutomator2 driver:

```bash
appium driver install uiautomator2
```

Start the server:

```bash
appium
```

The default server URL is usually:

```text
http://127.0.0.1:4723
```

Check `BaseTest.java` and the Appium server configuration to ensure the server URL, device capabilities, platform name, automation name, and application reference match the local environment. Do not copy capabilities blindly; use the values required by this project and the connected device.

## Run Tests

### Run an individual test from the IDE

1. Open the required test class under `src/test/testCases`.
2. Ensure the IDE has imported the Maven dependencies.
3. Ensure the TestNG support is available in the IDE.
4. Start the Appium server.
5. Connect the Android device or start the emulator.
6. Run the desired TestNG test class or individual `@Test` method using the IDE run icon.

Start with `LoginTest` before running the other test classes.

### Run tests with Maven

The project currently has no `testng.xml` file in the repository, and the test classes are located under the non-default `src/test/testCases` path. Before using Maven test execution, configure Maven to compile that test-source directory and configure a compatible Maven Surefire TestNG provider. Then test discovery can be verified with:

```bash
mvn clean test
```

Do not treat `mvn test-compile` as a test execution command. Confirm the Maven output reports the expected number of tests run.

## Test Scenarios

The repository includes the following test areas. Refer to each test class for the actual steps, data, and assertions:

- **Login** — `LoginTest`
- **Product** — `ProductTest`
- **Checkout** — `CheckoutTest`
- **Logout** — `LogoutTest`

Suggested evidence to capture after execution:

- Successful login screen or product listing screen.
- Product selection / cart screen.
- Checkout flow screen.
- Test execution result showing passed, failed, and skipped counts.

Only add screenshots from actual test runs. Avoid screenshots containing passwords, access tokens, personal notifications, or other private information.

## Reports

The `pom.xml` includes the Allure TestNG dependency and ExtentReports library.

The repository also contains an `allure-results/` directory. Allure result files are raw test execution data; they are not the same as a generated HTML report.

If Allure CLI is installed and result files have been generated by a test run, generate and open a report with:

```bash
allure serve allure-results
```

<img width="1910" height="885" alt="image" src="https://github.com/user-attachments/assets/142696eb-0e18-4d22-982f-ddb310456e86" />

If no result files are produced, first check the Allure listener/configuration and whether the tests actually executed.

## Troubleshooting

| Issue | What to check |
|---|---|
| `mvn` is not recognized | Confirm Maven `bin` is included in Windows `Path`, then open a new terminal. |
| Maven says there is no POM | Run Maven from the folder containing the root `pom.xml`. |
| Java version mismatch | Set `JAVA_HOME` to JDK 21 and ensure `%JAVA_HOME%\bin` appears before older Java entries in `Path`. |
| `adb` is not recognized | Add Android SDK `platform-tools` to `Path`. |
| Device shows `unauthorized` | Unlock the phone and accept the USB debugging authorization prompt. |
| UiAutomator2 driver is missing | Run `appium driver list --installed`; install it if absent. |
| Appium connection refused | Start Appium Server and verify the URL/port in `BaseTest.java`. |
| No tests are discovered by Maven | Check the non-standard test-source directory and configure Maven Surefire/TestNG. |
| App cannot be launched | Verify the APK path or app package/activity capabilities in the project configuration. |

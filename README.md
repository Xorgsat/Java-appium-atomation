# 🚀 Finosauras Flutter App — Automated Testing

> **Java + Appium + TestNG** test automation framework for the Finosauras mobile app.

[![Java](https://img.shields.io/badge/Java-17+-blue.svg)](https://adoptium.net/)
[![Appium](https://img.shields.io/badge/Appium-2.x-purple.svg)](https://appium.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10-orange.svg)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-red.svg)](https://maven.apache.org/)

---

## 📋 Table of Contents

1. [What Does This Project Do?](#-what-does-this-project-do)
2. [Prerequisites — What You Need Installed](#-prerequisites--what-you-need-installed)
3. [Step-by-Step Setup Guide](#-step-by-step-setup-guide)
4. [Project Structure](#-project-structure)
5. [How to Run Tests](#-how-to-run-tests)
6. [Lint & Format (Checkstyle + Prettier)](#-lint--format-checkstyle--prettier)
7. [Environment Variables](#-environment-variables)
8. [Understanding the Code](#-understanding-the-code)
9. [Helper Functions Reference](#-helper-functions-reference)
10. [Page Objects Reference](#-page-objects-reference)
11. [Writing New Tests](#-writing-new-tests)
12. [Element Selectors — Finding UI Elements](#-element-selectors--finding-ui-elements)
13. [Appium Inspector](#-appium-inspector)
14. [Troubleshooting](#-troubleshooting)
15. [Changelog](#-changelog)

---

## 🎯 What Does This Project Do?

This project **automatically tests** the Finosauras mobile app (Android) by simulating real user interactions — tapping buttons, entering text, scrolling, and verifying that screens display correctly.

**What it automates:**
- ✅ App launch and onboarding flow
- ✅ User login with OTP verification
- ✅ Profile setup
- ✅ Navigation through all tabs (Trades, Market, News, Opinion, Advisors)
- ✅ Detailed interactions within each tab (filters, search, scrolling)
- ✅ Error handling and edge cases
- ✅ Performance benchmarks
- ✅ Security checks

**In plain English:** Instead of a human manually opening the app and clicking through every screen to check if things work, this code does it automatically in seconds.

---

## 🔧 Prerequisites — What You Need Installed

You need **5 things** installed on your Windows computer before you can run these tests. Here's how to install each one.

### 1. Java JDK 17 (or newer)

Java is the programming language the tests are written in.

**Install:**
1. Go to https://adoptium.net/
2. Click **"Latest LTS Release"** (Java 17 or 21)
3. Download the `.msi` installer for Windows
4. Run the installer → Click **Next** on everything → Finish
5. **Important:** During installation, check ✅ **"Set JAVA_HOME variable"** and ✅ **"Add to PATH"**

**Verify it works:**
Open a **new** Command Prompt or PowerShell and type:
```powershell
java -version
```
You should see something like:
```
openjdk version "17.0.x" ...
```

> **If you get "java is not recognized"**, see the [Troubleshooting](#java-not-recognized) section.

---

### 2. Maven (Build Tool)

Maven downloads dependencies and compiles the code. **This project includes a Maven Wrapper** (`mvnw.cmd`) so you don't need to install Maven globally — but it's recommended.

**Option A: Use the built-in Maven Wrapper (easiest — no install needed)**

This project ships with `mvnw.cmd` which automatically downloads Maven for you. You can skip the Maven installation and just use `.\mvnw.cmd` instead of `mvn` in all commands.

**Option B: Install Maven globally**

1. Go to https://maven.apache.org/download.cgi
2. Download the **Binary zip archive** (e.g., `apache-maven-3.9.9-bin.zip`)
3. Extract the zip to a folder, for example: `C:\Program Files\Maven`
4. **Add Maven to your system PATH:**
   1. Press `Win + R`, type `sysdm.cpl`, press Enter
   2. Click the **Advanced** tab → **Environment Variables**
   3. Under **System variables**, find `Path` and click **Edit**
   4. Click **New** and add: `C:\Program Files\Maven\apache-maven-3.9.9\bin`
   5. Click **OK** on all dialogs
5. Open a **new** Command Prompt and verify:
```powershell
mvn -version
```
You should see:
```
Apache Maven 3.9.9 ...
Java version: 17.0.x ...
```

---

### 3. Android SDK (Android Development Kit)

The Android SDK allows Appium to communicate with Android devices and emulators.

**Install via Android Studio (recommended):**
1. Go to https://developer.android.com/studio
2. Download and install Android Studio
3. During setup, ensure **Android SDK** and **Android Virtual Device (AVD)** are checked
4. After installation, open Android Studio → **More Actions** → **SDK Manager**
5. Note the **Android SDK Location** path (typically `C:\Users\YourName\AppData\Local\Android\Sdk`)

**Set ANDROID_HOME:**
1. Press `Win + R`, type `sysdm.cpl`, press Enter
2. Click **Advanced** → **Environment Variables**
3. Under **System variables**, click **New**:
   - Variable name: `ANDROID_HOME`
   - Variable value: `C:\Users\YourName\AppData\Local\Android\Sdk`
4. Edit the **Path** variable and add these two entries:
   - `%ANDROID_HOME%\platform-tools`
   - `%ANDROID_HOME%\emulator`

**Verify it works:**
```powershell
adb devices
```
Should show:
```
List of devices attached
```
(Empty is OK — it means ADB is working. Devices show up once you start an emulator.)

---

### 4. Android Emulator (Virtual Phone)

You need a virtual Android phone to run the tests on.

**Create an emulator in Android Studio:**
1. Open Android Studio → **More Actions** → **Virtual Device Manager**
2. Click **Create Virtual Device**
3. Choose a phone (e.g., **Pixel 6**) → **Next**
4. Select a system image (e.g., **API 34 — Android 14**) → Click the download link if needed → **Next**
5. Name it anything → **Finish**
6. Click the ▶️ **play button** to start the emulator

**Verify emulator is running:**
```powershell
adb devices
```
Should show:
```
List of devices attached
emulator-5554   device
```

---

### 5. Appium Server

Appium is the bridge between your tests and the Android emulator.

**Install:**
1. First install Node.js from https://nodejs.org/ (LTS version)
2. Open Command Prompt and run:
```powershell
npm install -g appium
```
3. Install the UiAutomator2 driver (for Android):
```powershell
appium driver install uiautomator2
```

**Verify it works:**
```powershell
appium -v
```
Should show a version number like `2.x.x`

---

## 🏁 Step-by-Step Setup Guide

Follow these steps **in order** every time you want to run the tests.

### Step 1: Start the Android Emulator

Open Android Studio → Virtual Device Manager → Click ▶️ on your emulator.

Wait until the Android home screen appears. This can take 1-2 minutes.

### Step 2: Start the Appium Server

Open a **new** PowerShell/CMD window (keep it open!) and run:

```powershell
# Set the Android SDK path and start Appium
set ANDROID_HOME=C:\Users\Abcom\AppData\Local\Android\Sdk && appium
```

You should see:
```
[Appium] Appium REST http interface listener started on http://0.0.0.0:4723
```

> ⚠️ **Keep this window open!** Appium must stay running while tests execute.

### Step 3: Place the APK File

Make sure the app APK file is available. By default, the project expects it at:
```
C:\Users\Abcom\Downloads\app-prod-debug.apk
```

> You can change this by setting the `APP_PATH` environment variable (see [Environment Variables](#-environment-variables)).

### Step 4: Run the Tests

Open **another** PowerShell/CMD window, navigate to the project folder, and run:

```powershell
# Navigate to the project
cd "C:\Satyam\app-test - Copy"

# Run all tests (using the built-in Maven wrapper)
.\mvnw.cmd test
```

That's it! 🎉 The tests will start running and you'll see output like:
```
🧪 SUITE START: E2E Full Flow
▶️  STARTING: AUTH_001_shouldLaunchApp
✅ PASSED: AUTH_001_shouldLaunchApp (3421ms)
...
```

---

## 📁 Project Structure

```
app-test/
│
├── docs/                            # 📄 Manual test cases & reference — see docs/README.md
│   ├── E2E-MANUAL-TEST-CASES.md     #    Single source: 600 manual E2E cases (narrative)
│   └── E2E-TEST-CASES.md            #    Reference table E2E-001–520
├── scripts/                         # 🛠 Utilities (Python: analyze_screenshots, verify-from-screenshots; archive/)
├── flutter_v3_ui/                   #    App UI reference (selectors, screens)
│
├── pom.xml                          # 📦 Maven project config (dependencies, plugins)
├── testng.xml                       # 🧪 TestNG suite definition (which tests to run)
├── testng-positive.xml              #    Positive tests only
├── mvnw.cmd                         # 🔧 Maven Wrapper (run Maven without installing it)
│
├── src/
│   ├── main/java/com/automation/    # 🔵 MAIN SOURCE CODE
│   │   │
│   │   ├── config/
│   │   │   └── Capabilities.java    #    Appium & device settings (APK path, server URL)
│   │   │
│   │   ├── data/
│   │   │   └── TestData.java        #    Test credentials & timeout values
│   │   │
│   │   ├── helpers/
│   │   │   ├── Actions.java         #    UI interactions (tap, type, scroll, screenshot)
│   │   │   ├── DriverManager.java   #    Appium driver lifecycle (start/stop sessions)
│   │   │   ├── NavigationHelper.java#    Tab navigation utilities
│   │   │   └── SharedSetup.java     #    Auth flow (onboarding → login → OTP → dashboard)
│   │   │
│   │   └── pages/                   #    Page Object Model — element selectors per screen
│   │       ├── AccountPage.java     #       Account settings selectors
│   │       ├── CommonPage.java      #       Generic selectors (all buttons, text fields)
│   │       ├── HomePage.java        #       Dashboard/home screen selectors
│   │       ├── LanguageSelectionPage.java  # Language picker selectors
│   │       ├── LoginPage.java       #       Login & OTP form selectors
│   │       ├── MainNavPage.java     #       Bottom nav bar + all tab content selectors
│   │       ├── OnboardingPage.java  #       Onboarding flow selectors
│   │       ├── ProfileSetupPage.java#       Profile form selectors
│   │       └── StockDetailsPage.java#       Stock detail screen selectors
│   │
│   └── test/java/com/automation/tests/  # 🟢 TEST FILES
│       │
│       ├── BaseTest.java            #    Common setup/teardown (extend this in your tests)
│       ├── RetryAnalyzer.java       #    Auto-retry for flaky tests (up to 2 retries)
│       ├── TestListener.java        #    Reporting: screenshot-on-failure, timing, summary
│       ├── RunAllTabs.java          #    Sequential runner for all tab test suites
│       │
│       ├── positive/                #    ✅ Happy-path tests
│       │   ├── E2EFullTest.java     #       Full end-to-end flow
│       │   ├── TradesTest.java      #       Trades tab functionality
│       │   ├── MarketTest.java      #       Market tab functionality
│       │   ├── NewsTest.java        #       News tab functionality
│       │   ├── OpinionTest.java     #       Opinion tab functionality
│       │   ├── AdvisorsTest.java    #       Advisors tab functionality
│       │   └── DiscoverElementsTest.java  # Element discovery/exploration
│       │
│       ├── negative/                #    ❌ Error handling tests
│       │   ├── ErrorHandlingTest.java     # Invalid elements, timeouts, edge cases
│       │   └── InputValidationTest.java   # Special chars, SQL injection, long text
│       │
│       ├── performance/             #    ⚡ Performance tests
│       │   ├── BenchmarksTest.java  #       Response time benchmarks
│       │   └── LoadTest.java        #       Load and stress testing
│       │
│       └── security/                #    🔒 Security tests
│           ├── DataProtectionTest.java    # Data exposure, screenshot security
│           └── PenetrationTest.java       # XSS, SQL injection, path traversal
│
├── screenshots/                     # 📸 Test screenshots (gitignored; created at runtime)
├── element_dumps/                   # 📂 Page source dumps (gitignored)
├── target/                          # 📂 Maven build output (gitignored)
└── README.md                        # 📖 This file
```

Tests are **Java + Maven + TestNG** only. Run with `.\mvnw.cmd test`. Capabilities and server URL are in `src/main/java/com/automation/config/Capabilities.java`.

---

## 🏃 How to Run Tests

### Using Maven Wrapper (Recommended — No Maven Install Required)

| What | Command | Description |
|------|---------|-------------|
| **All tests** | `.\mvnw.cmd test` | Runs the entire TestNG suite |
| **Compile only** | `.\mvnw.cmd test-compile` | Just compile, don't run |
| **Clean build** | `.\mvnw.cmd clean test` | Delete old builds, recompile, and run |
| **Specific test** | `.\mvnw.cmd test -Dtest=TradesTest` | Run one test class |
| **Skip tests** | `.\mvnw.cmd compile -DskipTests` | Compile without running tests |

### Using Installed Maven

If you installed Maven globally, replace `.\mvnw.cmd` with `mvn`:
```powershell
mvn test
mvn clean test
mvn test -Dtest=E2EFullTest
```

### Running a Specific Test Suite

Default suite is `testng-positive.xml` (full positive + E2E). Override with `-Dsuite=...`:

```powershell
# Full positive + E2E (default)
.\mvnw.cmd test

# E2E-only suite (no positive tab tests)
.\mvnw.cmd test -Dsuite=testng-e2e.xml

# Run a single E2E test class (quote the value in PowerShell)
.\mvnw.cmd test "-Dtest=com.automation.tests.e2e.AppLaunchTest"

# Run only the Trades tab tests
.\mvnw.cmd test "-Dtest=com.automation.tests.positive.TradesTest"

# Run only negative tests
.\mvnw.cmd test "-Dtest=com.automation.tests.negative.ErrorHandlingTest,com.automation.tests.negative.InputValidationTest"

# Run only performance tests
.\mvnw.cmd test "-Dtest=com.automation.tests.performance.BenchmarksTest,com.automation.tests.performance.LoadTest"
```

---

## 🔍 Lint & Format (Checkstyle + Prettier)

| What | Command | Description |
|------|---------|-------------|
| **Lint (Checkstyle)** | `.\mvnw.cmd checkstyle:check` | Run Java lint; report only (does not fail build). Config: `config/checkstyle.xml`. |
| **Format (Prettier)** | `npm run format` | Format all Java files with Prettier (requires `npm install` once). |
| **Format check** | `npm run format:check` | Check Java formatting without writing. |

Checkstyle is the **ESLint equivalent** for Java (style and lint rules). Prettier with `prettier-plugin-java` formats Java code. Run both before committing if you use them.

---

### Headed vs Headless Mode

**Headed mode** (default) — You'll see the emulator/device UI and the tests interacting on screen. Ensure **Appium server** is running (e.g. `appium` on port 4723) and an Android emulator or device is connected.

```powershell
# Option 1: Default (already headed)
.\mvnw.cmd test

# Option 2: Explicit headed (script)
.\scripts\run-headed.ps1

# Option 3: Explicit via env (PowerShell)
$env:HEADLESS = "false"; .\mvnw.cmd test
```

**Headless mode** — Runs without a visible emulator (for CI/CD pipelines):
```powershell
# PowerShell
$env:HEADLESS="true"; .\mvnw.cmd test

# CMD
set HEADLESS=true && .\mvnw.cmd test
```

---

## 🌍 Environment Variables

These let you customize the test behavior without editing code.

| Variable | Default | Description |
|----------|---------|-------------|
| `APP_PATH` | `C:\Users\Abcom\Downloads\app-prod-debug.apk` | Path to the APK file |
| `APPIUM_HOST` | `127.0.0.1` | Appium server hostname |
| `APPIUM_PORT` | `4723` | Appium server port |
| `APPIUM_BASE_PATH` | `/` | Appium URL base path (use `/wd/hub` for Appium 1.x) |
| `HEADLESS` | `false` | Set to `true` for headless emulator mode |
| `TEST_PHONE` | `8849537111` | Phone number for login |
| `TEST_OTP` | `123456` | OTP code for verification |

**How to set environment variables:**

```powershell
# For a single session (PowerShell)
$env:APP_PATH = "C:\path\to\your\app.apk"
$env:APPIUM_PORT = "4724"
.\mvnw.cmd test

# For a single session (CMD)
set APP_PATH=C:\path\to\your\app.apk
set APPIUM_PORT=4724
.\mvnw.cmd test

# Permanently (System Environment Variables)
# Win + R → sysdm.cpl → Advanced → Environment Variables → New
```

---

## 🧠 Understanding the Code

### How it all fits together

```
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│  Test Files   │────▶│   Helpers    │────▶│   Appium     │────▶  Android
│ (TradesTest)  │     │  (Actions)   │     │   Server     │       Emulator
│              │     │ (DriverMgr)  │     │  (port 4723) │       (the app)
└──────────────┘     └──────────────┘     └──────────────┘
       │                    │
       ▼                    ▼
 ┌──────────┐       ┌──────────────┐
 │  Page    │       │  Capabilities│
 │  Objects │       │  (APK path,  │
 │ (selectors)│     │   settings)  │
 └──────────┘       └──────────────┘
```

1. **Test files** (`TradesTest.java`, etc.) define _what_ to test
2. **Helpers** (`Actions.java`, `DriverManager.java`) define _how_ to interact with the app
3. **Page Objects** (`MainNavPage.java`, etc.) define _where_ — the selectors for each element
4. **Capabilities** (`Capabilities.java`) define _the device/app configuration_
5. **Appium Server** is the bridge that translates commands into actual phone taps

### Key Components Explained

| Component | File | What it does |
|-----------|------|-------------|
| **Driver Manager** | `DriverManager.java` | Starts/stops the connection to the emulator. Thread-safe (supports parallel execution). |
| **Actions** | `Actions.java` | All UI operations: `tap()`, `enterText()`, `scrollDown()`, `isDisplayed()`, `takeScreenshot()`. Auto-retries on flaky elements. |
| **Shared Setup** | `SharedSetup.java` | Automates the complete login flow: Onboarding → Login → OTP → Profile → Dashboard. Called before each test suite. |
| **Navigation Helper** | `NavigationHelper.java` | Navigates between tabs (Trades, Market, News, etc.). Ensures the app is in the foreground. |
| **Base Test** | `BaseTest.java` | Common setup/teardown. Extend this in your test classes to avoid duplicating code. |
| **Retry Analyzer** | `RetryAnalyzer.java` | Automatically retries failed tests up to 2 times (mobile tests can be flaky). |
| **Test Listener** | `TestListener.java` | Captures screenshots on failure, logs timing, and prints a suite summary. |

---

## 🛠️ Helper Functions Reference

All helpers are in `src/main/java/com/automation/helpers/Actions.java`.

### Tap / Click
```java
Actions.tap("~button_id");             // Tap an element (10s timeout)
Actions.tap("~button_id", 15000);      // Tap with custom timeout (15s)
```

### Enter Text
```java
Actions.enterText("~input_field", "Hello World");
Actions.hideKeyboard();                 // Dismiss keyboard after typing
```

### Get Text
```java
String text = Actions.getText("~label");
String text = Actions.getText("~label", 5000);  // With custom timeout
```

### Check if Element is Visible
```java
boolean isVisible = Actions.isDisplayed("~element", 5000);
if (isVisible) {
    // Element is on screen
}
```

### Wait for Element
```java
WebElement element = Actions.waitForElement("~element", 20000);
```

### Scrolling
```java
Actions.scrollDown();   // Scroll down one screen
Actions.scrollUp();     // Scroll up one screen
```

### Screenshots
```java
Actions.takeScreenshot("my_screenshot");
// Saves to: screenshots/my_screenshot_<timestamp>.png
```

### Waiting / Pausing
```java
Actions.pause(3000);    // Wait 3 seconds
```

### Navigation
```java
Actions.goBack();       // Press Android back button
```

### Retry on Flaky Elements
```java
// Auto-retries up to 2 times if element becomes stale
Actions.retryOnStale(() -> {
    Actions.tap("~dynamic_element");
    return null;
}, 2);
```

---

## 📄 Page Objects Reference

Page Objects store element selectors for each screen. They're in `src/main/java/com/automation/pages/`.

| Page Object | Screen | Key Selectors |
|-------------|--------|---------------|
| `OnboardingPage` | Language & welcome | `englishButton`, `getStartedButton` |
| `LoginPage` | Login form | `phoneField`, `getOtpButton`, `otpField`, `verifyButton` |
| `ProfileSetupPage` | Profile form | `nameField`, `emailField`, `submitButton` |
| `AccountPage` | Account settings | `accountHeader`, `logoutButton`, `editProfileButton` |
| `MainNavPage` | Bottom nav + all tabs | `tradesTab`, `marketTab`, `newsTab`, `opinionTab`, `advisorsTab` |
| `HomePage` | Dashboard | `recommendationsHeader`, `searchButton`, `refreshButton` |
| `CommonPage` | Any screen | `allButtons`, `allTextViews`, `allClickableElements` |
| `StockDetailsPage` | Stock detail | `buyButton`, `sellButton`, `backButton` |

### Using Page Objects in Tests

```java
import com.automation.pages.MainNavPage;
import com.automation.helpers.Actions;

// Navigate to Trades tab
Actions.tap(MainNavPage.tradesTab);

// Tap a filter on the Trades screen
Actions.tap(MainNavPage.tradesFilterAll);
```

---

## ✍️ Writing New Tests

### Step 1: Create a Test File

Create a new file in the appropriate folder under `src/test/java/com/automation/tests/`:

```java
package com.automation.tests.positive;

import com.automation.tests.BaseTest;
import com.automation.helpers.Actions;
import com.automation.pages.MainNavPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * My New Feature Tests
 */
public class MyFeatureTest extends BaseTest {

    @Test(priority = 1)
    public void FEAT_001_shouldNavigateToFeature() throws InterruptedException {
        // Navigate to the screen
        Actions.tap(MainNavPage.tradesTab);
        Actions.pause(2000);

        // Verify something is displayed
        boolean isVisible = Actions.isDisplayed("~feature_element", 5000);
        Assert.assertTrue(isVisible, "Feature element should be visible");
        System.out.println("✅ Feature element is visible");
    }

    @Test(priority = 2, dependsOnMethods = "FEAT_001_shouldNavigateToFeature")
    public void FEAT_002_shouldInteractWithFeature() throws InterruptedException {
        Actions.tap("~feature_button");
        Actions.pause(1000);

        Actions.takeScreenshot("feature_interaction");
        System.out.println("✅ Feature interaction successful");
    }
}
```

### Step 2: Add to testng.xml

```xml
<test name="My Feature Tests">
    <classes>
        <class name="com.automation.tests.positive.MyFeatureTest"/>
    </classes>
</test>
```

### Step 3: Run It

```powershell
.\mvnw.cmd test -Dtest=MyFeatureTest
```

### Test Naming Conventions

| Convention | Example |
|-----------|---------|
| File name | `MyFeatureTest.java` |
| Package | `com.automation.tests.positive` (or `negative`, `performance`, `security`) |
| Test method | `FEAT_001_shouldDoSomething` |
| Priority | Lower number = runs first |
| Dependencies | `dependsOnMethods = "FEAT_001_..."` for sequential tests |

---

## 🎯 Element Selectors — Finding UI Elements

### Selector Types (Priority Order)

| Type | Syntax | Reliability | Example |
|------|--------|-------------|---------|
| **Accessibility ID** | `~id` | ⭐⭐⭐⭐⭐ | `~login_button` |
| **XPath (content-desc)** | `//Type[@content-desc="value"]` | ⭐⭐⭐⭐ | See below |
| **XPath (contains)** | `//Type[contains(@attr,"value")]` | ⭐⭐⭐ | See below |
| **XPath (index)** | `(//Type)[1]` | ⭐⭐ | Fragile, avoid |

### Examples

```java
// Accessibility ID (BEST — maps to content-desc in Flutter)
"~Get Started →"
"~English"
"~Trades"

// XPath — exact match on content-desc
"//android.view.View[@content-desc='Login']"

// XPath — contains (partial match)
"//android.view.View[contains(@content-desc, 'Trade')]"

// XPath — by clickable attribute
"//android.view.View[@clickable='true']"

// XPath — EditText fields
"//android.widget.EditText"
```

### Flutter-Specific Tips

Flutter apps render as `android.view.View` elements. The `content-desc` attribute corresponds to the Flutter `Semantics` label:

```java
// Flutter Semantics label maps to content-desc
"~my_semantic_label"
// Is equivalent to:
"//android.view.View[@content-desc='my_semantic_label']"
```

---

## 🔍 Appium Inspector

Use Appium Inspector to find element selectors visually.

### Web-based Inspector (Recommended)

1. Open https://inspector.appiumpro.com/
2. Configure connection:
   - **Remote Host**: `127.0.0.1`
   - **Remote Port**: `4723`
   - **Remote Path**: `/`
3. Add capabilities:
```json
{
  "platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:deviceName": "Android Emulator",
  "appium:app": "C:/Users/Abcom/Downloads/app-prod-debug.apk"
}
```
4. Click **Start Session**
5. Click on any element to see its attributes (`content-desc`, `resource-id`, etc.)

### Desktop App

Download from: https://github.com/appium/appium-inspector/releases

---

## ❓ Troubleshooting

### "java is not recognized" {#java-not-recognized}

Java isn't in your system PATH.

**Fix:**
1. Find where Java is installed (usually `C:\Program Files\Eclipse Adoptium\jdk-17.*\bin`)
2. Press `Win + R` → type `sysdm.cpl` → **Advanced** → **Environment Variables**
3. Edit `Path` → **New** → Add: `C:\Program Files\Eclipse Adoptium\jdk-17.0.13+11\bin`
4. Also add a new variable: `JAVA_HOME` = `C:\Program Files\Eclipse Adoptium\jdk-17.0.13+11`
5. Open a **new** terminal and try `java -version` again

---

### "mvn is not recognized" or "mvnw.cmd fails"

**If using Maven Wrapper (`.\mvnw.cmd`):**
- Make sure you're in the project directory: `cd "C:\Satyam\app-test - Copy"`
- The `.\` prefix is important in PowerShell

**If using installed Maven:**
- Add Maven's `bin` folder to your PATH (see [Step 2: Maven](#2-maven-build-tool))

---

### "ANDROID_HOME not set"

Appium can't find the Android SDK.

**Quick fix (temporary):**
```powershell
$env:ANDROID_HOME = "C:\Users\Abcom\AppData\Local\Android\Sdk"
appium
```

**Permanent fix:**
Add `ANDROID_HOME` as a System Environment Variable (see [Step 3: Android SDK](#3-android-sdk-android-development-kit)).

---

### "Could not find device" or "No emulator running"

```powershell
# Check if emulator is running
adb devices
```

If empty, start your emulator from Android Studio → Virtual Device Manager.

---

### "Port 4723 already in use"

Another Appium instance is running.

```powershell
# Find what's using port 4723
netstat -ano | findstr :4723

# Kill it (replace <PID> with the number from previous command)
taskkill /F /PID <PID>

# Or just use a different port
set APPIUM_PORT=4724 && appium --port 4724
```

---

### "Element not found" during tests

1. **Increase timeout**: The element may take longer to appear
   ```java
   Actions.tap("~element", 30000);  // 30 second timeout
   ```
2. **Check selector**: Use Appium Inspector to verify the element exists
3. **Element off-screen**: Scroll first with `Actions.scrollDown()`
4. **Wait for page load**: Add `Actions.pause(2000)` before looking for element

---

### Tests fail with "Session not created"

The APK cannot be found or installed.

1. Verify the APK exists at the expected path
2. Set `APP_PATH` to the correct location:
   ```powershell
   $env:APP_PATH = "C:\actual\path\to\your\app.apk"
   .\mvnw.cmd test
   ```

---

### Compilation errors

```powershell
# Clean and recompile from scratch
.\mvnw.cmd clean test-compile
```

If errors persist, ensure Java 17+ is installed and `JAVA_HOME` is set correctly.

---

## 📝 Changelog

### 2026-02-16 — Code Audit & Improvements
- Thread-safe `DriverManager` (volatile + synchronized)
- Configurable APK path via `APP_PATH` environment variable
- Configurable Appium base path via `APPIUM_BASE_PATH`
- Added `retryOnStale()` utility for flaky element interactions
- Renamed `Actions.wait()` → `Actions.pause()` (backward compatible)
- Created `BaseTest.java` for centralized setup/teardown
- Created `RetryAnalyzer.java` for auto-retry of flaky tests
- Created `TestListener.java` with screenshot-on-failure and suite summaries
- Fixed `ErrorHandlingTest` compilation error (ContextAware)

### 2026-02-11 — JavaScript to Java Conversion
- Converted entire project from JavaScript (Mocha/Chai) to Java (Maven/TestNG)
- Created Page Object Model with 9 page classes
- Created 13 test specs (positive, negative, performance, security)
- All compilation errors resolved

### 2026-02-05 — Expanded Test Coverage (JS)
- Added Trades tab filter tests (All, Open, Closed, Recent)
- Added Market tab category tests (Gainers, Losers, Indices)
- Session persistence for faster execution

### 2026-01-30 — Auth & Navigation (JS)
- Created Phase 1 (Auth) and Phase 2 (Navigation) test suites
- Implemented Onboarding → Login → OTP → Dashboard flows
- Fixed text input interference (Gboard overlay dismissal)

### 2026-01-29 — Initial Setup (JS)
- Initial project setup with Appium + Mocha + Chai
- Created first test suites (app launch, onboarding)
- Added Page Object Model, helper functions, ESLint, Prettier

---

## 📚 Resources

| Resource | Link |
|----------|------|
| Appium Documentation | https://appium.io/docs/en/latest/ |
| TestNG Documentation | https://testng.org/doc/ |
| Appium Java Client | https://github.com/appium/java-client |
| UiAutomator2 Driver | https://github.com/appium/appium-uiautomator2-driver |
| Maven Documentation | https://maven.apache.org/guides/ |
| Java 17 Downloads | https://adoptium.net/ |

---

## 📄 License

ISC

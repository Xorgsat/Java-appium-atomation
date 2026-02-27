# Full Diagnostic Automation Run

This describes the **UI + Element + Screenshot inventory** flow: run the entire suite, capture elements and screenshots at each step, detect screens, track navigation and crashes, and generate the final report.

## What Runs

- **Suite:** `testng-diagnostic.xml` (DiagnosticListener only; no ExtentReports listener)
- **Tests:** All positive (Trades, Market, News, Opinion, Advisors), all E2E, negative (ErrorHandling, InputValidation, AdvancedNegative), security (DataProtection, Penetration)
- **Behavior:** Failing tests do **not** stop the run; execution continues. Crashes are logged and one relaunch is attempted.

## Steps Implemented

### 1. Execute entire suite
- All tests run in suite order; execution order is logged with timestamp and status (START / PASS / FAIL / SKIP).

### 2. Capture elements after every (test) step
For each test we capture **twice**: at **test start** (step 1) and at **test end** (step 2). Each capture logs:
- Current screen name (detected or `UNKNOWN_SCREEN`)
- Timestamp
- All visible elements with: **type**, **text**, **accessibilityId**, **resourceId**, **enabled**, **displayed**, **clickable**

Stored as JSON under:
`ExecutionRun/<RunId>/<TestName>/element_logs/<TestName>_<ScreenName>_<Step>_<Timestamp>.json`

### 3. Screenshot capture
- After each capture step we take a screenshot.
- Naming: `[TestName]_[ScreenName]_[StepNumber]_[Timestamp].png`
- Location: `ExecutionRun/<RunId>/<TestName>/screenshots/`

### 4. Screen identity
- For each step we try to identify the screen using existing page `isAt()` (MainNav, Login, Onboarding, ProfileSetup, Account, StockDetails, Home).
- If none match → screen is recorded as **UNKNOWN_SCREEN**; all elements are still logged and execution continues.

### 5. Navigation flow
- Per test we record the sequence of detected screens (e.g. MainNav → MainNav, or Login → MainNav).
- Stored in `ExecutionRun/<RunId>/navigation_flows.json`.

### 6. Crash detection
- If the driver session is lost or the current package is not the app (e.g. app closed), we log an **APP_CRASH** event with test name, timestamp, and previous screen.
- We attempt **one** relaunch via `DriverManager.recoverSession()` and then continue.
- Events: `ExecutionRun/<RunId>/crash_events.json`

### 7. Final report (after suite completion)
Generated under `ExecutionRun/<RunId>/`:

| File | Content |
|------|--------|
| **execution_report.txt** | Human-readable: total tests, passed/failed/skipped, unique screens, unique elements, top screens by element count and by visit count, crash count, unknown screen count, execution order |
| **execution_report.json** | Same metrics in JSON |
| **master_element_inventory.json** | Deduplicated list of all elements (type, text, accessibilityId, resourceId, enabled, displayed, clickable) |
| **screen_wise_elements.json** | Elements grouped by screen name |
| **screenshot_index.json** | List of every screenshot: testName, screenName, stepNumber, timestamp, path |
| **crash_events.json** | Array of APP_CRASH events |
| **navigation_flows.json** | Per-test screen flow (test name → list of screen names) |

## How to run

**Option A – PowerShell (recommended)**  
From repo root:
```powershell
.\scripts\run-diagnostic.ps1
```

**Option B – Maven**  
From repo root:
```bash
.\mvnw.cmd test "-Dsuite=testng-diagnostic.xml"
```

**Prerequisites**
- Appium server running
- Emulator or device with the app installed and the correct capabilities (see `Capabilities.java`)

After the run, open `ExecutionRun/<RunId>/execution_report.txt` for the summary and use the JSON files for UI intelligence and inventory.

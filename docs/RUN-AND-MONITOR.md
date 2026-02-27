# Run All Tests and Monitor

## Run full suite and continuous monitor (script)

To run tests and have a script capture all terminal data and scan for issues every 300 seconds, writing findings to `debug/monitor-findings.txt`:

```powershell
cd "c:\Satyam\app-test - Copy"
.\scripts\monitor-test-run.ps1 -RunTestsAndMonitor -Suite "testng-positive.xml" -IntervalSeconds 300
```

To only monitor an existing log file (e.g. after starting tests in another terminal):

```powershell
.\scripts\monitor-test-run.ps1 -LogFile "path\to\log.txt" -IntervalSeconds 300
```

See `scripts/README.md` for more options (e.g. `-TerminalsDir` for Cursor terminals folder).

## Run full suite (manual)

```powershell
cd "c:\Satyam\app-test - Copy"
.\mvnw.cmd test "-Dsuite=testng-positive.xml"
```

Ensure **Appium server** and **Android emulator** are running before starting.

## Debug steps (industry standard)

All suites (positive, negative, smoke, regression, e2e, discovery, diagnostic) use:

- **DebugListener** – logs `[DEBUG] [TEST_START]`, `[TEST_PASS]`, `[TEST_FAIL]`, `[TEST_SKIP]` with timestamp and duration.
- **On failure:** full context is captured to `debug/failures/<test>_<timestamp>.txt` (exception, stack trace, page source snippet, screenshot path). Console prints the same.
- **On skip:** reason logged; optional screenshot in `debug/skips/`.
- **BaseTest** – logs `[DEBUG] [STEP 0]` for setup and teardown.
- **In tests:** call `DebugSteps.logStep(n, "description")` or `DebugSteps.logPhase("Given", "user on Trades tab")` for traceability.

Monitor for `[DEBUG] [TEST_FAIL]` and check `debug/failures/` for the full report.

## Monitor terminal

- Watch for: `[DEBUG] [TEST_FAIL]`, `FAIL`, `Error`, `Exception`, `Failed to reach OTP screen`, `AssertionError`, `❌`, `SKIP` (when unexpected).
- **Tests "stuck at the beginning" / never reach login:** The flow is: create driver → splash → onboarding → **login** → OTP → dashboard. If driver creation fails (Appium or device not ready), the run never gets to splash or login. The suite runs a **Pre-flight** check first; when Appium/device are not ready you’ll see: `[DEBUG] Pre-flight: checking Appium server and device...` then a SKIP/failure with: `Cannot start driver — tests cannot reach login or any step. Ensure (1) Appium server is running and (2) Android emulator/device is booted and visible (adb devices). Then re-run.` Fix by starting Appium and the emulator, then re-run.
- **Driver init failure:** If you see `Driver initialization failed` or `SessionNotCreatedException` / `instrumentation process is not running`, start **Appium server** and ensure the **Android emulator/device** is booted and available, then re-run.
- **"Could not start a new session... invalid address of the remote server"** or **ConnectException / ClosedChannelException**: The test process could not reach Appium. Start the **Appium server** (e.g. `appium` in a terminal) and ensure nothing is blocking port 4723, then re-run.
- **Many tests skipped with "Method ... setup() didn't finish within the time-out 180000"**: The suite timeout was too short for the full login flow (splash → onboarding → phone → Get OTP → OTP → dashboard) on Flutter/emulator. In `testng-positive.xml` the suite `time-out` is set to **360000** (6 min) so `@BeforeClass` setup can complete. If you still see skips, increase it further or speed up setup.
- **Many tests skipped with "Session/instrumentation dead" or "instrumentation process is not running"**: UiAutomator2 can crash during setup (often when finding the "English" / onboarding element right after splash). Setup now adds short stabilization delays before onboarding to reduce this. If it still happens: (1) **Cold boot** the emulator (Power off → start again), (2) **Restart Appium server**, (3) Clear app data or reinstall the app, then re-run. Check Appium server logs and device logcat for native crashes.
- If a failure appears, use **Axon** (or share the terminal snippet) to find the relevant code and fix:
  - **Login/OTP:** `SharedSetup.java`, `Actions.java` (enterText, enterOtp, dismissStylusOverlay), `LoginPage.java`
  - **Visibility:** `Actions.isDisplayed`, `Actions.requireVisible`, test class that failed
  - **Navigation:** `NavigationHelper.java`, `MainNavPage.java`

## Axon (optional)

From project root:

```powershell
.\.venv-axon\Scripts\axon.exe status   # index status
# Run query only when MCP is not using the DB (see docs/AXON-SETUP.md)
.\.venv-axon\Scripts\axon.exe query "SharedSetup"
```

In Cursor, use the Axon MCP tools (e.g. `axon_query`, `axon_context`) to search symbols and understand impact before changing code.

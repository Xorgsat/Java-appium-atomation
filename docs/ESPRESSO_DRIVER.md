# Using Appium Espresso Driver (Alternative to UiAutomator2)

**Current setup:** This project uses **UiAutomator2** only. The Espresso option was removed (reverted). If you want to try Espresso again, re-add the `USE_ESPRESSO` / `automationName: Espresso` switch in `Capabilities.java` and install the driver with `appium driver install espresso`.

Espresso runs inside the app process and has no separate "instrumentation server" to crash, so it often avoids the **"instrumentation process is not running"** issues seen with UiAutomator2.

## One-time setup: Install the Espresso driver

From a terminal (Node/npm required):

```bash
appium driver install espresso
```

Verify:

```bash
appium driver list --installed
```

You should see `espresso` in the list.

## Run tests with Espresso

Set `USE_ESPRESSO=1` (or `USE_ESPRESSO=true`) before running tests. Same for Maven `-DuseEspresso=true`.

**CMD:**

```bat
set USE_ESPRESSO=1
set NO_RESET=1
run-all-tests.cmd positive
```

**PowerShell:**

```powershell
$env:USE_ESPRESSO = "1"
$env:NO_RESET = "1"
.\mvnw.cmd test "-Dsuite=testng.xml" "-DnoReset=true" "-DuseEspresso=true"
```

**Maven only:**

```bash
./mvnw.cmd test -Dsuite=testng.xml -DnoReset=true -DuseEspresso=true
```

On startup you should see: `Automation: Espresso`.

## Revert to UiAutomator2

To go back to the previous (UiAutomator2) behaviour:

- **Do not** set `USE_ESPRESSO`, or set `USE_ESPRESSO=0` / `USE_ESPRESSO=false`.
- Run tests as before (e.g. `set NO_RESET=1` then `run-all-tests.cmd all`).

No code changes needed; the project supports both drivers via the same capabilities class.

## If Espresso doesn’t work well (e.g. Flutter)

Flutter apps can behave differently with Espresso. If elements are not found or sessions fail:

1. Unset `USE_ESPRESSO` and run again with UiAutomator2.
2. Keep using the in-code ADB recovery and `NO_RESET=1` to reduce UIA2 crashes (see `docs/APPIUM_UIA2_RECOVERY.md`).

## Requirements

- Appium 2.x with Espresso driver installed.
- Same as UiAutomator2: Android SDK, `adb` (or `ANDROID_HOME`), device/emulator.
- Java 8+ for the test project (unchanged).

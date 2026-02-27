# Appium UiAutomator2 Recovery (Instrumentation Crash & Launcher Stuck)

**Alternative:** The project previously tried the **Espresso** driver; we reverted to UiAutomator2. See **[ESPRESSO_DRIVER.md](ESPRESSO_DRIVER.md)** if you want to try Espresso again (requires re-adding the capability in code).

## What your logs mean

| Log message | Meaning |
|-------------|--------|
| `The UIA2 server has not been terminated within 5000ms timeout. Continuing anyway` | Previous session’s UiAutomator2 server did not exit in time. Appium then force-stops it and the app. |
| `am force-stop io.appium.uiautomator2.server` | Appium kills the UIA2 server process. |
| `am force-stop com.finosauras.finosauras` | Your app is force-stopped during session cleanup. |
| `Process crashed` / `INSTRUMENTATION_RESULT: shortMsg=Process crashed` | UiAutomator2 instrumentation (inside the app) crashed when starting a new session. |
| `The instrumentation process cannot be initialized` | New session cannot start because instrumentation failed or the app is not in the expected state. |
| `Focused package: com.google.android.apps.nexuslauncher` | Device is on the **launcher**; your app is not in foreground. |
| `Expected package names to be focused within 20000ms: 'com.finosauras.finosauras'` | Appium waited 20s for your app to be focused; it stayed on launcher because the app was force-stopped and never restarted. |

**Chain of events:** Session end → UIA2 doesn’t exit in 5s → Appium force-stops UIA2 and your app → New session starts → Tries to attach to app but app isn’t running → Instrumentation can’t start or crashes → Device stays on launcher → Session creation fails (500).

---

## Recovery steps (run in order)

### 1. Stop Appium server

In the terminal where Appium is running, press **Ctrl+C** so the server shuts down cleanly.

### 2. Clean up UIA2 and bring app to foreground (run once)

From the project folder (or any folder with `adb` on PATH):

```bat
adb -s emulator-5554 shell am force-stop io.appium.uiautomator2.server
adb -s emulator-5554 shell am force-stop io.appium.uiautomator2.server.test
adb -s emulator-5554 shell am force-stop io.appium.settings
adb -s emulator-5554 shell am start -n com.finosauras.finosauras/.MainActivity
```

- First two lines: stop any lingering UIA2 processes.
- Third: optional; stops Appium settings app if needed.
- Fourth: **launches your app** so the device is no longer stuck on launcher.

If you use a different device/emulator, replace `emulator-5554` with your device id (`adb devices`).

### 3. Start Appium again

```bash
appium
```

Or your usual Appium start command.

### 4. Run tests with noReset

So the new session attaches to the already-running app instead of reinstalling and restarting:

```bat
set NO_RESET=1
run-all-tests.cmd positive
```

Or pass `-DnoReset=true` to Maven so the test JVM uses `noReset` in capabilities.

---

## Optional: use the recovery script

From the project root:

```bat
scripts\appium-recover-and-launch.cmd
```

Then start Appium and run your tests as above. The script does step 2 (force-stop UIA2 + launch app).

- Uses `emulator-5554` by default. To use another device: `set ADB_DEVICE=your_device_id` then run the script.
- If `adb` is not on PATH, set `ANDROID_HOME` to your Android SDK root (script uses `%ANDROID_HOME%\platform-tools\adb.exe`).

---

## Reducing the chance of this happening

1. **Use one session at a time**  
   Don’t run another client (e.g. MCP, second test run) against the same Appium server/device while a session is active.

2. **Use noReset for local runs**  
   `NO_RESET=1` and `-DnoReset=true` so the app isn’t reinstalled/cleared every session and instrumentation is less stressed.

3. **Let the previous session end cleanly**  
   Avoid killing the Appium process (e.g. Ctrl+C once and wait) so it can tear down the session and UIA2 within the timeout.

4. **If you see “UIA2 server has not been terminated”**  
   After the run, run the recovery steps (or script) before the next run so UIA2 and the app are in a clean state.

---

## Stale session ID (e.g. after restarting Appium)

If you see **`NoSuchDriverError: A session is either terminated or not started`** and requests still go to an old session ID (e.g. `50e20766-...`) after you restarted Appium:

- **Appium** no longer has that session (restart cleared it).
- The **client** (e.g. Appium MCP in Cursor, or another tool) is still using the old session ID.

**Fix — reset the client:**

1. **If using Appium MCP in Cursor:**  
   - Use the MCP **delete_session** tool (so the client drops the old session).  
   - Then use **create_session** again to start a new session.  
   - If the error continues, **restart the MCP server**: Cursor → Settings → MCP → find "Appium" / "appium-mcp" → Restart (or Disable then Enable).  
   - Last resort: **restart Cursor** so no process keeps the old session ID.

2. **If using a test run (Maven/TestNG):**  
   Start a **new** test run; it will create a new session. Do not reuse a runner that was started before the Appium restart.

3. **Optional — clear session via API:**  
   From PowerShell (replace `YOUR_SESSION_ID` with the ID in the error):  
   `Invoke-RestMethod -Uri "http://127.0.0.1:4723/session/YOUR_SESSION_ID" -Method Delete`  
   (Appium may respond "invalid session id"; that’s OK — the goal is to have the **client** stop using that ID.)

---

## "As soon as I start Appium" — 404s for old session (e.g. e294cfe4-...)

**What happens:** The Appium MCP keeps the **last session ID in memory**. When you start Appium, it reconnects and immediately sends requests (e.g. `getCurrentPackage`, then `DELETE /session/...`) using that **old** ID. Appium returns 404 because that session does not exist on the new process. Then the client sends `POST /session` and a **new** session is created successfully. So the first two 404s are from the stale ID; the new session that follows is valid.

**Ways to avoid the 404s:**

1. **Start Appium first, then restart MCP (recommended)**  
   Start Appium in a terminal, then in Cursor go to **Settings → MCP**, find the Appium MCP server, and click **Restart**. After restart the MCP has no session; when you use **create_session** it won’t send requests for an old ID.

2. **Clear session before stopping Appium**  
   Before stopping Appium, use the MCP **delete_session** tool in Cursor. Then when you start Appium again, the MCP won’t have a stored session ID.

3. **Ignore the 404s**  
   You can ignore the first two 404s; the following `POST /session` creates a new session and everything works.

---

## Automation stuck at start (instrumentation dead, tests skip then "Could not start a new session")

**What happens:** During a run, UiAutomator2 instrumentation crashes (e.g. mid-suite). All remaining tests in that suite skip with "instrumentation process is not running". When the next suite starts, setup tries to create a **fresh session** but `initDriver()` fails with "Could not start a new session" because the device still has crashed UIA2 processes.

**In-code recovery (since this fix):** Before creating a new session after a crash, the test framework now runs **ADB recovery** automatically: it force-stops `io.appium.uiautomator2.server`, `io.appium.uiautomator2.server.test`, and `io.appium.settings`, then launches the app. That happens in `DriverManager.recoverFromInstrumentationCrash()`, `ensureAppRunning()` when re-creating the session, and `recoverSession()`. So the next suite should get a clean device and a new session without manual steps.

**Requirements for in-code recovery:** `adb` must be on PATH, or set `ANDROID_HOME` to your Android SDK root. For a device other than `emulator-5554`, set `ADB_DEVICE` to your device id.

**If automation is still stuck:** Run the recovery script manually, then start Appium and re-run tests with `NO_RESET=1`:

```bat
scripts\appium-recover-and-launch.cmd
```

Then start Appium and run your tests again.

---

## Quick reference

| Problem | Action |
|--------|--------|
| Instrumentation cannot be initialized | Run recovery script or step 2 above, then start Appium and run tests with `NO_RESET=1`. |
| Automation stuck at start; "Could not start a new session" after instrumentation dead | In-code ADB recovery runs automatically; if it still fails, run `scripts\appium-recover-and-launch.cmd`, start Appium, re-run with `NO_RESET=1`. |
| Device stuck on launcher | `adb -s emulator-5554 shell am start -n com.finosauras.finosauras/.MainActivity` then run tests with noReset. |
| UIA2 server not terminated | After stopping Appium, run `adb shell am force-stop io.appium.uiautomator2.server` and `...server.test`, then relaunch app and Appium. |
| Same "session terminated" after restarting Appium | Client still has old session ID → use MCP delete_session + create_session, or restart MCP / Cursor. |
| 404s (e294cfe4-...) as soon as Appium starts | MCP reusing old session ID → start Appium, then restart Appium MCP in Cursor; or call delete_session before stopping Appium. |

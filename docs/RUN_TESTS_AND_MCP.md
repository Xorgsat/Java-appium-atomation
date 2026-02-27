# Run All Tests and MCP

## Prerequisites

- **Appium** server running (`appium` in a terminal).
- **Emulator or device** with the app installed (e.g. `emulator-5554`).
- Optional: run **`scripts\appium-recover-and-launch.cmd`** if you had an instrumentation crash, then start Appium again.

---

## Run all tests

### Option A: CMD (recommended)

From the project root in **Command Prompt**:

```cmd
set NO_RESET=1
run-all-tests.cmd all
```

Other suites:

```cmd
run-all-tests.cmd positive
run-all-tests.cmd e2e
run-all-tests.cmd negative
```

### Option B: PowerShell

From the project root in **PowerShell** (quote the `-D` arguments):

```powershell
.\mvnw.cmd test "-Dsuite=testng.xml" "-DnoReset=true"
```

Positive only (faster):

```powershell
.\mvnw.cmd test "-Dsuite=testng-positive.xml" "-DnoReset=true"
```

---

## MCP

The **Appium MCP** server (`appium-mcp`) in Cursor gives you tools like:

- `appium_screenshot` – take a screenshot of the current screen.
- `appium_get_page_source` – get the UI hierarchy (element capture).
- `appium_click`, `appium_find_element`, etc. – interact with the app.

**Important:** MCP tools use their **own** Appium session. So:

1. **Either** run the test suite (Maven/TestNG creates its own session and runs tests),  
2. **Or** use MCP to drive/inspect the app in a separate session.

Do **not** run the full suite and MCP against the same device at the same time (one session per device).

**Typical flow:**

- Start Appium → start emulator → run tests with the commands above.
- To **debug** a failure: stop the test run, run `scripts\appium-recover-and-launch.cmd`, start Appium again, then use MCP in Cursor to create a session and use screenshot / page source / click on the same device.

---

## One-liner summary

| Goal              | Command (CMD)                | Command (PowerShell)                                      |
|-------------------|-----------------------------|-----------------------------------------------------------|
| Run all suites    | `set NO_RESET=1` then `run-all-tests.cmd all` | `.\mvnw.cmd test "-Dsuite=testng.xml" "-DnoReset=true"`   |
| Run positive only| `run-all-tests.cmd positive` | `.\mvnw.cmd test "-Dsuite=testng-positive.xml" "-DnoReset=true"` |
| MCP               | Use Cursor with Appium MCP enabled; use tools on a separate session when tests are not running. | Same. |

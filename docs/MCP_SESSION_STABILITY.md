# MCP and Java Session Stability (App Launching and Closing)

## What was observed via MCP

- **create_session** sometimes fails with: `instrumentation process is not running (probably crashed)`.
- After a session is created, some commands (e.g. **get page source**) can succeed while the next (e.g. **screenshot**) fails with the same instrumentation error — so the crash happens intermittently during the session.
- From the device, the app can appear to **launch and then close** (or become unresponsive) when:
  1. A new session is created and the previous one is replaced (only one session per server).
  2. UiAutomator2 instrumentation crashes (app may stay on screen but automation commands fail).

## Causes

1. **Full reset every session** — Reinstalling/clearing the app each time stresses the device and can trigger instrumentation crashes right after session start.
2. **Two clients using the same server** — MCP and Java tests both talking to the same Appium server/device; when one creates or quits a session, the other sees the app “launch” or “close”.
3. **Timing** — The first command after session create (e.g. `/appium/settings` or screenshot) can run before the instrumentation is ready, causing a crash or error.

## Fixes applied

### 1. Java: `noReset` option

In **Capabilities.java**:

- **NO_RESET=true** or **NO_RESET=1** or **MCP_MODE=true/1** (env) or **-DnoReset=true** or **-DnoReset=1** (system property) sets `noReset(true)`.
- The app is not reinstalled or fully reset each session, which reduces instrumentation crashes and repeated launch/close.

Use for:

- Local runs when the app keeps launching and closing.
- When using MCP for diagnosis (run Java with `NO_RESET=true` so sessions stay stable).

### 2. PreFlight no longer closes the session

**PreFlightCheck** no longer calls `closeDriver()` after creating the driver. The app stays open for the first test class instead of launching once and then closing.

### 3. MCP: create with `noReset: true`

When creating a session via MCP, always pass:

```json
"capabilities": {
  "appium:noReset": true,
  "appium:newCommandTimeout": 300,
  ...
}
```

So the app is not reinstalled and the session is more stable.

### 4. Only one session at a time

- Use **either** MCP **or** Java tests against the same Appium server/device at a time.
- If you need to switch, call **delete_session** in MCP before starting Java (or let the Java run own the session and avoid creating an MCP session at the same time).

### 5. If instrumentation crashes

- **MCP**: Call **delete_session**, then **create_session** again with `noReset: true`. Retry once if needed.
- **Java**: Listeners already recreate the session when possible; using **NO_RESET=true** reduces how often this is needed.

## Quick reference

| Goal                         | Action |
|-----------------------------|--------|
| Stable MCP session           | create_session with `appium:noReset: true` |
| Stable Java runs             | Run with `NO_RESET=true` or `MCP_MODE=true` or `-DnoReset=true` |
| App not closing after PreFlight | Done: PreFlight no longer calls closeDriver() |
| Instrumentation error in MCP | delete_session → create_session (noReset: true) |

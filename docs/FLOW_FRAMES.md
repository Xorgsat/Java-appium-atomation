# Flow reference (video frames)

Pre-requisite verification in tests should align with the app flow. Screen states are documented from the reference frames in `ezgif-40d80cbde6b5ef22-jpg`:

| Segment      | Frames        | Duration   | Description |
|-------------|---------------|------------|-------------|
| First 60s   | frame-001 …   | 0–60 s     | Opening flow |
| Second 60s  | frame-001(1) …| 60–120 s   | Next segment |
| Third 60s   | frame-001(2) …| 120–180 s  | Third segment |
| Fourth 60s  | frame-001(4) …| 180–240 s  | Fourth segment |
| Last seconds| frame-001(3) …| 240 s+     | Final segment |

Tests must **verify they are on the correct screen** before acting. After a crash or restart, the app loads on the default screen (Trades); use `ScreenPrerequisites` to recover.

- **All section test classes** (TradesTest, MarketTest, NewsTest, OpinionTest, AdvisorsTest) use a `@BeforeMethod` that runs before every test: it calls `ensureInApp()` then `ensureOnXxxTab()` for that class. So if the app crashed during an Advisors test and restarted on Trades, the next test’s BeforeMethod will navigate back to Advisors before the test runs.
- Filter-modal tests additionally use `ensurePrerequisitesForXxxFilterModal()` so the modal is open before interacting with it.

When debugging prerequisite failures, use MCP (e.g. Appium MCP `appium_screenshot`, `appium_get_page_source`) to capture the current screen state.

---

## Recovery after crash: we do not re-run previous tests

When a **button inside a modal** (e.g. in a section’s filter modal) **navigates to a different page**, and the app **crashes before that action**, we do **not** “go back 5 (or N) tests” to re-establish state.

- **Pattern:** Each test is responsible for its own **pre-requisites**. At the start of the test we ensure the exact state we need (correct tab, modal open if needed), then perform the action (e.g. tap the button that goes to the other page).
- **On retry:** If the test is re-run (e.g. after a crash or suite re-run), the same test runs again. Its first step is again “ensure pre-requisites” (e.g. `ensurePrerequisitesForTradesFilterModal()`), which in a few steps gets us to “correct section + modal open” without executing any other tests.
- **Example — “Tap button in Trades filter modal that opens another page”:**
  1. Start of test: `ScreenPrerequisites.ensurePrerequisitesForTradesFilterModal()` → in app, on Trades, modal open.
  2. Test: tap the button that navigates to the other page; assert on the new page.
  3. If the app had crashed before step 2, on retry we run the same test; step 1 again opens the tab and the modal, then step 2 runs.

So recovery is **state-based** (bring the app to the required screen/modal) via `ScreenPrerequisites` and related helpers, not **test-order-based** (re-running the previous N tests).

---

## Suite-to-suite: app closed so next suite starts clean

When one **test suite** (e.g. TradesTest) finishes and the **next suite** (e.g. MarketTest) starts:

- **Problem:** `driver.quit()` in teardown ends the Appium session but often **does not** kill the app process on the device, so the app can stay open.
- **Handling:** In `SharedSetup.teardown()` we now:
  1. **Terminate the app** (`DriverManager.terminateApp()`) so the app is closed on the device.
  2. **Close the driver** (`DriverManager.closeDriver()`) so the session is destroyed and `driver` is set to `null`.

When the **next suite’s** `@BeforeClass` runs, `setupWithAuth()` → `ensureAppRunning()` sees `driver == null`, creates a **new session** via `initDriver()`, then **activates the app** so the app launches fresh for that suite. So each suite starts with a clean app launch instead of reusing whatever screen the previous suite left.

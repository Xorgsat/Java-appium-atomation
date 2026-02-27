# Screenshots + Element Discovery After Each Test — Expand Coverage

## What’s in place

- **After every test** (pass, fail, or skip):
  1. **Screenshot** — saved under `./screenshots/<TestClassSimpleName>/<testMethodName>_<PASS|FAIL|SKIP>.png`
  2. **Element dump** — all testable elements on the current page (content-desc, resource-id, text) saved under `./element_dumps/<TestClassSimpleName>/<testMethodName>_<PASS|FAIL|SKIP>_elements.txt`

So for each test you get both a **screenshot** (what the user sees) and a **list of elements** (what can be asserted), so you know for sure what to test and can increase coverage.

- **Examples:**
  - `screenshots/TradesTest/TRADES_001_shouldVerifyTradesTabVisible_PASS.png`
  - `element_dumps/TradesTest/TRADES_001_shouldVerifyTradesTabVisible_PASS_elements.txt`
- Screenshots are also attached to the **Extent report** (`target/extent-report.html`) for each test.

---

## How to use screenshots to expand test cases

### 1. Run the suite in headed mode (recommended) and open outputs

**Headed mode** (emulator/device visible so you can watch and debug):

1. Start **Appium** (e.g. `appium` in a terminal) and ensure an **Android emulator or device** is connected.
2. Then run:

```powershell
.\scripts\run-headed.ps1
```

By default the script runs with **speed run** on: long waits (e.g. 1 min in background) are shortened so the suite finishes faster. For full waits use `.\scripts\run-headed.ps1 "-DspeedRun=false"`. You can also set `-DspeedRun=true` or env `RUN_FAST=true` when running `mvnw.cmd test` for faster runs.

If the driver does not initialize (e.g. Appium not running), tests may be skipped and screenshots/element dumps will not be produced. See README troubleshooting.

Or headless:

```bash
.\mvnw.cmd test
```

Then:

- **Screenshots:** `screenshots/` — one subfolder per test class (e.g. `TradesTest`, `MarketTest`, `DashboardTest`).
- **Element dumps:** `element_dumps/` — same structure; each `*_elements.txt` lists all content-desc, resource-id, and text values on that screen.
- **Coverage summary:** After the run, generate a short report that ties screenshots + elements to coverage suggestions:

```bash
python scripts/coverage-from-screenshots-and-elements.py
```

This prints (and writes to `target/coverage-expansion-report.txt`) a summary of screenshots and element dumps per class and concrete steps to increase coverage.

### 2. Review screenshots and element dumps by test class

- Open a class folder in both `screenshots/` and `element_dumps/` (e.g. `TradesTest`).
- **Screenshot** = final UI state after that test (or at failure).
- **Element dump** = all testable elements on that screen (content-desc, resource-id, text).
- Use them together to:
  - See exactly what the app showed and which elements were present.
  - Spot elements that appear in the dump but are not asserted in the test — add assertions.
  - Spot flows or screens that have no test yet — add new test methods.

### 3. Add or extend test cases from what you see

For each screenshot you review:

1. **New assertions**
   - If you see a visible element (label, button, value) that isn’t asserted yet, add a check in the same test (or a dedicated test) using existing page/selectors or new ones.
2. **New test methods**
   - If you see a flow or screen that has no test yet (e.g. a new dialog, tab, or state), add a new `@Test` that navigates to that state and asserts the key elements; the next run will produce a new screenshot for it.
3. **Locators / selectors**
   - If the UI has changed and a test fails, use the `*_FAIL.png` screenshot to see the actual screen and adjust selectors or steps.
4. **Regression**
   - Compare screenshots across runs (e.g. `TradesTest` before/after a change) to spot unintended UI changes.

### 4. Naming and organization

- **Class folder** = scope (e.g. all Trades tab tests).
- **File name** = `<method>_PASS|FAIL|SKIP` so you can map back to the test method and outcome.
- Use **PASS** screenshots as the “expected state” reference when adding new assertions or tests for that step.

### 5. Expansion already done from element dumps

From the first pass over element dumps we added:

- **MainNavPage:** `mainScreenResourceId`, `tradeScreenResourceId` (from resource-id `main_screen`, `trade_screen` in dumps) — used as fallbacks when content-desc varies.
- **DashboardTest:** `E2E_087` now also checks `mainScreenResourceId` / `tradeScreenResourceId` for dashboard visibility. (A separate “key elements from dump” test was removed as duplicate of E2E_085, E2E_086, E2E_093.)
- **TradesTest:** Trade card elements (See Trade Details, R:R, By:) are covered by TRADES_031, TRADES_033, TRADES_036. **Filters:** `TRADES_applyEachFilterOneByOneAndVerify` applies **All, Open, Closed, Relevant, Recent** one by one and verifies content after each.
- **MarketTest:** `MKT_applyEachMarketSubTabAndVerify` applies **Trending Stocks, Trending Sectors, Watchlist** one by one and verifies each.

Re-run the suite (headed: `.\scripts\run-headed.ps1` or `.\mvnw.cmd test "-Dheadless=false"`) then `python scripts/coverage-from-screenshots-and-elements.py` to refresh the report. For **100% coverage**, use each `*_elements.txt` to add selectors and assertions for every visible element and add tests for every flow.

### 6. Optional: keep a subset in version control

- `screenshots/` is in `.gitignore` by default so runs don’t clutter the repo.
- If you want to keep a few “reference” screenshots (e.g. for a specific flow), copy them to a folder like `docs/screenshot-refs/` and commit those; the doc can point to them as examples for expanding tests.

---

## Technical details

- **Listener:** `com.automation.listeners.TestListener` (used by `testng-positive.xml`). After each test it calls:
  - `Actions.takeScreenshotInDir(classFolder, methodName_status)` → screenshot
  - `ElementDiscoveryHelper.captureElementsForTest(classFolder, methodName_status)` → element dump (parses page source for content-desc, resource-id, text).
- **Helpers:** `Actions.takeScreenshotInDir()` in `Actions.java`; `ElementDiscoveryHelper.captureElementsForTest()` in `ElementDiscoveryHelper.java`.
- Screenshot and element-capture failures are non-fatal (logged only); the test result is unchanged.
- **Post-run tool:** `scripts/coverage-from-screenshots-and-elements.py` — run after tests to list screenshots + element dumps and get coverage-expansion suggestions; report is also written to `target/coverage-expansion-report.txt`.

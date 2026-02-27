# Enterprise Mobile Automation Framework

This document describes the enterprise-grade additions (Sections 1–12) and how to use them.

## Section 1: Test Type Coverage Audit

- **Script:** `python scripts/coverage-audit.py`
- **Output:** `target/coverage-matrix.txt`, `target/coverage-gaps.txt`
- **Doc:** `docs/COVERAGE_MATRIX.md`
- Categorizes tests into Smoke, Positive, Negative, Boundary, E2E, UI/Data/API, Offline, Security. Highlights missing types.

## Section 2: Application State Guardian

- **Class:** `com.automation.helpers.AppStateGuardian`
- **Usage:** Call before every action:
  - `AppStateGuardian.guardBeforeAction("MainNav", () -> MainNavPage.isAt(DriverManager.getDriver()))`
  - Or `AppStateGuardian.assertOnMainNavOrFail()` to hard-fail if not on expected screen.
- Validates: driver session, app in foreground, correct package, no crash, correct screen (isAt).
- Recovery: `AppStateGuardian.recoverAppIfNeeded()` then re-login/navigate as needed.

## Section 3: Screen Identity (isAt)

- Every Page Object implements `static boolean isAt(AndroidDriver driver)`.
- Before performing an action: verify expected page; if false → fail with clear message.
- After navigation: validate unique element of target page; validate previous page element disappeared.

## Section 4: UI State Change Validation

- **Classes:** `UIStateSnapshot`, `ElementSnapshotComparator`
- Capture snapshot before action, after action; compare. If no measurable change when change expected → fail.
- **Usage:** Use `ActionWrapper.performActionAndValidate(...)` which does this automatically.

## Section 5: Screenshot Intelligence

- **Class:** `ScreenshotComparator`
- Capture hash (e.g. SHA-256) before and after action. If identical when change expected → flag failure.
- `ScreenshotComparator.hashFile(path)` for hashing; compare hashes and call `assertScreenshotChangedWhenExpected(...)` when needed.

## Section 6: Data Validation Engine

- **Class:** `DataValidator`
- Methods: `assertUiEqualsExpected`, `assertUiContains`, `assertNotNull`, `assertLengthInRange`, `isNumericString`.
- Data Coverage % = (Validated Data Fields / Total Data Fields Present) * 100 — computed in reporting.

## Section 7: Element Coverage Engine

- **Script:** `python scripts/element-coverage-engine.py`
- **Output:** `target/element-coverage-report.txt`
- Builds element set per screen from element_dumps; compares with selectors used in code. Element Coverage % = (Unique Elements Interacted / Total Unique Elements Logged) * 100.

## Section 8: False Positive Detection

- **Rules:** Flag tests where: action executed but no state change; screenshot but no assertion; API called but response not validated; form submitted but no success/error validation; same screen after navigation.
- Use `ActionWrapper.performActionAndValidate` with `expectStateChange=true` and add explicit assertions (Assert.assertTrue, DataValidator.*) in every test.

## Section 9: Advanced Negative Scenarios

- Add or auto-generate: empty input, invalid format, over-length, special characters, SQL injection simulation, network drop mid-transaction, permission denial, app background during action, crash recovery, session timeout.
- See `target/coverage-gaps.txt` for suggested missing tests.

## Section 10: Framework Hardening

- **BaseTest:** `com.automation.tests.BaseTest` (setupWithAuth / teardown).
- **DriverManager:** Single driver, ensureAppRunning, recoverSession.
- **AppStateGuardian:** See Section 2.
- **WaitUtility:** Explicit waits only — `WaitUtility.waitForVisible(selector, timeoutMs)`.
- **ActionWrapper:** `performActionAndValidate(pageName, isAtSupplier, action, expectStateChange)`.
- **UIStateSnapshot / ElementSnapshotComparator / ScreenshotComparator / DataValidator:** See Sections 4, 5, 6.
- **RetryAnalyzer:** `com.automation.tests.RetryAnalyzer` (use @Test(retryAnalyzer = RetryAnalyzer.class)).
- **Screenshot on failure:** TestListener (listeners package) captures screenshot and element dump after every test (PASS/FAIL/SKIP).
- **Remove:** Prefer WaitUtility over Thread.sleep where condition-based wait is possible; avoid weak XPath (prefer accessibility id); no cross-page element search (assert on correct screen first).

## Section 11: Coverage Reporting

- **Script:** `python scripts/enterprise-coverage-report.py`
- **Output:** `target/enterprise-coverage-report.txt`
- Metrics: Feature Coverage %, Element Coverage %, Data Coverage %, Negative Coverage %, Regression Confidence Score, False Positive Risk Score.
- Run after tests and after `coverage-audit.py` for best Feature %.

## Section 12: Requirement Traceability Matrix (RTM)

- **Doc:** `docs/RTM.md`
- Format: Feature → Requirement → Test Case → Coverage Type → Risk Level → Status.
- Uncovered requirements are listed with suggested tests.

## Quick Commands

```bash
# Run tests (headed)
.\scripts\run-headed.ps1
# or
mvnw.cmd test -Dsuite=testng-positive.xml

# Coverage audit (matrix + gaps)
python scripts/coverage-audit.py

# Element coverage
python scripts/element-coverage-engine.py

# Enterprise coverage report
python scripts/enterprise-coverage-report.py

# Existing screenshot/element summary
python scripts/coverage-from-screenshots-and-elements.py
```

## Using Guardian and isAt in a test

```java
// Before critical action on Main screen
AppStateGuardian.assertOnMainNavOrFail();
Actions.tap(MainNavPage.tradesTab);

// Or with state change validation
ActionWrapper.performActionAndValidate(
    "MainNav",
    () -> MainNavPage.isAt(DriverManager.getDriver()),
    () -> Actions.tap(MainNavPage.tradesTab),
    true  // expect UI state to change
);
```

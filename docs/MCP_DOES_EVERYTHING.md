# MCP Server — Full Automation (Do Everything)

The **Appium MCP server** handles the full mobile test flow: session, app launch, onboarding, login, dashboard, and all tabs. Use it for running UI flows, debugging failures, and validating locators without running the Java suite.

---

## What the MCP Server Does

| Step | MCP tools used | Covers |
|------|-----------------|--------|
| **1. Session** | `create_session` | App launch (E2E-002, E2E-004) |
| **2. Onboarding** | `appium_find_element` + `appium_click` (English → Get Started → Proceed) | OnboardingTest (E2E-016–E2E-027) |
| **3. Login** | `appium_find_element`, `appium_set_value`, `appium_click` (phone → Get OTP → OTP → Submit) | LoginTest (E2E-036–E2E-052) |
| **4. Dashboard tabs** | `appium_find_element` + `appium_click` (Trades, Trending, News, Opinions, Advisors) | DashboardTest, positive tab smoke |
| **5. Verify** | `appium_get_page_source`, `appium_screenshot` | State check and failure debugging |

**On any failure:** Use `appium_screenshot` and `appium_get_page_source` from MCP to inspect the screen and fix locators or waits in the Java project.

---

## Run Full Flow via MCP (No Java)

1. Start **Appium server** and **emulator**; install the app.
2. In Cursor/Agent, ask to **run automation with MCP** or **run all test cases with MCP**.
3. The agent will:
   - Call `create_session` (Android, your app, UiAutomator2).
   - Run onboarding (English → Get Started → Proceed).
   - Run login (phone 8849537111 → Get OTP → OTP 123456 → Submit).
   - Click all five tabs (Trades, Trending, News, Opinions, Advisors).
   - Capture page source and screenshot at the end.
4. Session stays active until you call **delete_session** or close the Session Dashboard.

---

## Run Java Suites (Positive, E2E, Negative)

The **MCP server does not run Maven**. To run the full Java test suite (positive, e2e, negative), use the project root in a terminal:

```bash
# From project root: c:\Satyam\app-test - Copy

# Positive + E2E (default suite)
.\mvnw.cmd test

# E2E only
.\mvnw.cmd test -Dsuite=testng-e2e.xml

# Negative only
.\mvnw.cmd test -Dsuite=testng-negative.xml

# Full diagnostic (positive + e2e + negative + security)
.\mvnw.cmd test -Dsuite=testng-diagnostic.xml
```

If `mvn` is in your PATH you can use `mvn test -Dsuite=...` instead of `.\mvnw.cmd test -Dsuite=...`.

---

## What’s Already Fixed (From MCP + Code Review)

- **Stability:** Explicit wait for login screen after onboarding; OTP screen wait; phone field by id; `retryOnStale` in `enterText`.
- **Locators:** Accessibility id first for Get Started, Proceed, Get OTP, Submit, tabs; News/Market flaky tests use `tryDismissOverlay` and fallbacks.
- **Retry:** `RetryAnnotationTransformer` applies `RetryAnalyzer` (2 retries) to all tests in positive, e2e, negative, and diagnostic suites.
- **Suites:** `testng-negative.xml` added for negative-only runs; all suite XMLs use the same listeners (TestListener, DebugListener, RetryAnnotationTransformer).

---

## Summary

- **MCP server:** Covers **session + full UI flow** (launch → onboarding → login → all tabs) and **failure debugging** (screenshot + page source). It does everything that can be done via Appium MCP tools.
- **Java/Maven:** Use **mvnw** (or mvn) with the suite property to run **positive**, **e2e**, **negative**, or **diagnostic** TestNG suites. The MCP does not execute Maven; run these commands locally for full Java test coverage.

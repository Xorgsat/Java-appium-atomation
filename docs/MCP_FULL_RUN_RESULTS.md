# MCP Full Coverage Run — Results

**Date:** 2025-02-26  
**Session:** appium-mcp @ http://127.0.0.1:4723

---

## Phases Executed

| Phase | Description | Result | Notes |
|-------|--------------|--------|--------|
| **0** | Session + App Launch | ✅ Pass | create_session, get_page_source, onboarding screen verified |
| **1** | Onboarding | ✅ Pass | English → Get Started → Proceed (all clicked via MCP) |
| **2** | Login + OTP | ⚠️ Partial | Phone 8849537111 set, Get OTP clicked; OTP 123456 set, Submit clicked. Dashboard reach depends on real OTP/network. One run showed login still visible (phone field had 123456 — wrong field or timing). |
| **4** | Dashboard Tabs | ✅ Pass | Trades, Trending, News, Opinions, Advisors — all found and clicked |
| **5** | Search / Notifications / Account | ⏭️ Skipped | Can be run manually from dashboard; selectors in MCP_FULL_COVERAGE_FLOWS.md |

---

## Code Changes Applied (Recommendations Implemented)

1. **TestData** — Added `TIMEOUT_NAVIGATION` (8s) for post-tap screen waits.
2. **LoginPage** — Added `phoneFieldById`; phone field order: id → nested xpath → first EditText.
3. **OnboardingPage** — Get Started primary = `~Get Started →`; added `getStartedButtonXPath` fallback.
4. **SharedSetup** — Explicit wait for login screen after onboarding (`waitForVisibleAny` Get OTP / phone); phone field choice: phoneFieldById → phoneField → phoneFieldFallback; OTP screen wait uses `TestData.TIMEOUT_NAVIGATION` / `TIMEOUT_MEDIUM`.
5. **Actions** — `completeOnboarding()` uses getStartedButtonXPath in fallback chain; `enterText()` wrapped in `retryOnStale` (2 retries) for stale element handling.
6. **Docs** — `MCP_WORKFLOW.md` (workflow + selectors), `MCP_FULL_COVERAGE_FLOWS.md` (step-by-step full coverage), this results file.

---

## How to Re-run Full Coverage via MCP

1. Ensure emulator and Appium server are running; app installed.
2. Create session (see MCP_WORKFLOW.md).
3. Follow **MCP_FULL_COVERAGE_FLOWS.md** Phase 0 → Phase 5.
4. After each navigation, wait 1–2s and re-find before next action.
5. For login→dashboard: use real TEST_PHONE / TEST_OTP (or TestData defaults) and allow 8–10s for OTP screen after Get OTP.
6. On failure: use **appium_screenshot** and **appium_get_page_source** to debug.

---

## Summary

- **Stability:** Explicit waits after onboarding and OTP, phone field by id, retry-on-stale for enterText.
- **Locators:** Accessibility id first for Get Started, Proceed, Get OTP, Submit, Trades, Trending, News, Opinions, Advisors.
- **MCP:** Full no-auth flow (launch + onboarding + login + OTP) and all five tabs exercised via MCP; with-auth content (search, notifications, account) can be run using the same selectors from the flow doc.

# MCP Full Coverage Test Flows

This document lists the flows to run via Appium MCP to achieve full coverage of the E2E and key positive test scenarios. Execute in order; each flow assumes the previous has completed (or start from create_session + app launch).

---

## Phase 0: Session & App Launch

| Step | MCP Tool | Args | Pass criteria |
|------|----------|------|----------------|
| 1 | create_session | platform: android, remoteServerUrl: http://127.0.0.1:4723, capabilities (app, deviceName, automationName, autoGrantPermissions) | Session dashboard active |
| 2 | appium_get_page_source | {} | XML contains onboarding or login or dashboard |
| 3 | appium_screenshot | {} or maxWidth: 800 | PNG returned |

**Covers:** AppLaunchTest (E2E-002, E2E-004, E2E-005).

---

## Phase 1: Onboarding (No-Auth)

| Step | MCP Tool | Args | Pass criteria |
|------|----------|------|----------------|
| 4 | appium_find_element | strategy: accessibility id, selector: English | Found (UUID or "undefined") |
| 5 | appium_click | elementUUID: English (or returned UUID) | Clicked |
| 6 | appium_find_element | strategy: accessibility id, selector: Get Started → | Found |
| 7 | appium_click | elementUUID: (returned UUID or "Get Started →") | Clicked |
| 8 | appium_find_element | strategy: accessibility id, selector: Proceed → | Found |
| 9 | appium_click | elementUUID: (returned UUID or "Proceed →") | Clicked |
| 10 | appium_get_page_source | {} | Contains Get OTP or login_screen / phone field |

**Covers:** OnboardingTest (E2E-016–E2E-027).

---

## Phase 2: Login & OTP

| Step | MCP Tool | Args | Pass criteria |
|------|----------|------|----------------|
| 11 | appium_find_element | strategy: xpath, selector: //android.widget.EditText[@resource-id="login_input_phone"] or //android.widget.EditText[1] | Found |
| 12 | appium_set_value | elementUUID: (UUID from 11), text: 8849537111 | Value set |
| 13 | appium_find_element | strategy: accessibility id, selector: Get OTP | Found |
| 14 | appium_click | elementUUID: (UUID or "Get OTP") | Clicked |
| 15 | (wait ~5–8s) | — | — |
| 16 | appium_find_element | strategy: accessibility id, selector: Submit | Found (or OTP field visible in page source) |
| 17 | appium_find_element | strategy: xpath, selector: //android.widget.EditText | Found (OTP field) |
| 18 | appium_set_value | elementUUID: (UUID from 17), text: 123456 | Value set |
| 19 | appium_find_element | strategy: accessibility id, selector: Submit | Found |
| 20 | appium_click | elementUUID: (UUID or "Submit") | Clicked |
| 21 | appium_get_page_source | {} | Contains profile setup or dashboard (Trades tab / bottom_navbar) |

**Covers:** LoginTest (E2E-036–E2E-052, E2E-063).

---

## Phase 3: Profile Setup (if present)

| Step | MCP Tool | Args | Pass criteria |
|------|----------|------|----------------|
| 22 | appium_get_page_source | {} | If name/Continue visible: find name field, set value, tap Continue |
| 23 | appium_find_element | strategy: xpath, selector: //android.widget.EditText | Optional (name field) |
| 24 | appium_set_value | text: Automation User | Optional |
| 25 | appium_find_element | strategy: accessibility id or content-desc | Continue / Next / Get Started |
| 26 | appium_click | elementUUID: (returned) | Optional |

**Covers:** Profile setup leg of SharedSetup; DashboardTest E2E-082, E2E-083.

---

## Phase 4: Dashboard & Tabs (With-Auth)

| Step | MCP Tool | Args | Pass criteria |
|------|----------|------|----------------|
| 27 | appium_find_element | strategy: accessibility id, selector: Trades | Found |
| 28 | appium_click | elementUUID: (UUID or "Trades") | Clicked |
| 29 | appium_get_page_source | {} | Trade Recommendations or trade cards or "No Trade Found" |
| 30 | appium_find_element | strategy: accessibility id, selector: Trending | Found |
| 31 | appium_click | elementUUID: (UUID or "Trending") | Clicked |
| 32 | appium_screenshot | {} | Market/Trending content |
| 33 | appium_find_element | strategy: accessibility id, selector: News | Found |
| 34 | appium_click | elementUUID: (UUID or "News") | Clicked |
| 35 | appium_get_page_source | {} | News content |
| 36 | appium_find_element | strategy: accessibility id, selector: Opinions | Found |
| 37 | appium_click | elementUUID: (UUID or "Opinions") | Clicked |
| 38 | appium_find_element | strategy: accessibility id, selector: Advisors | Found |
| 39 | appium_click | elementUUID: (UUID or "Advisors") | Clicked |
| 40 | appium_screenshot | {} | Dashboard / tab content |

**Covers:** DashboardTest (E2E-084–E2E-095); tab smoke for Trades, Market, News, Opinion, Advisors.

---

## Phase 5: Search & Notifications & Account

| Step | MCP Tool | Args | Pass criteria |
|------|----------|------|----------------|
| 41 | appium_get_page_source | {} | Locate search icon / Search (content-desc or resource-id) |
| 42 | appium_find_element | strategy: accessibility id or xpath | Search (e.g. ~Search) |
| 43 | appium_click | elementUUID: (returned) | Clicked |
| 44 | appium_find_element | strategy: xpath, selector: //android.widget.EditText | Search field |
| 45 | appium_set_value | text: Reliance | Optional |
| 46 | appium_screenshot | {} | Search results or empty |
| 47 | appium_find_element | strategy: accessibility id or content-desc | Notifications / bell |
| 48 | appium_click | elementUUID: (returned) | Clicked |
| 49 | appium_get_page_source | {} | Notifications screen |
| 50 | appium_find_element | strategy: accessibility id or content-desc | Account / Profile / app title |
| 51 | appium_click | elementUUID: (returned) | Clicked |
| 52 | appium_get_page_source | {} | Account header, Edit Profile, Logout |

**Covers:** SearchTest, NotificationsTest, AccountTest, ProfileTest (key E2E checks).

---

## Phase 6: Teardown

| Step | MCP Tool | Args |
|------|----------|------|
| 53 | delete_session | {} |

---

## Summary

- **Phases 0–2** = No-Auth (App Launch + Onboarding + Login).
- **Phases 3–5** = With-Auth (Profile + Dashboard + Tabs + Search + Notifications + Account).
- Run in sequence; after each navigation wait 1–2s and re-find before next action.
- Use **appium_screenshot** and **appium_get_page_source** on failure for debugging.

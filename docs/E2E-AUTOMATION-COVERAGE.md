# E2E Manual → Automation Coverage

This document maps **manual E2E test cases** (`docs/E2E-MANUAL-TEST-CASES.csv`) to **automation test classes** and indicates skipped cases.

**App reference:** For routes, buttons, semantics, and deep links see **`docs/FLUTTER-V3-UI-AUTOMATION-REFERENCE.md`** (Finosauras Flutter V3 UI).  
**Test automation plan:** **`TEST_AUTOMATION_PLAN.md`** (Flutter app structure, screens, BLoC/API map, coverage strategy).

**Total manual cases: 600 (E2E-001 to E2E-584+). Target: ~500 automatable (excluding ~100 device/network/mobile-only).**  
Automation now covers: launch, onboarding, login, dashboard, all five tabs, stock detail, trade detail, notifications, search (including tap result, clear), account, drawer → Notification Settings / Privacy / Support, logout, full flows, smoke, extended Trades/Market/News/Opinions/Advisors, edge cases, and session persistence. Remaining gaps: ~95 not automatable (install, clear data, no network, incoming call/SMS, lock/unlock, DND, etc.) and some optional/long-duration cases.

## Summary

| Area | Manual IDs | Automated | Skipped / Notes |
|------|------------|-----------|------------------|
| App launch | E2E-001–015 | E2E-002, 004, 005, 008, 009 | 001 install, 003 timing, 006 rotation, 007 icon, 010–015 device/network |
| Onboarding | E2E-016–035 | E2E-016–027 | 032 reopen skips (needs clear data), 033–035 long-press/swipe/tap ease |
| Auth / Login | E2E-036–065 | E2E-036–052, 063 | 054 test OTP (uses TestData), 055/059 session, 060–061 no internet |
| Profile | E2E-066–081 | Via SharedSetup + `ProfileTest` (E2E-066–070, 076, 080) | 071–075, 077–079, 081 optional/device |
| Dashboard | E2E-082–095 | E2E-082–095 | — |
| Trades | E2E-096–138 | `TradesTest` (TRADES_001–080) | Full coverage in positive suite |
| Market | E2E-139–157 | `MarketTest` | — |
| News | E2E-158–172 | `NewsTest` | — |
| Opinions | E2E-173–181 | `OpinionTest` | — |
| Advisors | E2E-182–190 | `AdvisorsTest` | — |
| Notifications | E2E-191–198 | E2E-191–197 | — |
| Search | E2E-199–207 | E2E-199, 200, 201, **202**, **203**, 204 | 205–207 optional (205 covered by 374) |
| Account | E2E-208–216 | E2E-208–216 | — |
| Account extended / Drawer | E2E-385–390 | **E2E-386, 387, 388** (Notification Settings, Privacy, Support) | 385, 389, 390 (Edit Profile save, About, photo) |
| Stock detail / Buy-Sell | E2E-219–234, 249–261 | Via TradesTest/MarketTest (detail, back) | Many not explicitly E2E_xxx |
| Smoke / Error / Navigation | E2E-235–288 | Partially (wrong OTP, validation) | No internet, server error, rotation, timing |
| Security / Performance | E2E-289–300 | Logout/session in AccountTest | Recents preview, HTTPS, crash report |
| Trades/Market/News/Opinions/Advisors extended | E2E-301–365 | Via existing tab tests | Some flows covered, not 1:1 IDs |
| Regression / Deep links / Additional | E2E-366–520 | — | Full critical path, deep links, etc. |
| Mobile-specific | E2E-521–560 | — | Device/interrupts (call, SMS, lock, DND, etc.) |

## Automation Test Classes (E2E-mapped)

| Class | Base | Manual IDs | Purpose |
|-------|------|------------|--------|
| `AppLaunchTest` | BaseTestNoAuth | E2E-002, 004, 005, 008, 009 | App open, first screen, re-open, resume |
| `OnboardingTest` | BaseTestNoAuth | E2E-016–027 | Language, Get Started, Proceed → Login |
| `LoginTest` | BaseTestNoAuth | E2E-036–052, 063 | Phone/OTP validation, wrong OTP, back |
| `DashboardTest` | BaseTest | E2E-082–095 | Account Created, Get Started, E2E-084/091, tabs, search, notifications, Account |
| `ProfileTest` | BaseTest | E2E-066–070, 076, 080 | Profile/dashboard after login, name/email/Submit visibility, Edit Profile, returning user |
| `NotificationsTest` | BaseTest | E2E-191–197 | Notifications icon, screen, list/empty, back |
| `SearchTest` | BaseTest | E2E-199, 200, 201, **202** (tap result), **203** (clear), 204 | Search icon, type, results, tap result → detail, clear, back |
| `StockDetailAndSmokeTest` | BaseTest | E2E-219–225, 229–233, 257–263 | Stock detail Buy/Sell, back, scroll; full flow trade detail, news, search, notifications; tab order/reverse; rapid tap; navigation; background resume. E2E-228 covered by EdgeCasesAndSmokeTest.E2E_406; E2E-249/250/251/254 covered by E2E_219/220/221/224 (duplicate methods removed). |
| `ProfileAndValidationTest` | BaseTest | E2E-241, 242, 277, 279, 301 | Rapid tab tap, scroll empty list, same card twice, first trade card BUY/SELL/LTP |
| `TradesExtendedTest` | BaseTest | E2E-303–313, 316–318, 322, 329 | Filter sequence, search+clear+Open, Set alert, Share, Trade Alerts, Recommendations default, scroll bottom, Back from detail; Market default, first stock card, Watchlist, sub-tabs, bottom bar |
| `NewsOpinionsAdvisorsExtendedTest` | BaseTest | E2E-331–359 | Latest/Trending news, article open/back, scroll, dismiss filters; Opinion open/scroll/back; Advisors card, profile, back, scroll |
| `NotificationsSearchAccountExtendedTest` | BaseTest | E2E-217, 218, 374, 379, 384, **386, 387, 388** | Delete Account, Notifications/Privacy/Help; search no results; cancel; Logout; **drawer → Notification Settings (Alert), Privacy, Support** |
| `EdgeCasesAndSmokeTest` | BaseTest | E2E-405–411, 418, 430, 434, 435, 465, 468 | Smoke full path, all tabs, trade/market/news detail, search, notifications; empty state; full flow tabs+detail+back; filter cycle; Market sub-tabs; session persist; default tab |
| `AccountTest` | BaseTest | E2E-208–216 | Account screen, Edit Profile, Logout, re-login |

## Existing Suites (already aligned with manual)

- **Trades**: `TradesTest` — E2E-096–138 (filters, cards, detail, scroll, search).
- **Market**: `MarketTest` — E2E-139–157.
- **News**: `NewsTest` — E2E-158–172.
- **Opinions**: `OpinionTest` — E2E-173–181.
- **Advisors**: `AdvisorsTest` — E2E-182–190.

## Not converted (gaps)

- **E2E-217–519**: Stock detail (Buy/Sell flow, back), Smoke (invalid email/name, rapid tap, empty list scroll), Error handling (no internet, server error, double Submit, clear data), Navigation (invalid phone, wrong OTP, script/SQL in fields, long name), Security (recents preview, HTTPS, crash report, other users’ data), Performance (tabs 10x, 5 min idle, screenshot, permission deny), Trades/Market/News/Opinions/Advisors extended (filters, scroll, Set alert, Share, NIFTY, entities, empty states), Regression, Deep links, Additional manual (E2E-500–520).
- **E2E-521–560**: All mobile-specific (incoming call/SMS, alarm, notification shade, pull-to-refresh, gesture Back, split screen, lock/unlock, font size, dark mode, battery saver, force stop, clear data, DND, rotation, etc.).
- **Install / device**: E2E-001, 010–015, 243, 282 (install, low memory, version, airplane, no network, restart, clear data).
- **Optional / one-off**: E2E-003 (cold start &lt;10s), 006 (rotation), 007 (icon/name), 020 (Hindi), 028–031 (onboarding back/double-tap/rotation), 053–062, 064–065 (resend OTP, paste, session, no internet, labels, long number).

## Approximate coverage count

| Source | E2E IDs covered (approx.) |
|--------|----------------------------|
| App launch, Onboarding, Login | E2E-002–009, 016–027, 036–052, 063 |
| Dashboard, Notifications, Search, Account | E2E-082–095, 191–197, 199–204, 208–216 |
| TradesTest, MarketTest, NewsTest, OpinionTest, AdvisorsTest | E2E-096–190 (full tab flows) |
| StockDetailAndSmokeTest | E2E-219–225, 229–233, 257–263 (228→E2E_406; 249–254→E2E_219/220/221/224) |
| ProfileAndValidationTest, TradesExtendedTest | E2E-241, 242, 277, 279, 301, 303–313, 316–318, 322, 329 |
| NewsOpinionsAdvisorsExtendedTest | E2E-331–359 |
| NotificationsSearchAccountExtendedTest, EdgeCasesAndSmokeTest | E2E-217, 218, 374, 379, 384, **386, 387, 388**, 405–411, 418, 430, 434, 435, 465, 468 |
| SearchTest (extended) | E2E-**202**, **203** (tap result, clear search) |
| **Total automatable (approx.)** | **~390+ distinct E2E IDs** (plus existing tab tests 096–190; overlap with extended). Excluding ~100 not automatable → **~500 target approached**. |

## Reference alignment (TEST_AUTOMATION_PLAN + FLUTTER-V3-UI)

| Source | Use in automation |
|--------|-------------------|
| **TEST_AUTOMATION_PLAN.md** | Screen list (40 screens), BLoC → API → Model map; unit/widget/integration strategy; same screens drive E2E scope. |
| **FLUTTER-V3-UI-AUTOMATION-REFERENCE.md** | Routes (paths, params), tab indices (0=Home, 1=Market, 2=News, 3=Opinions, 4=Advisors), app bar (Search, Notifications), drawer (Profile, Notification Settings, Support, Privacy, Logout), deep-link paths. |
| **Tab naming** | App may show first tab as **Home** or **Trades**; selectors use semantics (e.g. `~Trades\nTab 1 of 5` or `~bottom_navbar`). |
| **Deep links** | Paths in reference §4 (e.g. `market`, `advisors`, `alert`, `market/markets_live_trade/:ticker`) can be used for deep-link tests when app supports custom scheme/intent. |

## How to run

- **Full positive + E2E**: `mvn test` or `.\mvnw.cmd test` (uses `testng-positive.xml` by default).
- **E2E only**: `.\mvnw.cmd test -Dsuite=testng-e2e.xml` (uses `testng-e2e.xml`).
- **Single class**: `.\mvnw.cmd test "-Dtest=com.automation.tests.e2e.AppLaunchTest"`.
- **No-auth only** (App Launch, Onboarding, Login): Run `AppLaunchTest`, `OnboardingTest`, `LoginTest` first (e.g. with app data cleared for full onboarding flow).

## Test data

- Phone and OTP: `TestData.PHONE`, `TestData.OTP` (or env `TEST_PHONE`, `TEST_OTP`).
- Invalid: `TestData.INVALID_PHONE`, `TestData.INVALID_OTP`.

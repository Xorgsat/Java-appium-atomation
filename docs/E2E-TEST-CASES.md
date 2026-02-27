# Finosauras (Saras) — E2E Test Case Sheet

**Application:** Finosauras / Saras (Flutter mobile trading app)  
**Platform:** Android  
**Total test cases:** 500+  
**Last updated:** 2026-02-16

---

## Document conventions

| Column | Description |
|--------|-------------|
| **ID** | Unique test case identifier (sequential) |
| **Title** | Short description of the scenario |
| **Preconditions** | State required before execution |
| **Steps** | Numbered actions to perform |
| **Expected result** | What should happen |
| **Priority** | P1 = Critical, P2 = High, P3 = Medium |

**Execution order:** Cases are sequenced by user journey (launch → onboarding → login → profile → tabs → account → logout).

---

## 1. App launch & installation

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-001 | App installs successfully from APK | APK available, device/emulator ready | 1. Install APK. 2. Verify no install error. | App installs without error. | P1 |
| E2E-002 | App launches from launcher | App installed | 1. Tap app icon. | App opens and first screen loads. | P1 |
| E2E-003 | App launches within acceptable time | App not in memory | 1. Cold start app. 2. Measure time to first screen. | First screen visible within 10s. | P1 |
| E2E-004 | App shows splash or loading state on launch | — | 1. Launch app. 2. Observe initial screen. | Splash or loading indicator appears. | P2 |
| E2E-005 | App does not crash on first launch | Fresh install | 1. Launch app. 2. Wait 5s. | No crash; process remains running. | P1 |
| E2E-006 | App respects device orientation on launch | Device supports rotation | 1. Launch in portrait. 2. Rotate to landscape. | UI adapts or retains usable layout. | P2 |
| E2E-007 | App icon and name display correctly | App installed | 1. Open launcher. 2. Locate app. | Correct icon and name shown. | P3 |
| E2E-008 | Multiple rapid launches do not corrupt state | App installed | 1. Launch app. 2. Kill. 3. Launch again 3 times quickly. | App opens each time without corruption. | P2 |
| E2E-009 | App launches when opened from recent apps | App was in background | 1. Send app to background. 2. Open from recents. | App resumes to last screen. | P1 |
| E2E-010 | Low memory does not prevent launch | Emulator/device with limited RAM | 1. Launch app. | App launches or shows graceful error. | P2 |
| E2E-011 | Package name is correct | APK installed | 1. Check installed package. | Package matches expected (e.g. com.finosauras.*). | P3 |
| E2E-012 | App version is visible in system/app info | — | 1. Open system app info for app. | Version number displayed. | P3 |
| E2E-013 | No duplicate process on launch | — | 1. Launch app. 2. Check running processes. | Single process for the app. | P2 |
| E2E-014 | Launch with airplane mode on | Airplane mode on | 1. Enable airplane mode. 2. Launch app. | App opens; may show offline/error later. | P2 |
| E2E-015 | Launch with no SIM / no network | No SIM or WiFi off | 1. Launch app. | App opens; login/OTP may fail gracefully. | P2 |

---

## 2. Onboarding — language & welcome

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-016 | Onboarding screen appears for first-time user | Fresh install, never completed onboarding | 1. Launch app. | Language or welcome screen is shown. | P1 |
| E2E-017 | English option is visible | On language/welcome screen | 1. Open onboarding. 2. Look for English. | "English" option is visible and tappable. | P1 |
| E2E-018 | Hindi option is visible | On language screen | 1. Open onboarding. 2. Look for Hindi. | "हिंदी (Hindi)" or equivalent is visible. | P1 |
| E2E-019 | Selecting English proceeds correctly | On language screen | 1. Tap English. 2. Observe next screen. | Next onboarding step (e.g. Get Started) appears. | P1 |
| E2E-020 | Selecting Hindi proceeds correctly | On language screen | 1. Tap Hindi. 2. Observe next screen. | Next onboarding step in Hindi or expected language. | P1 |
| E2E-021 | Get Started button is visible | After language selection | 1. Complete language. 2. Look for Get Started. | "Get Started" (or equivalent) button visible. | P1 |
| E2E-022 | Tapping Get Started advances flow | On screen with Get Started | 1. Tap Get Started. | Next screen (e.g. Proceed) is shown. | P1 |
| E2E-023 | Proceed button is visible | On second onboarding screen | 1. Reach second screen. 2. Look for Proceed. | "Proceed →" or equivalent visible. | P1 |
| E2E-024 | Tapping Proceed exits onboarding | On Proceed screen | 1. Tap Proceed. | Onboarding ends; login or home is shown. | P1 |
| E2E-025 | Welcome text is displayed | On first or second onboarding screen | 1. View onboarding. | "Welcome" or welcome message visible. | P2 |
| E2E-026 | Finosauras/Saras branding visible | On onboarding | 1. View onboarding screens. | Logo or "Saras"/"Finosauras" visible. | P2 |
| E2E-027 | Onboarding can be completed with English only | — | 1. Select English. 2. Get Started. 3. Proceed. | Reaches login or main app. | P1 |
| E2E-028 | Back from second screen returns to first | On second onboarding screen | 1. Tap system Back. | Returns to language or previous step. | P2 |
| E2E-029 | Double-tap on Get Started does not break flow | — | 1. Tap Get Started twice quickly. | Advances once; no duplicate screens. | P2 |
| E2E-030 | Double-tap on Proceed does not break flow | — | 1. Tap Proceed twice quickly. | Exits onboarding once; no crash. | P2 |
| E2E-031 | Orientation change during onboarding | On any onboarding screen | 1. Rotate device. | Layout adapts; buttons still usable. | P2 |
| E2E-032 | Onboarding not shown after completion | Onboarding completed once | 1. Kill app. 2. Relaunch. | Login or dashboard shown; no onboarding. | P1 |
| E2E-033 | All onboarding elements are accessible | — | 1. Use accessibility/talkback if available. | Key elements are focusable and labeled. | P3 |
| E2E-034 | Long press on options does not break flow | — | 1. Long-press English, then tap. | Selection still works. | P3 |
| E2E-035 | Swipe left/right on onboarding (if applicable) | — | 1. Swipe horizontally. | Either changes slide or does nothing (no crash). | P3 |

---

## 3. Login — phone & OTP

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-036 | Login screen appears after onboarding | Onboarding completed | 1. Complete onboarding. | Phone input and Get OTP visible. | P1 |
| E2E-037 | Phone number field is visible | On login screen | 1. Open login. | Phone input field is present and focusable. | P1 |
| E2E-038 | Get OTP button is visible | On login screen | 1. Open login. | "Get OTP" button visible. | P1 |
| E2E-039 | Enter valid 10-digit phone number | On login screen | 1. Enter valid Indian mobile (e.g. 8849537111). 2. Tap Get OTP. | OTP request sent; OTP screen or message shown. | P1 |
| E2E-040 | Get OTP disabled or error for empty phone | On login screen | 1. Leave phone empty. 2. Tap Get OTP (if enabled). | Error or button disabled. | P1 |
| E2E-041 | Get OTP shows error for invalid length (e.g. &lt;10) | On login screen | 1. Enter 9 digits. 2. Tap Get OTP. | Validation error or no API call. | P1 |
| E2E-042 | Get OTP shows error for invalid characters | On login screen | 1. Enter letters/symbols. 2. Tap Get OTP. | Validation error or input restricted. | P1 |
| E2E-043 | Keyboard opens when phone field is tapped | On login screen | 1. Tap phone field. | Numeric or standard keyboard appears. | P2 |
| E2E-044 | Keyboard can be dismissed | Keyboard visible | 1. Tap outside or back. | Keyboard hides. | P2 |
| E2E-045 | OTP screen appears after Get OTP | Valid phone entered, Get OTP tapped | 1. Enter valid phone. 2. Tap Get OTP. 3. Wait. | OTP input and Submit visible. | P1 |
| E2E-046 | OTP field accepts 6 digits | On OTP screen | 1. Enter 6-digit OTP (e.g. 123456). | Digits accepted. | P1 |
| E2E-047 | Submit OTP with valid code completes login | On OTP screen, valid OTP | 1. Enter valid OTP. 2. Tap Submit. | Login succeeds; profile or dashboard. | P1 |
| E2E-048 | Submit button visible on OTP screen | On OTP screen | 1. Reach OTP screen. | "Submit" button visible. | P1 |
| E2E-049 | Invalid OTP shows error | On OTP screen | 1. Enter wrong OTP. 2. Tap Submit. | Error message; stay on OTP screen. | P1 |
| E2E-050 | Empty OTP submission shows validation | On OTP screen | 1. Leave OTP empty. 2. Tap Submit. | Validation error. | P1 |
| E2E-051 | Short OTP (e.g. 4 digits) shows error | On OTP screen | 1. Enter 4 digits. 2. Submit. | Error or validation message. | P1 |
| E2E-052 | Back from OTP returns to phone screen | On OTP screen | 1. Tap Back. | Phone entry screen shown. | P2 |
| E2E-053 | Resend OTP option (if any) is visible/works | On OTP screen | 1. Check for Resend. 2. Tap if present. | Resend works or countdown shown. | P2 |
| E2E-054 | Login with test credentials (TEST_PHONE, TEST_OTP) | — | 1. Enter TEST_PHONE. 2. Get OTP. 3. Enter TEST_OTP. 4. Submit. | Login succeeds. | P1 |
| E2E-055 | Session persists after successful login | Just logged in | 1. Background app. 2. Foreground. | Still logged in. | P1 |
| E2E-056 | Multiple failed OTP attempts handled | On OTP screen | 1. Enter wrong OTP 3–5 times. | Error or lockout message; no crash. | P2 |
| E2E-057 | Phone field does not accept non-numeric (if restricted) | On login screen | 1. Try entering letters. | Only numbers accepted or error. | P2 |
| E2E-058 | Very long phone number handled | On login screen | 1. Enter 20+ digits. | Truncated or validation error. | P2 |
| E2E-059 | Paste in phone field works | On login screen | 1. Copy a number. 2. Paste in field. | Pasted value appears; can submit. | P2 |
| E2E-060 | Paste in OTP field works | On OTP screen | 1. Copy OTP. 2. Paste in OTP field. | Pasted OTP accepted. | P2 |
| E2E-061 | Login screen not shown when already logged in | User logged in | 1. Kill and relaunch. | Dashboard or home; no login. | P1 |
| E2E-062 | Network error during Get OTP shows message | No network | 1. Enter phone. 2. Tap Get OTP. | Error message; no crash. | P1 |
| E2E-063 | Network error during Submit OTP shows message | No network on OTP screen | 1. Enter OTP. 2. Tap Submit. | Error message; no crash. | P1 |
| E2E-064 | Keyboard does not cover Submit on OTP screen | Small screen | 1. Open OTP screen. 2. Focus OTP field. | Submit visible or scrollable. | P2 |
| E2E-065 | Accessibility IDs for login elements | — | 1. Use automation with content-desc/ID. | Phone, Get OTP, OTP, Submit findable. | P2 |

---

## 4. Profile setup (post-login, new user)

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-066 | Profile setup screen appears for new user | First-time login | 1. Complete login. | Profile form (name/email, etc.) shown. | P1 |
| E2E-067 | Name field is visible and editable | On profile setup | 1. Open profile setup. | Name input visible; can type. | P1 |
| E2E-068 | Email field is visible and editable | On profile setup | 1. Open profile setup. | Email input visible; can type. | P1 |
| E2E-069 | Submit/Next/Continue button visible | On profile setup | 1. Open profile setup. | Submit or Next or Continue visible. | P1 |
| E2E-070 | Submit with valid name and email completes setup | On profile setup | 1. Enter name and email. 2. Tap Submit/Next. | Profile saved; Account Created or dashboard. | P1 |
| E2E-071 | Name required validation | On profile setup | 1. Leave name empty. 2. Tap Submit. | Validation error. | P1 |
| E2E-072 | Email format validation | On profile setup | 1. Enter invalid email. 2. Tap Submit. | Validation error. | P1 |
| E2E-073 | DOB field (if present) accepts date | On profile setup | 1. Tap DOB. 2. Select date. | Date saved or shown. | P2 |
| E2E-074 | Gender dropdown (if present) works | On profile setup | 1. Open gender. 2. Select option. | Selection saved. | P2 |
| E2E-075 | Profile picture / add photo (if present) | On profile setup | 1. Tap add photo. 2. Select image or skip. | Photo added or flow continues. | P3 |
| E2E-076 | Skip or Later (if present) skips profile | On profile setup | 1. Tap Skip/Later. | Proceeds to app without completing profile. | P2 |
| E2E-077 | Profile setup not shown for returning user | User has completed profile before | 1. Login. | Dashboard; no profile form. | P1 |
| E2E-078 | Keyboard dismisses after Submit | — | 1. Enter data. 2. Tap Submit. | Keyboard hides; next screen shown. | P2 |
| E2E-079 | Long name handled (e.g. 100 chars) | On profile setup | 1. Enter very long name. 2. Submit. | Truncated or validation; no crash. | P2 |
| E2E-080 | Special characters in name | On profile setup | 1. Enter name with accents/symbols. 2. Submit. | Accepted or clear validation. | P2 |
| E2E-081 | Profile screen indicator/semantics | — | 1. Use automation. | Profile-related content-desc or ID present. | P3 |

---

## 5. Account created & dashboard entry

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-082 | Account Created or success message after profile | Just completed profile | 1. Complete profile submit. | "Account Created" or success message. | P1 |
| E2E-083 | Get Started on Account Created screen | On Account Created | 1. Tap Get Started. | Enters main app (dashboard). | P1 |
| E2E-084 | Dashboard shows after login (no profile step) | Returning user, no profile screen | 1. Login. | Main app with tabs visible. | P1 |
| E2E-085 | Bottom navigation bar visible on dashboard | On dashboard | 1. Reach dashboard. | Bottom nav with 5 tabs visible. | P1 |
| E2E-086 | Trades tab is default/first tab | Just landed on dashboard | 1. Observe default tab. | Trades (Tab 1 of 5) selected. | P1 |
| E2E-087 | App title "saras" or branding in header | On dashboard | 1. Look at header. | App title/branding visible. | P2 |
| E2E-088 | Search icon visible in header | On dashboard | 1. Look at header. | Search icon/button visible. | P1 |
| E2E-089 | Notifications icon visible in header | On dashboard | 1. Look at header. | Notifications icon visible. | P1 |
| E2E-090 | No crash when dashboard loads | — | 1. Reach dashboard. 2. Wait 5s. | App stable; tabs visible. | P1 |
| E2E-091 | Dashboard loads within acceptable time | — | 1. Submit profile or Get Started. 2. Measure. | Dashboard visible within 10s. | P2 |
| E2E-092 | Orientation change on dashboard | On dashboard | 1. Rotate device. | Layout adapts; nav still usable. | P2 |
| E2E-093 | Recommendations or main content area visible | On Trades tab | 1. Ensure Trades tab. | Trade recommendations or list visible. | P1 |
| E2E-094 | Refresh (if present) on dashboard | On dashboard | 1. Tap Refresh. | Content refreshes or loading state. | P2 |
| E2E-095 | Profile/Account accessible from dashboard | On dashboard | 1. Find Profile/Account entry. 2. Tap. | Account/settings screen opens. | P1 |

---

## 6. Trades tab — navigation & layout

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-096 | Trades tab visible in bottom nav | On dashboard | 1. Look at bottom nav. | "Trades" / Tab 1 of 5 visible. | P1 |
| E2E-097 | Tap Trades navigates to Trades tab | On any other tab | 1. Tap Trades. | Trades content visible. | P1 |
| E2E-098 | Trade Recommendations header visible | On Trades tab | 1. Open Trades. | "Trade Recommendations" or equivalent. | P1 |
| E2E-099 | Trade Alerts sub-tab visible | On Trades tab | 1. Open Trades. | "Trade Alerts" sub-tab visible. | P1 |
| E2E-100 | Tab 1 of 5 indicator when on Trades | On Trades | 1. Check tab indicator. | "Tab 1 of 5" or Trades selected. | P2 |
| E2E-101 | Tab 1 of 2 and Tab 2 of 2 for Recommendations/Alerts | On Trades | 1. Check sub-tabs. | Recommendations = 1 of 2, Alerts = 2 of 2. | P2 |
| E2E-102 | Bottom nav remains visible on Trades | On Trades | 1. Scroll if needed. | Bottom nav still visible. | P1 |
| E2E-103 | Switch to Trade Alerts sub-tab | On Trades | 1. Tap Trade Alerts. | Trade Alerts content shown. | P1 |
| E2E-104 | Switch back to Recommendations sub-tab | On Trade Alerts | 1. Tap Recommendations. | Recommendations content shown. | P1 |
| E2E-105 | Tutorial banner "How to find best trades" (if present) | On Trades | 1. Open Trades. 2. Look for banner. | Banner visible or absent without error. | P3 |
| E2E-106 | Double-tap Trades does not break state | On Trades | 1. Tap Trades twice. | Still on Trades; no crash. | P2 |
| E2E-107 | Navigate away and back to Trades | On Trades | 1. Go to Market. 2. Tap Trades. | Trades content loads again. | P1 |
| E2E-108 | Trades tab content loads without crash | — | 1. Open Trades. 2. Wait 5s. | No crash; content or empty state. | P1 |
| E2E-109 | Scroll down on Trades list | On Trades with list | 1. Scroll down. | More items or end of list. | P1 |
| E2E-110 | Scroll up restores top | After scrolling down | 1. Scroll up to top. | Top of list visible. | P2 |

---

## 7. Trades tab — filters & search

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-111 | All filter chip visible | On Trades | 1. Open Trades. | "All" filter visible. | P1 |
| E2E-112 | Open filter chip visible | On Trades | 1. Open Trades. | "Open" filter visible. | P1 |
| E2E-113 | Closed filter chip visible | On Trades | 1. Open Trades. | "Closed" filter visible. | P1 |
| E2E-114 | Relevant filter chip visible | On Trades | 1. Open Trades. | "Relevant" filter visible. | P2 |
| E2E-115 | Recent filter chip visible | On Trades | 1. Open Trades. | "Recent" filter visible. | P2 |
| E2E-116 | Tapping All shows all trades | On Trades | 1. Tap All. | List shows all or unchanged. | P1 |
| E2E-117 | Tapping Open filters to open trades | On Trades | 1. Tap Open. | List filtered to open trades. | P1 |
| E2E-118 | Tapping Closed filters to closed trades | On Trades | 1. Tap Closed. | List filtered to closed trades. | P1 |
| E2E-119 | Tapping Relevant applies filter | On Trades | 1. Tap Relevant. | List updates. | P2 |
| E2E-120 | Tapping Recent applies filter | On Trades | 1. Tap Recent. | List updates. | P2 |
| E2E-121 | Filters button (icon) visible | On Trades | 1. Open Trades. | Filters icon/button visible. | P1 |
| E2E-122 | Tapping Filters opens filter UI | On Trades | 1. Tap Filters. | Filter options or sheet open. | P1 |
| E2E-123 | Search field visible on Trades | On Trades | 1. Open Trades. | Search EditText or icon visible. | P1 |
| E2E-124 | Search by keyword filters list | On Trades | 1. Enter stock name or keyword. 2. Confirm. | List filtered by keyword. | P1 |
| E2E-125 | Clear search restores list | After search | 1. Clear search text. | Full list or previous filter. | P1 |
| E2E-126 | No Trade Found when no results | When filter/search has no match | 1. Apply filter/search with no results. | "No Trade Found" or empty state. | P1 |
| E2E-127 | Filter combination works (e.g. Open + search) | On Trades | 1. Select Open. 2. Enter search. | Combined filter applied. | P2 |
| E2E-128 | Filter state persists on tab reselect | On Trades | 1. Select Open. 2. Go to Market. 3. Return to Trades. | Open filter still selected or list correct. | P2 |

---

## 8. Trades tab — cards & detail

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-129 | At least one trade card or empty state | On Trades with data | 1. Open Trades. | Cards with LTP or "No Trade Found". | P1 |
| E2E-130 | BUY trade cards show BUY and LTP | On Trades | 1. Find a BUY card. | BUY and LTP visible. | P1 |
| E2E-131 | SELL trade cards show SELL and LTP | On Trades | 1. Find a SELL card. | SELL and LTP visible. | P1 |
| E2E-132 | Trade card shows advisor (By: …) | On Trades | 1. Inspect a card. | "By:" or advisor name. | P2 |
| E2E-133 | Trade card shows R:R (risk:reward) | On Trades | 1. Inspect a card. | R:R or ratio visible. | P2 |
| E2E-134 | See Trade Details on card | On Trades | 1. Find "See Trade Details". 2. Tap. | Trade detail screen opens. | P1 |
| E2E-135 | Analyst Streak visible where applicable | On Trades | 1. Look for Analyst Streak. | Element present or not without error. | P3 |
| E2E-136 | Tap first trade card opens detail | On Trades with cards | 1. Tap first card. | Detail screen opens. | P1 |
| E2E-137 | Trade detail shows Entry | On trade detail | 1. Open a trade. | "Entry:" or entry price. | P1 |
| E2E-138 | Trade detail shows Target 1 | On trade detail | 1. Open a trade. | "Target 1:" or target. | P1 |
| E2E-139 | Trade detail shows Stop Loss | On trade detail | 1. Open a trade. | "Stop Loss:" visible. | P1 |
| E2E-140 | Trade detail shows Reward/Risk | On trade detail | 1. Open a trade. | Reward and Risk sections. | P2 |
| E2E-141 | Trade detail shows Current Returns | On trade detail | 1. Open a trade. | "Current Returns" or similar. | P2 |
| E2E-142 | Trade detail shows Approx Min / Margin | On trade detail | 1. Open a trade. | Approx min margin or quantity. | P2 |
| E2E-143 | Trade detail shows Quantity | On trade detail | 1. Open a trade. | Quantity info. | P2 |
| E2E-144 | Set alert button on detail | On trade detail | 1. Open a trade. 2. Find Set alert. | "Set alert" visible and tappable. | P1 |
| E2E-145 | Share button on detail | On trade detail | 1. Open a trade. 2. Find Share. | "Share" visible and tappable. | P2 |
| E2E-146 | Advisor Information section on detail | On trade detail | 1. Open a trade. 2. Scroll if needed. | "Advisor Information" or similar. | P2 |
| E2E-147 | Sentiment Analysis on detail | On trade detail | 1. Open a trade. 2. Scroll. | "Sentiment Analysis" or similar. | P2 |
| E2E-148 | Trade Timeline on detail | On trade detail | 1. Open a trade. 2. Scroll. | "Trade Timeline" or similar. | P2 |
| E2E-149 | Stock label on detail | On trade detail | 1. Open a trade. | "Stock" or stock name. | P1 |
| E2E-150 | Intraday / Near Entry Zone labels | On trade detail | 1. Open a trade. | Labels present where applicable. | P3 |
| E2E-151 | Back from detail returns to Trades list | On trade detail | 1. Tap Back. | Trades list shown. | P1 |
| E2E-152 | Scrim/overlay (if any) dismisses | On detail with overlay | 1. Tap outside or close. | Overlay dismisses. | P2 |
| E2E-153 | Scroll on detail to see all sections | On trade detail | 1. Scroll down. | All sections reachable. | P1 |
| E2E-154 | Multiple cards open correct detail | On Trades | 1. Open card 1. 2. Back. 3. Open card 2. | Each opens its own detail. | P1 |

---

## 9. Market (Trending) tab — navigation & layout

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-155 | Market/Trending tab visible in nav | On dashboard | 1. Look at bottom nav. | "Trending" / Tab 2 of 5. | P1 |
| E2E-156 | Tap Market navigates to Market tab | On any tab | 1. Tap Market/Trending. | Market content visible. | P1 |
| E2E-157 | Market header or Trending Stocks visible | On Market | 1. Open Market. | Header or "Trending Stocks". | P1 |
| E2E-158 | Tab 2 of 5 when on Market | On Market | 1. Check indicator. | "Tab 2 of 5". | P2 |
| E2E-159 | Trending Stocks sub-tab visible | On Market | 1. Open Market. | "Trending Stocks" sub-tab. | P1 |
| E2E-160 | Trending Sectors sub-tab visible | On Market | 1. Open Market. | "Trending Sectors" sub-tab. | P1 |
| E2E-161 | Watchlist sub-tab visible | On Market | 1. Open Market. | "Watchlist" sub-tab. | P1 |
| E2E-162 | Tab 1/2/3 of 3 for Market sub-tabs | On Market | 1. Check sub-tabs. | Tab 1 of 3, 2 of 3, 3 of 3. | P2 |
| E2E-163 | Tap Trending Stocks shows stocks | On Market | 1. Tap Trending Stocks. | Stock list or cards. | P1 |
| E2E-164 | Tap Trending Sectors shows sectors | On Market | 1. Tap Trending Sectors. | Sectors list. | P1 |
| E2E-165 | Tap Watchlist shows watchlist | On Market | 1. Tap Watchlist. | Watchlist content. | P1 |
| E2E-166 | Navigate away and back to Market | On Market | 1. Go to News. 2. Tap Market. | Market content loads. | P1 |
| E2E-167 | NIFTY 50 section visible (if present) | On Market | 1. Open Market. 2. Scroll. | "NIFTY 50" or indices. | P2 |
| E2E-168 | NIFTY BANK section visible (if present) | On Market | 1. Open Market. 2. Scroll. | "NIFTY BANK" or similar. | P2 |
| E2E-169 | Top Gainers visible | On Market | 1. Open Market. 2. Scroll. | "Gainers" or top gainers. | P1 |
| E2E-170 | Top Losers visible | On Market | 1. Open Market. 2. Scroll. | "Losers" or top losers. | P1 |
| E2E-171 | Market Indices section | On Market | 1. Open Market. 2. Scroll. | "Indices" or indices list. | P2 |
| E2E-172 | Read More expands content (if present) | On Market | 1. Find Read More. 2. Tap. | Content expands or next screen. | P2 |
| E2E-173 | Disclaimer visible (if present) | On Market | 1. Scroll to bottom. | Disclaimer text or link. | P2 |
| E2E-174 | Market stock cards show Sentiment | On Market | 1. Open Market. 2. Find a card. | "Sentiment:" or similar on card. | P2 |
| E2E-175 | Tap market stock card opens detail | On Market | 1. Tap a stock card. | Stock detail or next screen. | P1 |
| E2E-176 | Scroll on Market tab | On Market | 1. Scroll down. | More content or end. | P1 |
| E2E-177 | Bottom nav visible on Market | On Market | 1. Scroll. | Bottom nav still visible. | P1 |

---

## 10. News tab — navigation & content

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-178 | News tab visible in nav | On dashboard | 1. Look at nav. | "News" / Tab 3 of 5. | P1 |
| E2E-179 | Tap News navigates to News tab | On any tab | 1. Tap News. | News content visible. | P1 |
| E2E-180 | News header visible | On News | 1. Open News. | "News" header. | P1 |
| E2E-181 | Tab 3 of 5 when on News | On News | 1. Check indicator. | "Tab 3 of 5". | P2 |
| E2E-182 | Latest sub-tab or filter visible | On News | 1. Open News. | "Latest" or similar. | P1 |
| E2E-183 | Trending news sub-tab or filter | On News | 1. Open News. | "Trending" or similar. | P1 |
| E2E-184 | Filters button on News | On News | 1. Open News. | "Filters" button. | P1 |
| E2E-185 | News articles or list visible | On News | 1. Open News. | Articles (e.g. CNBCTV18) or list. | P1 |
| E2E-186 | Tap Filters opens filter options | On News | 1. Tap Filters. | Filter UI or sheet. | P1 |
| E2E-187 | Dismiss on filter or modal (if present) | On News filter | 1. Open Filters. 2. Tap Dismiss. | Modal/filter closes. | P2 |
| E2E-188 | Entities Impacted section (if present) | On News | 1. Open News. 2. Scroll. | "Entities Impacted" or similar. | P2 |
| E2E-189 | Stocks section on News | On News | 1. Open News. 2. Scroll. | "Stocks" section. | P2 |
| E2E-190 | Tap article opens article detail | On News | 1. Tap an article. | Article detail or web view. | P1 |
| E2E-191 | News entity cards "Check stock" (if present) | On News | 1. Find entity card. 2. Tap. | Stock check or detail. | P2 |
| E2E-192 | Navigate away and back to News | On News | 1. Go to Opinion. 2. Tap News. | News content loads. | P1 |
| E2E-193 | Scroll on News list | On News | 1. Scroll down. | More articles or end. | P1 |
| E2E-194 | Bottom nav visible on News | On News | 1. Scroll. | Bottom nav visible. | P1 |
| E2E-195 | Double-tap News tab stable | On News | 1. Tap News twice. | Still on News; no crash. | P2 |

---

## 11. Opinion tab — navigation & content

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-196 | Opinion tab visible in nav | On dashboard | 1. Look at nav. | "Opinions" / Tab 4 of 5. | P1 |
| E2E-197 | Tap Opinion navigates to Opinion tab | On any tab | 1. Tap Opinions. | Opinion content visible. | P1 |
| E2E-198 | Opinions header visible | On Opinion | 1. Open Opinion. | "Opinions" header. | P1 |
| E2E-199 | Tab 4 of 5 when on Opinion | On Opinion | 1. Check indicator. | "Tab 4 of 5". | P2 |
| E2E-200 | Opinion list or content visible | On Opinion | 1. Open Opinion. | List or cards with opinion content. | P1 |
| E2E-201 | Tap opinion item opens detail (if applicable) | On Opinion | 1. Tap an item. | Detail or expanded view. | P1 |
| E2E-202 | Scroll on Opinion list | On Opinion | 1. Scroll down. | More items or end. | P1 |
| E2E-203 | Navigate away and back to Opinion | On Opinion | 1. Go to Advisors. 2. Tap Opinion. | Opinion content loads. | P1 |
| E2E-204 | Bottom nav visible on Opinion | On Opinion | 1. Scroll. | Bottom nav visible. | P1 |
| E2E-205 | Empty state when no opinions (if applicable) | — | 1. Open Opinion with no data. | Empty state or message. | P2 |

---

## 12. Advisors tab — navigation & content

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-206 | Advisors tab visible in nav | On dashboard | 1. Look at nav. | "Advisors" / Tab 5 of 5. | P1 |
| E2E-207 | Tap Advisors navigates to Advisors tab | On any tab | 1. Tap Advisors. | Advisors content visible. | P1 |
| E2E-208 | Advisors header visible | On Advisors | 1. Open Advisors. | "Advisors" header. | P1 |
| E2E-209 | Tab 5 of 5 when on Advisors | On Advisors | 1. Check indicator. | "Tab 5 of 5". | P2 |
| E2E-210 | Advisor list or cards visible | On Advisors | 1. Open Advisors. | List/cards with Advisor content. | P1 |
| E2E-211 | Tap advisor card opens advisor detail | On Advisors | 1. Tap an advisor. | Advisor profile or detail. | P1 |
| E2E-212 | Scroll on Advisors list | On Advisors | 1. Scroll down. | More advisors or end. | P1 |
| E2E-213 | Navigate away and back to Advisors | On Advisors | 1. Go to Trades. 2. Tap Advisors. | Advisors content loads. | P1 |
| E2E-214 | Bottom nav visible on Advisors | On Advisors | 1. Scroll. | Bottom nav visible. | P1 |
| E2E-215 | Empty state when no advisors (if applicable) | — | 1. Open Advisors with no data. | Empty state or message. | P2 |

---

## 13. Notifications

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-216 | Notifications icon tappable from any tab | On dashboard | 1. Tap Notifications icon. | Notifications screen opens. | P1 |
| E2E-217 | Notifications screen header | On Notifications | 1. Open Notifications. | "Notifications" header. | P1 |
| E2E-218 | Notifications list or empty state | On Notifications | 1. Open Notifications. | List or "No notifications". | P1 |
| E2E-219 | Mark all as read (if present) | On Notifications with items | 1. Tap Mark all as read. | All marked read or feedback. | P2 |
| E2E-220 | Budget Picks alert CTA (if present) | On Notifications | 1. Find "Get instant Budget Picks alerts". | Element visible. | P3 |
| E2E-221 | Get notified button (if present) | On Notifications | 1. Find Get notified. 2. Tap. | Action or subscription flow. | P2 |
| E2E-222 | Back from Notifications returns to previous tab | On Notifications | 1. Tap Back. | Previous tab shown. | P1 |
| E2E-223 | Tap notification item opens related content | On Notifications with items | 1. Tap an item. | Related trade/news/screen. | P1 |
| E2E-224 | No notifications message when empty | Notifications empty | 1. Open Notifications. | "No notifications" or similar. | P2 |

---

## 14. Search (global)

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-225 | Search icon tappable from dashboard | On any tab | 1. Tap Search. | Search screen or input focused. | P1 |
| E2E-226 | Search input accepts text | On search | 1. Tap Search. 2. Type query. | Text appears in field. | P1 |
| E2E-227 | Search returns results or no results | On search | 1. Enter stock name or keyword. 2. Submit. | Results list or "no results". | P1 |
| E2E-228 | Search result tap opens detail | On search results | 1. Tap a result. | Stock or detail screen. | P1 |
| E2E-229 | Clear search | On search with query | 1. Clear input. | Results clear or placeholder. | P1 |
| E2E-230 | Back from search returns to previous tab | On search | 1. Tap Back. | Previous tab. | P1 |
| E2E-231 | Search from Trades tab context | On Trades | 1. Tap Search. 2. Search. | Search works; context appropriate. | P2 |
| E2E-232 | Search from Market tab context | On Market | 1. Tap Search. 2. Search. | Search works. | P2 |
| E2E-233 | Keyboard opens and dismisses in search | On search | 1. Focus search. 2. Dismiss keyboard. | Keyboard behavior correct. | P2 |

---

## 15. Account & settings

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-234 | Account screen accessible | Logged in | 1. Open Account (from profile/menu). | Account screen opens. | P1 |
| E2E-235 | Account header visible | On Account | 1. Open Account. | "Account" header. | P1 |
| E2E-236 | Personal Information section | On Account | 1. Open Account. | "Personal Information" or similar. | P1 |
| E2E-237 | Edit Profile button visible | On Account | 1. Open Account. | "Edit Profile" visible. | P1 |
| E2E-238 | Tap Edit Profile opens edit screen | On Account | 1. Tap Edit Profile. | Edit profile form or screen. | P1 |
| E2E-239 | Logout button visible | On Account | 1. Open Account. | "Logout" visible. | P1 |
| E2E-240 | Tap Logout logs user out | On Account | 1. Tap Logout. 2. Confirm if prompted. | Login screen shown. | P1 |
| E2E-241 | Delete Account option (if present) | On Account | 1. Open Account. 2. Scroll. | "Delete Account" or similar. | P2 |
| E2E-242 | Notifications settings (if present) | On Account | 1. Open Account. 2. Find Notifications. | Notifications settings. | P2 |
| E2E-243 | Privacy settings (if present) | On Account | 1. Open Account. 2. Find Privacy. | Privacy screen or options. | P2 |
| E2E-244 | Help & Support (if present) | On Account | 1. Open Account. 2. Find Help. | Help/Support content. | P2 |
| E2E-245 | About (if present) | On Account | 1. Open Account. 2. Find About. | About app/version. | P2 |
| E2E-246 | Back from Account returns to app | On Account | 1. Tap Back. | Previous screen. | P1 |
| E2E-247 | After logout cannot access protected screens | After logout | 1. Logout. 2. Try opening app. | Login or onboarding. | P1 |
| E2E-248 | Re-login after logout works | After logout | 1. Logout. 2. Login again. | Dashboard; full access. | P1 |

---

## 16. Stock details (generic)

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-249 | Stock detail screen has title/header | From Market/Trades/Search | 1. Open a stock. | Details or Analysis in title. | P1 |
| E2E-250 | Buy button visible on stock detail | On stock detail | 1. Open stock. | "Buy" button visible. | P1 |
| E2E-251 | Sell button visible on stock detail | On stock detail | 1. Open stock. | "Sell" button visible. | P1 |
| E2E-252 | Tap Buy (if applicable) opens buy flow | On stock detail | 1. Tap Buy. | Buy flow or broker/order. | P1 |
| E2E-253 | Tap Sell (if applicable) opens sell flow | On stock detail | 1. Tap Sell. | Sell flow or broker. | P1 |
| E2E-254 | Back from stock detail returns to source | On stock detail | 1. Tap Back. | Previous list/screen. | P1 |
| E2E-255 | Stock detail scrollable | On stock detail | 1. Scroll. | All sections reachable. | P2 |
| E2E-256 | Stock detail loads without crash | — | 1. Open stock from different tabs. | No crash. | P1 |

---

## 17. Tab order & navigation stress

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-257 | Cycle all 5 tabs in order | On dashboard | 1. Trades → Market → News → Opinion → Advisors. | Each loads correctly. | P1 |
| E2E-258 | Cycle all 5 tabs reverse order | On Advisors | 1. Advisors → Opinion → News → Market → Trades. | Each loads correctly. | P1 |
| E2E-259 | Rapid tab switching | On dashboard | 1. Tap Trades, Market, News quickly. | Final tab correct; no crash. | P2 |
| E2E-260 | Tab state preserved when returning | On Trades with filter | 1. Set Open filter. 2. Go to News. 3. Return to Trades. | Trades with Open or fresh load. | P2 |
| E2E-261 | Deep link then Back through tabs | On stock detail from Trades | 1. Open trade detail. 2. Back. 3. Go Market. 4. Back. | Navigation stack correct. | P2 |
| E2E-262 | System Back from each tab | On each tab | 1. On Trades tap Back. 2. Repeat for others. | Consistent behavior (exit or previous). | P2 |
| E2E-263 | App background and foreground keeps tab | On Trades | 1. Open Trades. 2. Background app. 3. Foreground. | Still on Trades. | P1 |
| E2E-264 | Rotate on each tab | On each tab | 1. Rotate device. | Layout adapts; no crash. | P2 |

---

## 18. Error handling & negative — login & input

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-265 | Invalid phone format shows error | On login | 1. Enter invalid phone. 2. Get OTP. | Error message. | P1 |
| E2E-266 | Wrong OTP shows error | On OTP screen | 1. Enter wrong OTP. 2. Submit. | Error; no login. | P1 |
| E2E-267 | Expired OTP handled | On OTP screen | 1. Use expired OTP. 2. Submit. | Error or resend. | P2 |
| E2E-268 | Special characters in phone field | On login | 1. Enter &lt;script&gt; or symbols. | Rejected or sanitized. | P2 |
| E2E-269 | SQL injection in phone (e.g. '; DROP--) | On login | 1. Enter SQL-like string. 2. Get OTP. | No crash; error or ignored. | P1 |
| E2E-270 | XSS in name (profile) | On profile setup | 1. Enter &lt;script&gt; in name. 2. Submit. | Escaped or rejected. | P2 |
| E2E-271 | Very long input in name | On profile | 1. Enter 500+ chars. | Truncated or validation. | P2 |
| E2E-272 | Invalid email format on profile | On profile | 1. Enter invalid email. 2. Submit. | Validation error. | P1 |
| E2E-273 | Empty required fields on profile | On profile | 1. Leave required empty. 2. Submit. | Validation errors. | P1 |
| E2E-274 | Network timeout during login | Simulate slow network | 1. Start login. 2. Timeout. | Timeout error; no crash. | P2 |
| E2E-275 | Server error during Get OTP | Simulate 5xx | 1. Get OTP. | Error message; no crash. | P2 |
| E2E-276 | Server error during Submit OTP | Simulate 5xx | 1. Submit OTP. | Error message; no crash. | P2 |

---

## 19. Error handling — UI & elements

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-277 | Non-existent element tap does not crash | — | 1. Use automation to tap invalid selector. | No crash; timeout or no-op. | P2 |
| E2E-278 | Scroll on empty list | On empty Trades | 1. Apply filter with no results. 2. Scroll. | No crash; empty state. | P2 |
| E2E-279 | Rapid tap on same button | On any screen | 1. Double/triple tap Submit or key button. | Single action or debounce. | P2 |
| E2E-280 | Open same detail twice quickly | On Trades | 1. Tap card. 2. Back. 3. Tap same card quickly. | Detail opens correctly. | P2 |
| E2E-281 | App handles low memory | Low memory device | 1. Use app under memory pressure. | Graceful degradation or message. | P2 |
| E2E-282 | App handles no network on content load | On tab with network data | 1. Disable network. 2. Open tab or refresh. | Error or cached content. | P2 |
| E2E-283 | Invalid deep link or intent (if applicable) | — | 1. Open app with invalid intent. | Safe fallback; no crash. | P3 |
| E2E-284 | Corrupted or missing shared prefs (if applicable) | — | 1. Clear app data. 2. Launch. | Onboarding or login. | P2 |

---

## 20. Performance & stability

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-285 | Cold start time within limit | — | 1. Kill app. 2. Launch. 3. Measure to first screen. | &lt; 10s (configurable). | P2 |
| E2E-286 | Tab switch time acceptable | On dashboard | 1. Switch tab. 2. Measure to content. | &lt; 3s. | P2 |
| E2E-287 | Scroll performance on long list | On Trades with many items | 1. Scroll to bottom. | Smooth; no ANR. | P2 |
| E2E-288 | No memory leak after 10 tab cycles | — | 1. Switch tabs 10 times. 2. Check memory. | No unbounded growth. | P3 |
| E2E-289 | No crash after 5 min idle on dashboard | On dashboard | 1. Leave app open 5 min. | Still responsive. | P2 |
| E2E-290 | Screenshot capture works | On any screen | 1. Trigger screenshot (automation). | File saved. | P3 |
| E2E-291 | App does not crash on permission deny | When permission needed | 1. Deny permission. | Graceful message or fallback. | P2 |
| E2E-292 | App recovers after permission grant later | After deny | 1. Grant permission from settings. 2. Return to app. | Feature works or re-request. | P2 |

---

## 21. Security & data

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-293 | OTP not visible in logs/screenshots (masked) | During login | 1. Enter OTP. 2. Check logs/screenshot. | OTP not stored in plain text in logs. | P2 |
| E2E-294 | Phone number handling (privacy) | — | 1. Check storage/logs. | Phone not exposed unnecessarily. | P2 |
| E2E-295 | Session token not in plain text in UI | — | 1. Inspect UI tree. | No raw token in content-desc/text. | P2 |
| E2E-296 | Logout clears session | After logout | 1. Logout. 2. Try API or deep link with old session. | Unauthorized or login required. | P1 |
| E2E-297 | Path traversal in file/image (if applicable) | — | 1. Try ../../../ in image path. | Rejected or sanitized. | P3 |
| E2E-298 | HTTPS for API calls (if testable) | — | 1. Monitor network. | No plain HTTP for sensitive. | P2 |
| E2E-299 | No sensitive data in crash reports (if applicable) | — | 1. Trigger crash. 2. Check report. | No OTP/password in report. | P2 |
| E2E-300 | App does not expose internal paths in UI | — | 1. Search UI for paths. | No /data/ or internal paths. | P3 |

---

## 22. Trades tab — extended coverage

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-301 | First trade card has correct semantics | On Trades with data | 1. Open Trades. 2. Inspect first card. | LTP, BUY/SELL, By:, R:R findable. | P2 |
| E2E-302 | Fifth trade card tappable | On Trades with 5+ cards | 1. Scroll to 5th. 2. Tap. | Detail opens. | P2 |
| E2E-303 | Filter All then Open then Closed sequence | On Trades | 1. Tap All. 2. Open. 3. Closed. | List updates each time. | P2 |
| E2E-304 | Search then clear then filter | On Trades | 1. Search "RELIANCE". 2. Clear. 3. Tap Open. | No crash; filter applied. | P2 |
| E2E-305 | Trade detail Set alert opens flow (if applicable) | On trade detail | 1. Tap Set alert. | Alert setup or confirmation. | P2 |
| E2E-306 | Trade detail Share opens share sheet | On trade detail | 1. Tap Share. | Share dialog or intent. | P2 |
| E2E-307 | Trade card with long advisor name | On Trades | 1. Find card with long name. | Text truncated or wrapped. | P3 |
| E2E-308 | Trade Alerts empty state (if no alerts) | On Trade Alerts | 1. Open Trade Alerts. | Empty state or message. | P2 |
| E2E-309 | Recommendations sub-tab default on Trades | On Trades | 1. Open Trades. | Recommendations selected. | P2 |
| E2E-310 | Scroll to bottom of Trades list | On Trades with many items | 1. Scroll to end. | End of list or loading more. | P2 |
| E2E-311 | Pull-to-refresh on Trades (if present) | On Trades | 1. Pull down. | Refresh or loading. | P2 |
| E2E-312 | Trade detail margin/quantity editable (if applicable) | On trade detail | 1. Change quantity. | Value updates. | P3 |
| E2E-313 | Multiple filters applied then reset | On Trades | 1. Open + search. 2. Clear search. 3. Tap All. | List resets appropriately. | P2 |
| E2E-314 | Trade card accessibility labels | On Trades | 1. Use talkback/automation. | Cards have meaningful labels. | P3 |
| E2E-315 | Trade detail back with system Back button | On trade detail | 1. Open detail. 2. Press device Back. | Returns to list. | P1 |

---

## 23. Market tab — extended coverage

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-316 | Trending Stocks default sub-tab | On Market | 1. Open Market. | Trending Stocks selected. | P2 |
| E2E-317 | First market stock card tappable | On Market | 1. Tap first card. | Detail or next screen. | P1 |
| E2E-318 | Watchlist empty state (if empty) | On Watchlist | 1. Open Watchlist. | Empty state or add CTA. | P2 |
| E2E-319 | NIFTY 50 tap opens index detail (if applicable) | On Market | 1. Tap NIFTY 50. | Index detail or list. | P2 |
| E2E-320 | Top Gainers list scrollable | On Market | 1. Open Market. 2. Find Gainers. 3. Scroll. | More items or end. | P2 |
| E2E-321 | Top Losers list scrollable | On Market | 1. Find Losers. 2. Scroll. | More items or end. | P2 |
| E2E-322 | Market sub-tab switch preserves scroll (or resets) | On Market | 1. Scroll Trending Stocks. 2. Tap Sectors. 3. Tap Stocks. | Consistent behavior. | P3 |
| E2E-323 | Sentiment value visible on market card | On Market | 1. Find a card. | Sentiment: value shown. | P2 |
| E2E-324 | Read More expands disclaimer or content | On Market | 1. Find Read More. 2. Tap. | Content expands. | P3 |
| E2E-325 | Market data loads within timeout | On Market | 1. Open Market. 2. Wait. | Content or loading/error. | P2 |
| E2E-326 | Trending Sectors cards tappable | On Market | 1. Open Trending Sectors. 2. Tap sector. | Sector detail or list. | P2 |
| E2E-327 | Indices section shows major indices | On Market | 1. Scroll to Indices. | NIFTY, BANK NIFTY or similar. | P2 |
| E2E-328 | Market tab after long idle | On Market | 1. Open Market. 2. Wait 2 min. 3. Interact. | Still responsive. | P2 |
| E2E-329 | Bottom nav visible after scroll on Market | On Market | 1. Scroll to bottom. | Bottom nav visible. | P1 |
| E2E-330 | Market stock card index 2 and 3 | On Market | 1. Tap 2nd card. 2. Back. 3. Tap 3rd. | Correct details each time. | P2 |

---

## 24. News tab — extended coverage

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-331 | Latest news list loads | On News | 1. Open News. 2. Ensure Latest. | Articles visible. | P1 |
| E2E-332 | Trending news list loads | On News | 1. Tap Trending. | Trending articles. | P1 |
| E2E-333 | News filter by category (if present) | On News | 1. Tap Filters. 2. Select category. | List filtered. | P2 |
| E2E-334 | News article opens in app or webview | On News | 1. Tap article. | Article content shown. | P1 |
| E2E-335 | Back from article returns to News list | On article | 1. Tap Back. | News list. | P1 |
| E2E-336 | Entities Impacted cards tappable | On News | 1. Find entity card. 2. Tap. | Entity or stock detail. | P2 |
| E2E-337 | Stocks section shows related stocks | On News | 1. Open article or Stocks section. | Stock names or links. | P2 |
| E2E-338 | News list scroll to load more (if infinite scroll) | On News | 1. Scroll to bottom. | More articles or end. | P2 |
| E2E-339 | Dismiss filter modal | On News Filters | 1. Open Filters. 2. Tap Dismiss. | Modal closes. | P2 |
| E2E-340 | News article image loads (if present) | On News | 1. Open article. | Image visible or placeholder. | P3 |
| E2E-341 | News date/time visible | On News list | 1. Check list items. | Date or time shown. | P3 |
| E2E-342 | News source (e.g. CNBCTV18) visible | On News | 1. Check article. | Source label. | P3 |
| E2E-343 | Multiple articles open in sequence | On News | 1. Open article 1. Back. 2. Open article 2. Back. | No crash; correct content. | P2 |
| E2E-344 | News empty state when no data | — | 1. Force no data. 2. Open News. | Empty state. | P2 |
| E2E-345 | News tab refresh (if available) | On News | 1. Trigger refresh. | List updates. | P2 |

---

## 25. Opinion tab — extended coverage

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-346 | Opinion item shows author or date | On Opinion | 1. Check list item. | Author/date or metadata. | P2 |
| E2E-347 | Opinion item tap opens full opinion | On Opinion | 1. Tap item. | Full content or detail. | P1 |
| E2E-348 | Opinion list scroll | On Opinion | 1. Scroll down. | More items or end. | P1 |
| E2E-349 | Opinion content readable (font/size) | On Opinion detail | 1. Open opinion. | Text readable. | P3 |
| E2E-350 | Back from opinion detail | On opinion detail | 1. Tap Back. | Opinion list. | P1 |
| E2E-351 | Opinion with long title | On Opinion | 1. Find long title. | Truncated or wrapped. | P3 |
| E2E-352 | Opinion tab after News | On News | 1. Tap Opinion. | Opinion content. | P2 |
| E2E-353 | Opinion semantics for automation | On Opinion | 1. Find opinion elements. | content-desc or IDs. | P3 |
| E2E-354 | Opinion empty state | — | 1. No opinions. 2. Open Opinion. | Empty state. | P2 |
| E2E-355 | Opinion list preserves scroll position (or resets) | On Opinion | 1. Scroll. 2. Go to Advisors. 3. Return. | Consistent. | P3 |

---

## 26. Advisors tab — extended coverage

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-356 | Advisor card shows name and info | On Advisors | 1. Check card. | Name and key info. | P1 |
| E2E-357 | Tap advisor opens profile | On Advisors | 1. Tap advisor. | Advisor profile or detail. | P1 |
| E2E-358 | Advisor profile back to list | On advisor profile | 1. Tap Back. | Advisors list. | P1 |
| E2E-359 | Advisors list scroll | On Advisors | 1. Scroll down. | More advisors or end. | P1 |
| E2E-360 | Advisor streak or stats (if present) | On advisor card | 1. Check card. | Streak or stats. | P3 |
| E2E-361 | Follow or subscribe CTA (if present) | On advisor profile | 1. Find Follow/Subscribe. 2. Tap. | Action or confirmation. | P2 |
| E2E-362 | Advisor trades list (if present) | On advisor profile | 1. Open profile. 2. Find trades. | Trades by advisor. | P2 |
| E2E-363 | Advisors list index 1 2 3 | On Advisors | 1. Tap 1st. Back. 2nd. Back. 3rd. | Correct profile each time. | P2 |
| E2E-364 | Advisors empty state | — | 1. No advisors. 2. Open Advisors. | Empty state. | P2 |
| E2E-365 | Advisors tab semantics | On Advisors | 1. Inspect. | Advisor-related labels. | P3 |

---

## 27. Notifications — extended

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-366 | Notification item shows title and body | On Notifications with items | 1. Open Notifications. | Title/body or preview. | P2 |
| E2E-367 | Notification tap deep link | On Notifications | 1. Tap notification. | Correct screen (trade/news). | P1 |
| E2E-368 | Mark all read updates UI | On Notifications | 1. Tap Mark all read. | Items marked or badge cleared. | P2 |
| E2E-369 | Get notified opens subscription | On Notifications | 1. Tap Get notified. | Subscription or settings. | P2 |
| E2E-370 | Notifications scroll when many | On Notifications | 1. Have many. 2. Scroll. | All reachable. | P2 |
| E2E-371 | Notification badge on icon (if applicable) | When unread exist | 1. Check nav icon. | Badge or count. | P2 |
| E2E-372 | Notifications screen semantics | On Notifications | 1. Inspect. | Header and list findable. | P3 |

---

## 28. Search — extended

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-373 | Search partial match | On search | 1. Type "REL". | Results containing REL. | P2 |
| E2E-374 | Search no results message | On search | 1. Type "XYZZZ123". | No results message. | P1 |
| E2E-375 | Search result count (if shown) | On search | 1. Search "NIFTY". | Count or list. | P3 |
| E2E-376 | Search from Advisors tab | On Advisors | 1. Tap Search. 2. Search. | Search works. | P2 |
| E2E-377 | Search history or suggestions (if present) | On search | 1. Open search. | Recent or suggestions. | P3 |
| E2E-378 | Search keyboard search button | On search | 1. Type query. 2. Tap keyboard Search. | Results shown. | P2 |
| E2E-379 | Search cancel or close | On search | 1. Open search. 2. Cancel/close. | Returns to tab. | P2 |
| E2E-380 | Search with special characters | On search | 1. Type "RELIANCE@". | Handled; no crash. | P2 |

---

## 29. Account & profile — extended

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-381 | Edit Profile save changes | On Edit Profile | 1. Change name. 2. Save. | Saved; reflected in Account. | P1 |
| E2E-382 | Edit Profile cancel | On Edit Profile | 1. Change field. 2. Cancel/Back. | Changes not saved. | P2 |
| E2E-383 | Edit Profile validation | On Edit Profile | 1. Enter invalid email. 2. Save. | Validation error. | P1 |
| E2E-384 | Logout confirmation (if present) | On Account | 1. Tap Logout. | Confirm dialog or direct logout. | P1 |
| E2E-385 | Delete Account flow (if present) | On Account | 1. Tap Delete Account. 2. Confirm. | Account deleted or confirmation. | P2 |
| E2E-386 | Notifications settings toggle | On Account → Notifications | 1. Toggle setting. | State saved. | P2 |
| E2E-387 | Privacy settings open | On Account | 1. Tap Privacy. | Privacy screen. | P2 |
| E2E-388 | Help opens content or link | On Account | 1. Tap Help. | Help content or external. | P2 |
| E2E-389 | About shows version | On Account → About | 1. Open About. | App version visible. | P2 |
| E2E-390 | Profile picture change (if present) | On Edit Profile | 1. Tap change photo. 2. Select. | Photo updated. | P3 |

---

## 30. Stock detail — extended

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-391 | Stock detail from Trades | On Trades | 1. Open trade card. | Detail with Buy/Sell. | P1 |
| E2E-392 | Stock detail from Market | On Market | 1. Open stock card. | Detail with Buy/Sell. | P1 |
| E2E-393 | Stock detail from Search | On Search | 1. Search. 2. Tap result. | Detail screen. | P1 |
| E2E-394 | Buy flow cancel | On stock detail | 1. Tap Buy. 2. Cancel. | Back to detail. | P2 |
| E2E-395 | Sell flow cancel | On stock detail | 1. Tap Sell. 2. Cancel. | Back to detail. | P2 |
| E2E-396 | Stock detail chart (if present) | On stock detail | 1. Open detail. 2. Find chart. | Chart visible. | P2 |
| E2E-397 | Stock detail key stats | On stock detail | 1. Open detail. | LTP, change, volume, etc. | P2 |
| E2E-398 | Same stock from two tabs same detail | From Trades and Market | 1. Open same stock from both. | Consistent detail. | P2 |
| E2E-399 | Stock detail scroll to bottom | On stock detail | 1. Scroll. | All sections. | P2 |
| E2E-400 | Back from Buy/Sell flow | In buy flow | 1. Tap Back. | Detail or list. | P1 |

---

## 31. Accessibility & usability

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-401 | All main buttons have labels | — | 1. Check key screens. | content-desc or a11y label. | P2 |
| E2E-402 | Form fields have labels | Login, Profile | 1. Check inputs. | Labels or hints. | P2 |
| E2E-403 | Focus order logical on login | On login | 1. Tab through. | Phone → Get OTP → etc. | P3 |
| E2E-404 | Min touch target size | — | 1. Check buttons. | ≥ 44dp or equivalent. | P3 |
| E2E-405 | Color contrast (critical text) | — | 1. Check text on buttons. | Sufficient contrast. | P3 |
| E2E-406 | TalkBack on main flow (if available) | — | 1. Enable TalkBack. 2. Complete login. | All steps announced. | P3 |
| E2E-407 | Font scaling | Large font setting | 1. Set large font. 2. Open app. | Text scales; no overflow. | P3 |
| E2E-408 | RTL layout (if supported) | RTL locale | 1. Set RTL. 2. Open app. | Layout mirrors or consistent. | P3 |

---

## 32. Regression & smoke (critical path)

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-409 | Smoke: Install, launch, onboarding, login, dashboard | Fresh install | 1. Install. 2. Launch. 3. English, Get Started, Proceed. 4. Login. 5. Profile if shown. | Dashboard with tabs. | P1 |
| E2E-410 | Smoke: All 5 tabs load | Logged in | 1. Tap each tab. | All 5 show content. | P1 |
| E2E-411 | Smoke: Open one trade detail | On Trades | 1. Tap first card. | Detail opens. | P1 |
| E2E-412 | Smoke: Open one market stock | On Market | 1. Tap first card. | Detail opens. | P1 |
| E2E-413 | Smoke: Open one news article | On News | 1. Tap article. | Article opens. | P1 |
| E2E-414 | Smoke: Search and result | On dashboard | 1. Search "RELIANCE". 2. Tap result. | Detail or list. | P1 |
| E2E-415 | Smoke: Notifications open | On dashboard | 1. Tap Notifications. | Notifications screen. | P1 |
| E2E-416 | Smoke: Account and Logout | Logged in | 1. Open Account. 2. Logout. | Login screen. | P1 |
| E2E-417 | Smoke: Re-login after logout | After logout | 1. Login again. | Dashboard. | P1 |
| E2E-418 | Smoke: No crash in 2 min on dashboard | On dashboard | 1. Leave 2 min. 2. Tap tabs. | No crash. | P1 |

---

## 33. Edge cases — data & state

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-419 | First launch after app update | Updated app | 1. Launch. | Onboarding or login; no crash. | P2 |
| E2E-420 | Login with previously used phone | New device, same phone | 1. Login. | OTP sent; login works. | P2 |
| E2E-421 | Profile already complete, skip profile screen | Returning user | 1. Login. | Dashboard; no profile form. | P1 |
| E2E-422 | Trades list empty (new user) | New user, no trades | 1. Open Trades. | Empty state or message. | P2 |
| E2E-423 | Market data stale or error | Simulate API error | 1. Open Market. | Error state or cached. | P2 |
| E2E-424 | News API error | Simulate error | 1. Open News. | Error or empty. | P2 |
| E2E-425 | Session expiry during use | Expire session mid-use | 1. Use app. 2. Session expires. | Re-login or error. | P2 |
| E2E-426 | App data cleared, relaunch | — | 1. Clear app data. 2. Launch. | Onboarding or login. | P2 |
| E2E-427 | Clock change (e.g. DST) | — | 1. Change device time. 2. Use app. | No crash; dates correct. | P3 |
| E2E-428 | Locale change | Change language | 1. Change device locale. 2. Launch app. | App language or default. | P2 |

---

## 34. Edge cases — UI & interaction

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-429 | Minimize during OTP entry | On OTP screen | 1. Enter OTP. 2. Minimize. 3. Return. | State preserved or re-enter. | P2 |
| E2E-430 | Incoming call during login | On login | 1. Start login. 2. Simulate call. 3. End call. | App resumes; can complete login. | P2 |
| E2E-431 | Low battery warning | Low battery | 1. Use app. | No crash; may show save prompt. | P3 |
| E2E-432 | Split screen (if supported) | — | 1. Split screen with app. | App resizes; usable. | P3 |
| E2E-433 | Picture-in-picture (if applicable) | — | 1. Trigger PiP. | App or video behaves. | P3 |
| E2E-434 | Deep link to stock (if supported) | — | 1. Open deep link. | Stock detail or list. | P2 |
| E2E-435 | Deep link to trade (if supported) | — | 1. Open deep link. | Trade detail. | P2 |
| E2E-436 | Share from app to external | On trade detail | 1. Tap Share. 2. Choose app. | Share intent works. | P2 |
| E2E-437 | Open link from notification | From notification | 1. Tap notification. | Correct in-app screen. | P1 |
| E2E-438 | App not killed when opening another app | On dashboard | 1. Open another app. 2. Return. | App in same state. | P1 |

---

## 35. Performance — extended

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-439 | Trades list load time | On Trades | 1. Open Trades. 2. Measure to first card. | &lt; 5s. | P2 |
| E2E-440 | Market tab load time | On Market | 1. Open Market. 2. Measure. | &lt; 5s. | P2 |
| E2E-441 | News tab load time | On News | 1. Open News. 2. Measure. | &lt; 5s. | P2 |
| E2E-442 | Search response time | On search | 1. Type full query. 2. Measure to results. | &lt; 3s. | P2 |
| E2E-443 | Trade detail load time | On Trades | 1. Tap card. 2. Measure to content. | &lt; 3s. | P2 |
| E2E-444 | No ANR during scroll | On Trades long list | 1. Scroll fast. | No ANR. | P1 |
| E2E-445 | Memory after 20 tab switches | — | 1. Switch tabs 20 times. 2. Check memory. | No major leak. | P3 |
| E2E-446 | Cold start after force stop | — | 1. Force stop. 2. Launch. 3. Measure. | &lt; 10s to first screen. | P2 |
| E2E-447 | Warm start (from recents) | App in recents | 1. Launch from recents. 2. Measure. | &lt; 2s to interactive. | P2 |
| E2E-448 | Image load in list (lazy load) | On News/Trades | 1. Scroll. 2. Observe images. | Load progressively; no freeze. | P3 |

---

## 36. Security — extended

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-449 | Screenshot of OTP screen (policy) | On OTP screen | 1. Take screenshot. | Allowed or blocked per policy. | P2 |
| E2E-450 | App in background does not show sensitive data | On Account | 1. Open Account. 2. Background. 3. Recent apps. | Blur or no sensitive in preview. | P3 |
| E2E-451 | Certificate pinning (if used) | — | 1. Proxy with invalid cert. | Connection fails safely. | P2 |
| E2E-452 | Root detection (if used) | Rooted device | 1. Launch app. | Warning or block. | P3 |
| E2E-453 | OTP copy to clipboard (if disabled) | On OTP screen | 1. Copy OTP. | Paste disabled or cleared. | P3 |
| E2E-454 | Logout from all devices (if supported) | — | 1. Logout from settings. | Other sessions invalidated. | P2 |
| E2E-455 | Token refresh during session | Long session | 1. Use app 30+ min. | Token refreshed; no logout. | P2 |
| E2E-456 | Invalid token returns to login | — | 1. Invalidate token. 2. Trigger API. | Re-login or 401 handling. | P1 |
| E2E-457 | No credentials in WebView (if any) | — | 1. Check WebView storage. | No stored credentials. | P2 |
| E2E-458 | Secure flag on sensitive inputs | — | 1. Check phone/OTP fields. | Input type secure or masked. | P2 |

---

## 37. Compatibility & configuration

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-459 | Android version N (7.0) | Emulator N | 1. Install and run key flows. | Core flows work. | P2 |
| E2E-460 | Android version O (8.0) | Emulator O | 1. Install and run key flows. | Core flows work. | P2 |
| E2E-461 | Android version Q (10) | Emulator Q | 1. Install and run key flows. | Core flows work. | P2 |
| E2E-462 | Android version R (11) | Emulator R | 1. Install and run key flows. | Core flows work. | P2 |
| E2E-463 | Android version S (12) and above | Emulator S+ | 1. Install and run key flows. | Core flows work. | P1 |
| E2E-464 | Small screen (e.g. 4.5") | Small device | 1. Run key flows. | Layout fits; no overlap. | P2 |
| E2E-465 | Large screen (e.g. 10") | Tablet | 1. Run key flows. | Layout adapts. | P2 |
| E2E-466 | Different density (ldpi/mdpi/hdpi/xhdpi) | — | 1. Change density. 2. Launch. | UI scales. | P3 |
| E2E-467 | Dark mode (if supported) | Dark theme | 1. Enable dark. 2. Open app. | Theme applied. | P2 |
| E2E-468 | Font size large | Large font | 1. Set large. 2. Open app. | Text readable; no cut-off. | P2 |

---

## 38. Installation & update

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-469 | Upgrade from previous version | Old version installed | 1. Install new APK over old. | Upgrade success; data preserved. | P1 |
| E2E-470 | Fresh install over uninstall | — | 1. Uninstall. 2. Install. | Fresh state; onboarding. | P1 |
| E2E-471 | Install on low storage | Low storage device | 1. Install. | Install or clear message. | P2 |
| E2E-472 | Install from unknown sources (if applicable) | — | 1. Install APK. | Install succeeds with permission. | P2 |
| E2E-473 | Reinstall preserves nothing (clean) | Had app with data | 1. Uninstall. 2. Reinstall. | Onboarding; no old data. | P2 |
| E2E-474 | Downgrade (if allowed) | Newer version installed | 1. Install older APK. | Blocked or data handled. | P3 |
| E2E-475 | Multi-user (if supported) | Second user | 1. Switch user. 2. Install/run. | Isolated data or shared. | P3 |
| E2E-476 | Install size acceptable | — | 1. Check APK size. | Within expected range. | P3 |
| E2E-477 | First run permissions (if any) | Fresh install | 1. Launch. 2. Trigger permission. | Permission prompt. | P2 |
| E2E-478 | Deny permission, app still usable | — | 1. Deny non-critical permission. | App works with fallback. | P2 |

---

## 39. Localization & content

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-479 | English strings correct | App in English | 1. Go through main screens. | No missing or wrong strings. | P1 |
| E2E-480 | Hindi onboarding and key screens | Hindi selected | 1. Select Hindi. 2. Complete flow. | Hindi text. | P1 |
| E2E-481 | Number format (Indian) | — | 1. Check prices/numbers. | Lakh/crore or correct format. | P2 |
| E2E-482 | Date format consistent | — | 1. Check dates in app. | Consistent format. | P2 |
| E2E-483 | Currency symbol (₹) | — | 1. Check price displays. | ₹ or INR. | P2 |
| E2E-484 | No hardcoded strings in UI | — | 1. Review. | All from resources. | P3 |
| E2E-485 | Long string in Hindi | Hindi | 1. Find long label. | Wraps or truncates. | P3 |
| E2E-486 | Mixed content (English + Hindi) | — | 1. Check mixed screens. | No layout break. | P3 |
| E2E-487 | Error messages localized | Trigger errors | 1. Trigger login/validation errors. | Messages in correct language. | P2 |
| E2E-488 | RTL not applied for Hindi (LTR) | Hindi | 1. Use Hindi. | Layout LTR. | P3 |

---

## 40. Analytics & non-functional (placeholder)

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-489 | Critical events logged (if testable) | — | 1. Login, open trade. 2. Check logs/analytics. | Events present. | P3 |
| E2E-490 | Crash reporting (if applicable) | — | 1. Trigger crash. | Report sent or local. | P3 |
| E2E-491 | No PII in analytics (if testable) | — | 1. Check payloads. | No phone/OTP in clear. | P2 |
| E2E-492 | App does not leak intent data | — | 1. Inspect intents. | No sensitive in extras. | P3 |
| E2E-493 | WebView cache cleared on logout (if any) | — | 1. Logout. 2. Check cache. | Cleared or isolated. | P3 |
| E2E-494 | Background data usage acceptable | — | 1. Use app. 2. Check data. | Within expected. | P3 |
| E2E-495 | Battery usage acceptable | — | 1. Use app 15 min. 2. Check battery. | No excessive drain. | P3 |
| E2E-496 | No unnecessary wake locks | — | 1. Background app. 2. Check. | No long-held wake lock. | P3 |
| E2E-497 | App respects Do Not Disturb | DND on | 1. Use app. | No sound/vibration from app. | P3 |
| E2E-498 | App respects battery saver | Battery saver on | 1. Use app. | Reduced background or message. | P3 |

---

## 41. Final regression & sanity

| ID | Title | Preconditions | Steps | Expected result | Priority |
|----|--------|----------------|-------|------------------|----------|
| E2E-499 | Full flow: onboarding → login → profile → dashboard | Fresh | 1. Complete full flow. | Dashboard. | P1 |
| E2E-500 | Full flow: dashboard → all tabs → one detail each | Logged in | 1. Trades detail. 2. Market detail. 3. News article. 4. Opinion. 5. Advisor. | All open. | P1 |
| E2E-501 | Full flow: search → result → back | Logged in | 1. Search. 2. Open result. 3. Back. | Back to search or tab. | P1 |
| E2E-502 | Full flow: Account → Edit Profile → Save → Back | Logged in | 1. Account. 2. Edit Profile. 3. Change. 4. Save. 5. Back. | Changes saved. | P1 |
| E2E-503 | Full flow: Logout → Login again | — | 1. Logout. 2. Login. | Dashboard. | P1 |
| E2E-504 | Trades filter All → Open → Closed → back to All | On Trades | 1. Apply each filter. 2. Back to All. | List correct each time. | P2 |
| E2E-505 | Market all 3 sub-tabs | On Market | 1. Stocks. 2. Sectors. 3. Watchlist. | Each loads. | P2 |
| E2E-506 | Notifications → Mark all read → Back | On Notifications | 1. Open. 2. Mark all read. 3. Back. | No crash. | P2 |
| E2E-507 | Trade detail → Set alert (if applicable) | On trade detail | 1. Tap Set alert. 2. Set or cancel. | Flow completes. | P2 |
| E2E-508 | Stock detail → Buy → Cancel | On stock detail | 1. Buy. 2. Cancel. | Back to detail. | P2 |
| E2E-509 | Share from trade detail | On trade detail | 1. Share. 2. Choose app or cancel. | Share intent. | P2 |
| E2E-510 | Double back from detail | On trade detail | 1. Back. 2. Back again. | Tab or home. | P2 |
| E2E-511 | Rotate on login screen | On login | 1. Rotate. | Layout ok. | P2 |
| E2E-512 | Rotate on trade detail | On trade detail | 1. Rotate. | Layout ok. | P2 |
| E2E-513 | Minimize on dashboard, return after 5 min | On dashboard | 1. Minimize. 2. Wait 5 min. 3. Return. | App responsive or reconnects. | P2 |
| E2E-514 | No crash when opening 10 trade details in a row | On Trades | 1. Open 10 different details. Back each time. | No crash. | P2 |
| E2E-515 | No crash when switching tabs 15 times | On dashboard | 1. Switch tabs 15 times. | No crash. | P2 |
| E2E-516 | Empty search then valid search | On search | 1. Search "". 2. Search "RELIANCE". | Second returns results. | P2 |
| E2E-517 | Profile submit with optional fields empty | On profile | 1. Fill only required. 2. Submit. | Success or clear validation. | P2 |
| E2E-518 | OTP paste from SMS (if supported) | On OTP screen | 1. Paste OTP. 2. Submit. | Login succeeds. | P2 |
| E2E-519 | App icon badge (if used) | With unread notifications | 1. Check launcher icon. | Badge or count. | P3 |
| E2E-520 | Final: Full critical path no crash | — | 1. Launch → onboarding → login → profile → dashboard → 5 tabs → search → account → logout. | No crash; all steps complete. | P1 |

---

## Summary

| Section | ID range | Count |
|---------|----------|--------|
| 1. App launch & installation | E2E-001 – E2E-015 | 15 |
| 2. Onboarding | E2E-016 – E2E-035 | 20 |
| 3. Login & OTP | E2E-036 – E2E-065 | 30 |
| 4. Profile setup | E2E-066 – E2E-081 | 16 |
| 5. Account created & dashboard | E2E-082 – E2E-095 | 14 |
| 6. Trades — navigation & layout | E2E-096 – E2E-110 | 15 |
| 7. Trades — filters & search | E2E-111 – E2E-128 | 18 |
| 8. Trades — cards & detail | E2E-129 – E2E-154 | 26 |
| 9. Market tab | E2E-155 – E2E-177 | 23 |
| 10. News tab | E2E-178 – E2E-195 | 18 |
| 11. Opinion tab | E2E-196 – E2E-205 | 10 |
| 12. Advisors tab | E2E-206 – E2E-215 | 10 |
| 13. Notifications | E2E-216 – E2E-224 | 9 |
| 14. Search | E2E-225 – E2E-233 | 9 |
| 15. Account & settings | E2E-234 – E2E-248 | 15 |
| 16. Stock details | E2E-249 – E2E-256 | 8 |
| 17. Tab order & navigation | E2E-257 – E2E-264 | 8 |
| 18. Error handling — login/input | E2E-265 – E2E-276 | 12 |
| 19. Error handling — UI | E2E-277 – E2E-284 | 8 |
| 20. Performance & stability | E2E-285 – E2E-292 | 8 |
| 21. Security & data | E2E-293 – E2E-300 | 8 |
| 22. Trades extended | E2E-301 – E2E-315 | 15 |
| 23. Market extended | E2E-316 – E2E-330 | 15 |
| 24. News extended | E2E-331 – E2E-345 | 15 |
| 25. Opinion extended | E2E-346 – E2E-355 | 10 |
| 26. Advisors extended | E2E-356 – E2E-365 | 10 |
| 27. Notifications extended | E2E-366 – E2E-372 | 7 |
| 28. Search extended | E2E-373 – E2E-380 | 8 |
| 29. Account extended | E2E-381 – E2E-390 | 10 |
| 30. Stock detail extended | E2E-391 – E2E-400 | 10 |
| 31. Accessibility | E2E-401 – E2E-408 | 8 |
| 32. Regression & smoke | E2E-409 – E2E-418 | 10 |
| 33. Edge — data & state | E2E-419 – E2E-428 | 10 |
| 34. Edge — UI & interaction | E2E-429 – E2E-438 | 10 |
| 35. Performance extended | E2E-439 – E2E-448 | 10 |
| 36. Security extended | E2E-449 – E2E-458 | 10 |
| 37. Compatibility | E2E-459 – E2E-468 | 10 |
| 38. Installation & update | E2E-469 – E2E-478 | 10 |
| 39. Localization | E2E-479 – E2E-488 | 10 |
| 40. Analytics & non-functional | E2E-489 – E2E-498 | 10 |
| 41. Final regression | E2E-499 – E2E-520 | 22 |
| **Total** | **E2E-001 – E2E-520** | **520** |

---

**End of E2E Test Case Sheet.**  
Use this document for manual execution, automation mapping, or regression planning. Adjust priorities and steps to match your environment and app version.

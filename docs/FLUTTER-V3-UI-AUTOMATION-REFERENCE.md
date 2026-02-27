# Flutter V3 UI – Routes, Buttons & Connections (Automation Reference)

This document describes all **routes**, **buttons**, **navigation**, and **backend connections** in the Finosauras Flutter app so that Cursor (or any automation) can reliably drive the UI and understand data flow.

---

## 1. App structure & routing

- **Router**: `auto_route` (generated: `lib/presentation/routes/routes.gr.dart`).
- **Root**: `WrapperPageRoute` at path `/`, which hosts `AutoRouter()` and global listeners.
- **Entry**: Initial route is **Splash** (`Routes.splash`). From there the app goes to Onboarding, Login, or Main.
- **Main shell**: `MainScreenRoute` at path `main` hosts the **bottom navigation** with 5 tabs.

---

## 2. Route list (paths & parameters)

All paths are relative to the app's route tree. Use these for deep links or automation navigation.

### 2.1 Auth & onboarding (root level)

| Route constant / class | Path | Description |
|------------------------|------|-------------|
| `Routes.splash` | `splash` | Splash screen (initial). Decides: Onboarding vs Main. |
| `Routes.featuresOnboarding` | `features-onboarding` | Features onboarding. |
| `Routes.onboarding` | `onboarding` | Main onboarding. |
| `Routes.login` | `login` | Login (phone input). |
| `Routes.otpVerification` | `otp-verification` | OTP verification after login. |
| `Routes.profileSetup` | `profile-setup` | Profile setup after signup. |
| `Routes.accountCreated` | `account-created` | Account created confirmation. |

**Route classes (for `context.router.push/replace`):**

- `SplashScreenRoute()`
- `FeaturesOnboardingScreenRoute()`
- `OnboardingScreenRoute()`
- `LoginScreenRoute()`
- `OTPVerificationScreenRoute()`
- `ProfileSetupScreenRoute()`
- `AccountCreatedScreenRoute()`

### 2.2 Main shell (tabs under `main`)

| Tab index | Route constant | Path | Route class |
|-----------|----------------|------|-------------|
| 0 | (home-new) | `home-new` | `HomeScreenRoute()` |
| 1 | `Routes.market` | `market` | `MarketScreenRoute()` (optional `payload`) |
| 2 | `Routes.news` | `news` | `NewsScreenRoute()` |
| 3 | `Routes.opinion` | `opinion` | `OpinionScreenRoute()` |
| 4 | `Routes.advisors` | `advisors` | `AdvisorsScreenRoute()` |

**Note:** Default "home" tab for main is **Trade** in some deep links; in the current UI the first tab is **Home** (`HomeScreenRoute`), then Market, News, Opinions, Advisors.

### 2.3 Detail routes (under wrapper, not tabs)

| Route constant | Path | Parameters | Route class |
|----------------|------|------------|-------------|
| Market live trade | `market/markets_live_trade/:ticker` | `ticker` (String) | `MarketTabsScreenRoute(ticker: ticker)` |
| Stock details | `market/stock_details/:ticker` | `ticker` | `StockDetailsScreenRoute(ticker: ticker)` |
| Stock recommendations | `market/stock-recommendations/:ticker` | `ticker` | `StockRecommendationsScreenRoute(ticker: ticker)` |
| Trade live (by ticker) | `trade/trade_live_trades/:ticker` | `ticker` | `TradeScreenRoute()` with ticker in path |
| Advisors details | `advisors/advisors_details` | Query: `id`, `sebi`, `source`, `name` | `AdvisorsDetailsScreenRoute(id:, isSEBI:, isSourcePDF:, name:)` |
| Sector sentiment details | `sector-sentiment/sector-sentiment_details/:sectorName` | `sectorName` | `SectorSentimentDetailsScreenRoute(sectorName: sectorName)` |

### 2.4 Standalone routes (overlays / full screen)

| Route constant | Path | Route class |
|----------------|------|-------------|
| `Routes.search` | `search` | `SearchScreenRoute()` |
| `Routes.placeOrder` | `place-order` | `PlaceOrderScreenRoute()` |
| `Routes.newsSearch` | `news-search` | `NewsSearchScreenRoute()` |
| `Routes.searchStock` | `search-stock` | `SearchStockScreenRoute()` |
| `Routes.pdfView` | `pdf-view` | `PdfViewScreenRoute(url:, ...)` (args from `routes.gr.dart`) |
| `Routes.notifications` | `notifications` | `NotificationPageRoute()` |
| `Routes.alert` | `alert` | `AlertSettingsScreenRoute()` |
| `Routes.customAlert` | `custom-alert` | `CreateCustomAlertScreenRoute(customAlert?: AlertDetails)` |
| `Routes.profile` | `profile` | `ProfileScreenRoute()` |
| `Routes.editProfile` | `edit-profile` | `EditProfileTabRoute()` |
| `Routes.account` | `account` | `AccountScreenRoute()` |
| `Routes.support` | `support` | `SupportScreenRoute()` |
| `Routes.webView` | `webview` | `WebViewScreenRoute(url: String)` |
| `Routes.askAiDetailsChat` | `ask-ai-chat` | `AskAiDetailsChatPageRoute()` |

---

## 3. Buttons & actions (what to tap for automation)

### 3.1 App bar (CustomAppBar)

- **Leading (left):** Menu/logo tap  
  - **Logged in:** `context.router.push(AccountScreenRoute())`  
  - **Guest:** Snackbar "Login for free…", no navigation.  
- **Center:** Search field (tap)  
  - **Logged in:** Clears search state, then `context.router.push(SearchScreenRoute())`  
  - **Guest:** Same snackbar, no push.  
- **Actions (right):** Notification bell  
  - **Logged in:** `context.router.push(NotificationPageRoute())`  
  - **Guest:** Snackbar "Login for free…".

**Semantics for automation:** Search hint "Search…", notification icon button.

### 3.2 Bottom navigation bar (main screen)

- **Index 0 – HOME:** `HomeScreenRoute` (tracking: homeTabClicked).  
- **Index 1 – TRENDING:** `MarketScreenRoute` (marketTabClicked).  
- **Index 2 – NEWS:** `NewsScreenRoute` (newsTabClicked).  
- **Index 3 – OPINIONS:** `OpinionScreenRoute` (sectorSentimentTabClicked).  
- **Index 4 – ADVISORS:** `AdvisorsScreenRoute` (advisorTabClicked).

**Guest:** Only index 0 is allowed without login; indices 1–4 show snackbar and do not switch tab (optional: after 5s `maybePop`).

**Badges:** TRADES and ADVISORS can show count badges (e.g. `totalTrade`, `totalAdvisorCount`).

### 3.3 Drawer (CustomDrawer) – only when logged in

| Item (title text) | Action |
|-------------------|--------|
| Profile picture + edit icon | Push `EditProfileTabRoute()` |
| "Profile" | Pop drawer, push `ProfileScreenRoute()` |
| "Notification Settings" | Push `AlertSettingsScreenRoute()` |
| "Check Advisor Credibility" | Open URL: `Config.advisorCredibilityUrl` (external) |
| "How To Use Finosauras" | Open URL: `Config.howToUseFinosaurasUrl` (external) |
| "Assumption" | Show dialog `AssumptionsScreen` |
| "Disclaimer" | Show dialog `DisclaimerScreen` |
| "Privacy Policy" | Open `https://www.finosauras.com/privacy-policy` |
| "Terms of Service" | Open `https://www.finosauras.com/terms-of-service` |
| "FAQS" | Show dialog `FAQScreen` |
| "Support" | Dispatch `SupportEvent.started(mobileNumber)`, push `SupportScreenRoute()` |
| "Logout" | `AuthEvent.logout()`, delete FCM token, pop drawer |
| "Invite Your Trade Buddy" | `UserEvent.shareAppLink()`, open invite link (e.g. onelink.to/fino-share) |

Footer shows app version via `Config().getAppVersion()`.

### 3.4 Auth flow – key buttons

- **Splash:** Decides route: `OnboardingScreenRoute()` or `MainScreenRoute()`.  
- **Onboarding:** CTA → `FeaturesOnboardingScreenRoute()`.  
- **Features onboarding:** CTA → `LoginScreenRoute()`.  
- **Login:** Phone submit → (on success) `replace(OTPVerificationScreenRoute())`.  
- **OTP:** Success → replace to next (e.g. ProfileSetup or Main); "Resend" / back can lead to `LoginScreenRoute()`.  
- **Profile setup:** Submit → `replace(AccountCreatedScreenRoute())` then typically to Main.  
- **Account created:** Continue → `MainScreenRoute()` (or equivalent).  
- **Login dialog (guest):** "Login with OTP" → `LoginScreenRoute()`, "Close" → `maybePop()`.

### 3.5 Screens that push login or search

- Many screens (e.g. Market, Stock details, Advisors, Live trade cards) call `context.router.push(LoginScreenRoute())` when the user is guest and tries a protected action.  
- Sector sentiment details: "Search stock" → `SearchStockScreenRoute()`.  
- Chat: "Place order" → `PlaceOrderScreenRoute()`.  
- Notifications screen: can push `AlertSettingsScreenRoute()` or tab/detail routes.

---

## 4. Deep links

Handled in `getRedirectRouteInfoFromDeepLink(Uri uri)` in `routes.dart`. External path is mapped to a `PageRouteInfo` (e.g. `MainScreenRoute(children: [...])` or detail routes).

| External path | Result |
|---------------|--------|
| `/` or empty | `MainScreenRoute(children: [TradeScreenRoute()])` |
| `market` | `MainScreenRoute(children: [MarketScreenRoute()])` |
| `market/markets_live_trade/:ticker` | `MarketTabsScreenRoute(ticker: ticker)` |
| `trade` | `MainScreenRoute(children: [TradeScreenRoute()])` |
| `trade/trade_live_trades/:ticker` | `MarketTabsScreenRoute(ticker: ticker)` |
| `home` | `MainScreenRoute(children: [HomeScreenRoute()])` |
| `alert` | `MainScreenRoute(children: [AlertSettingsScreenRoute()])` |
| `market/alert` | Same as alert. |
| `sectorSentiment` | `MainScreenRoute(children: [SectorSentimentScreenRoute()])` |
| `sectorSentiment/sectorSentimentDetails/:sectorName` | `SectorSentimentDetailsScreenRoute(sectorName: decoded)` |
| `advisors` | `MainScreenRoute(children: [AdvisorsScreenRoute()])` |
| `advisors/details/:id?...sebi&source&name` | `AdvisorsDetailsScreenRoute(id:, isSEBI:, ...)` |
| `markets_live_trade/:ticker` | `MarketTabsScreenRoute(ticker:)` |

If the path already starts with `main`, no transformation is applied (internal route).

---

## 5. Backend / API connections

### 5.1 Base URLs (Config)

- **Production:** `https://backend.finosauras.com/api/`  
- **Development:** `https://nodeapi.finosauras.com/api/`  

(From `lib/config.dart`, `Config.baseUrl`.)

### 5.2 HTTP client

- **Service:** `HttpService` (Dio) in `lib/infrastructure/core/http/http.dart`.  
- **Timeouts:** 75 s (send, connect, receive).  
- **Interceptors:** Auth (token etc.) and logging.

### 5.3 Key API areas (for automation / mocking)

- **Auth:** e.g. `app/auth/initialize` (POST, mobile), user details (e.g. `app/v1/user`).  
- **Home:** `v3/home/category/recommendation`, `v3/home/trending/recommendation`, `v3/home/news/recommendation`, `v3/home/sector/recommendation`, `v3/home/period/recommendation`.  
- **Market:** `v3/getLiveDataForMarket`, `v3/getLiveDataForMarketIndex` (plus query params: page, limit, category, period, upside, sortBy, dates, search).  
- **Trade:** Trade list/detail endpoints (see `lib/infrastructure/trade/datasource/trade_datasource.dart`).  
- **Search:** Search datasource (e.g. stocks, advisors, sectors).  
- **News:** News datasource.  
- **Alert:** Alert CRUD (see `lib/infrastructure/alert/datasource/alert_remote_datasource.dart`).  
- **Bookmark:** Bookmark datasource.  
- **Advisors / sector sentiment:** Respective datasources under `lib/infrastructure/`.

Support and other features use the same `HttpService` and base URL.

### 5.4 External URLs (no API, open in browser/WebView)

- Advisor credibility: `Config.advisorCredibilityUrl` → `https://www.finosauras.com/check-stock-market-telegram-channel`  
- How to use: `Config.howToUseFinosaurasUrl` → `https://www.finosauras.com/how-to-use-finosauras-app`  
- Privacy: `https://www.finosauras.com/privacy-policy`  
- Terms: `https://www.finosauras.com/terms-of-service`  
- Invite: e.g. `https://onelink.to/fino-share`

---

## 6. State & navigation tips for automation

- **Auth:** `AuthBloc` – `isUnAuthenticated` controls guest vs logged-in behavior (drawer, app bar, bottom bar, push Login).  
- **Tabs:** `AutoTabsRouter.of(context).activeIndex` and `setActiveIndex(index)`; tab change also dispatches `TradeEvent.selectBottomBarTab(index)`.  
- **Search:** `SearchBloc` – `SearchEvent.clear()` before opening search screen; `SearchEvent.search(query)` for typing.  
- **Router:** Use `context.router.push(Route())`, `context.router.replace(Route())`, `context.router.maybePop()` for back.

---

## 7. File reference (for Cursor)

| Purpose | File(s) |
|--------|--------|
| Route definitions & deep link mapping | `lib/presentation/routes/routes.dart` |
| Route name constants | `lib/presentation/routes/routes_name.dart` |
| Generated route classes | `lib/presentation/routes/routes.gr.dart` |
| Main shell & bottom nav | `lib/presentation/pages/view/main_page.dart` |
| App bar | `lib/presentation/core/custom_app_bar.dart` |
| Drawer | `lib/presentation/core/custome_drawer.dart` |
| Config & base URL | `lib/config.dart` |
| HTTP client | `lib/infrastructure/core/http/http.dart` |

Use this document together with the codebase to create and maintain UI automation (e.g. Cursor-driven flows, integration tests, or deep-link tests).

---

## 8. Implications for Appium / E2E automation (this project)

- **Locators:** Prefer semantics where available: e.g. search hint `"Search…"`, notification icon button. Route names (e.g. `search`, `notifications`, `account`) can be used to assert current screen after navigation.
- **Tab indices:** Bottom bar: **0 = Home**, **1 = Market (TRENDING)**, **2 = News**, **3 = Opinions**, **4 = Advisors**. Our tests use "Trades" for the first tab; if the app shows **Home** first, ensure selectors match (e.g. first tab = Home content, not legacy Trades).
- **Guest vs logged-in:** Guest can only use tab 0; tabs 1–4 show snackbar "Login for free…". App bar: Search and Notification tap also show that snackbar when guest. Use `SharedSetup.setupWithAuth()` for tests that need Market/News/Opinions/Advisors/Search/Notifications.
- **Drawer:** Only when logged in. Key items: "Profile", "Notification Settings" → `AlertSettingsScreenRoute()`, "Support", "Logout", "Privacy Policy", "Terms of Service". Useful for E2E-208–216 (Account), Notifications/Settings, Logout, Help/Support.
- **Deep links:** Section 4 paths can be used for deep-link tests (E2E gaps 501–520). Launch app with intent/extras or custom scheme to open e.g. `market`, `market/markets_live_trade/RELIANCE`, `advisors`, `alert`.
- **Auth flow:** Splash → Onboarding → Features onboarding → Login → OTP → Profile setup → Account created → Main. Matches `OnboardingTest`, `LoginTest`, `ProfileTest`, `DashboardTest` and no-auth base flow.
- **Verification:** See `docs/E2E-VERIFICATION.md` for status of all 600 manual cases (AUTOMATED / SKIPPED / GAP).

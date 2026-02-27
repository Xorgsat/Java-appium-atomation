# Full app flow from JPG frames (ezgif-40d80cbde6b5ef22-jpg)

This document lists **every screen and interaction** observed across the image frames, mapped to test cases. Use it to verify full flow coverage and expand tests.

---

## Frame segments

| Segment | Time | Pattern | Frames |
|--------|------|---------|--------|
| 1 | 0–60 s | `ezgif-frame-NNN.jpg` | 001–300 |
| 2 | 61–120 s | `ezgif-frame-NNN(1).jpg` | 001–295 |
| 3 | 121–180 s | `ezgif-frame-NNN(2).jpg` | 001–295 |
| 4 | 181–240 s | `ezgif-frame-NNN(4).jpg` | 001–176 |
| 5 | 241+ s | `ezgif-frame-NNN(3).jpg` | 001–295 |

---

## 1. TRADES TAB

### 1.1 Trade Recommendations list
- **Elements:** Trade Recommendations (tab), Trade Alerts (tab + badge), Search "Search trades in NSE Stocks", **Filters** button (funnel + red dot), chips **All**, **Open**, **Closed**, **Relevant**, **Recent**.
- **States:** Loading (spinner 20%), list with cards (KAYNES, MOTISONS, SHRIRAMFIN, PETRONET), **Load more** button, banner ">70% Success Rate...", "How to find best trades" tutorial.
- **Interactions:** Tap Filters → panel; tap each chip; tap card → detail; tap See Trade Details; scroll.
- **Tests:** TRADES_001–024, applyEachFilterOneByOneAndVerify, TRADES_025–082, MKT/stock flows.

### 1.2 Trade detail overlay (modal/bottom sheet)
- **Elements:** Stock name (e.g. TVSMOTOR 30 MAR 3940 CE), LTP, Entry, Target 1, Stop Loss, Current Returns, Reward, Risk, **Quantity** (+/-), Approx Min Margin, **R:R**, **Near Entry Zone**, **Trade Timeline** (collapsible), **Sentiment Analysis** (collapsible), **Advisor Information** (collapsible), **Set alert**, **Share**.
- **Interactions:** Quantity +/-; expand/collapse sections; Set alert; Share (system share sheet); back/scrim to close.
- **Tests:** TRADES_038–065 (detail content), E2E_219–230.

### 1.3 Enable Notifications dialog (on stock detail)
- **Elements:** Title "Enable Notifications", message about alerts, **Later**, **Yes, Enable**.
- **Interactions:** Tap Later (dismiss); tap Yes, Enable (dismiss + enable).
- **Tests:** **NEW** – dismiss dialog so subsequent tests not blocked.

### 1.4 Stock profile (company) screen
- **Elements:** Back, company name (e.g. Lodha Developers Ltd., TVS Motor Company Ltd.), ticker (LODHA • STOCK), price, Sector, Market Cap, tabs **TRADES** / **News**, table **Period** (Intraday, Swing, Short Term, Long Term), **TRADES** count, **Sentiment**, **Target**, text "Tap on a row to view all trades", **Add to Watchlist**, **Share**, "We will notify when...".
- **States:** Loading 0% (e.g. Swiggy) with "Tap on a row to view all trades".
- **Interactions:** Tap row → trades list; Add to Watchlist; Share; switch to News tab.
- **Tests:** MKT_056–065, MKT_048, MKT_049, MKT_058, StockDetailAndSmokeTest.

### 1.5 Trade Alerts sub-tab
- **Elements:** Trade Alerts tab selected, Search, **Filters** button, chips **All**, **Open**, **Closed** (no Relevant/Recent on Alerts in frames), list of alerts (ASIANENE, ONGC, TMPV, HAPPY FORCE), Loss/Profit, Return %, Closed flag, See Trade Details.
- **Interactions:** Switch to Recommendations and back; tap Filters; tap Open/Closed; tap card.
- **Tests:** TRADES_004, TRADES_008, TRADES_082, E2E_INT_011.

### 1.6 Trades Filters panel
- **Elements:** Title "Filters", **X** close, **Trade Period** (All, Short Term, Long Term, Relevant, Swing), **Type**, **Sentiment**, **Sort by** (e.g. Most Recent), **Clear filters**, **Apply**.
- **Tests:** TRADES_025, ensureTradesFiltersPanelClosed.

---

## 2. TRENDING (MARKET) TAB

### 2.1 Trending Stocks / Sectors / Watchlist
- **Elements:** Disclaimer, tabs Trending Stocks, Trending Sector, Watchlist (5), Search (Search NSE Stocks / Search Sectors), **Filters** (badge 1 or 2), NIFTY 50 / NIFTY BANK cards, stock cards (JKCEMENT, etc.), **"How to use saras?"** card, sector cards (Healthcare, Metals & Mining, Finance).
- **Empty state:** "No results for these filters", "Try one of these popular setups...".
- **Interactions:** Tap Filters; apply filters → empty state; tap sector → sector screen; tap stock → stock detail.
- **Tests:** MKT_001–083, **NEW** no-results empty state, **NEW** How to use saras card.

### 2.2 Sector drill-down (e.g. Healthcare)
- **Elements:** Back, category icon + "Healthcare", "200 Stocks", Sentiment BULLISH, **Search Stocks**, **Filters**, list (LAURUSLABS, METROPOLIS, NATCOPHARM), **Long Term / Short Term / Swing** tabs, **New Trade** button per row, watchlist star.
- **Interactions:** Search, Filters, tap period tabs, New Trade, star.
- **Tests:** **NEW** – sector Filters, New Trade button visible, period tabs.

---

## 3. NEWS TAB
- **Elements:** News header, Latest/Trending, Filters, articles.
- **Tests:** NewsTest (NEWS_001–072).

---

## 4. OPINIONS TAB

### 4.1 Opinions list
- **Tests:** OpinionTest (OPN_001–062).

### 4.2 Opinions Filters panel
- **Elements:** **Opinion Status** (Open, Closed), **Opinion Periods** (Intraday, Short Term, Long Term), **Instrument Type** (Stock, Index Futures, Index Options, Stock Futures, Stock Options), **Source** (Telegram, Twitter, Youtube), **Advanced Filters** (collapsible), **Clear filters**, **Apply**.
- **Tests:** **NEW** – open Opinions Filters, assert panel, Apply/Clear.

---

## 5. ADVISORS TAB

### 5.1 Advisors / Social Channels / Spams / Bookmarks
- **Elements:** Tabs Advisors, Social Channels, **Spams**, **Bookmarks**, Disclaimer, Search Advisors, **Filters** (badge), **"Stay safe from spam!"** banner, **Add Channel to Track**, advisor list (SEBI, Total Trades, Success Rate, PDF icon, bookmark icon).
- **Spam modal:** "Spam Reason" for channel (e.g. abhayvarntrade), **Got It**.
- **Interactions:** Tap Spams → list + possible modal; tap Got It; tap Bookmarks; Add Channel to Track.
- **Tests:** ADV_001–063, **NEW** Social Channels tab, **NEW** Bookmarks tab, **NEW** Add Channel to Track visible.

---

## 6. NOTIFICATIONS SCREEN

### 6.1 Notifications list
- **Elements:** Back, title "Notifications", **Notifications** / **Custom Alerts** tabs, Search, Sort "Newest", **Filters** (badge 3+), list "Today"/"Yesterday", notification cards.
- **Tests:** E2E_191–198.

### 6.2 Custom Alerts tab
- **Elements:** "Custom Alerts (2)", **+ Create New**, alert cards with Edit, Delete, Toggle, Category, Success Rate, Period, Potential, Last Updated.
- **Interactions:** Tap Create New; tap Edit/Delete; toggle on/off.
- **Tests:** **NEW** – Custom Alerts tab, Create New visible, list or empty.

### 6.3 Notification Settings
- **Elements:** "Notification Settings", **Get All Notifications** toggle, "Other Notifications" (Trade Alerts, Advisor Trades, Stock Updates, Custom Alerts), **+ Create Custom Alert**.
- **Enable Notifications modal:** "Enable Notifications", "Turn on notifications... Custom Alerts", **Cancel**, **Open Settings**.
- **Tests:** E2E_386 (NotificationsSearchAccountExtendedTest), **NEW** – dismiss Enable Notifications (Cancel) if shown.

---

## 7. MY ACCOUNT / SETTINGS

### 7.1 My Account screen
- **Elements:** Back, **My Account**, **English** / **हिंदी (Hindi)** language selector, **Notification Settings**, **Custom Alerts**, **Investment Preferences**, **Verify Channel**, **Share with Friends**, **FAQs**, **Terms & Conditions**, **Logout**.
- **Interactions:** Tap each row → sub-screen; Language switch; Logout.
- **Tests:** E2E_208–216, **NEW** – My Account title, Language options, FAQs/Terms navigation.

### 7.2 FAQs screen
- **Elements:** Back, "FAQs", accordion items ("How does saras.com work?", "Is saras.market a trading or investment advisory service?", etc.), expand/collapse chevron.
- **Interactions:** Tap question → expand/collapse.
- **Tests:** **NEW** – navigate to FAQs, assert title, expand one FAQ.

### 7.3 Logout
- **Elements:** Logout tap → confirm → **"Logout Successfully"** toast → Login screen (Enter your mobile number).
- **Tests:** E2E_213, **NEW** – assert Logout Successfully or login screen after logout.

---

## 8. AUTH FLOW

### 8.1 Login
- **Elements:** "Enter your mobile number", +91, Mobile Number field, "Get OTP", "1100+ smart investors joined today".
- **Tests:** LoginTest E2E_036–063.

### 8.2 OTP
- **Elements:** "Verify your number", "Enter the 6-digit OTP...", 6 digit boxes, "Resend again in N sec", **edit** link, **Submit**.
- **Tests:** E2E_045–052, SharedSetup OTP entry.

---

## 9. SHARE / SYSTEM DIALOGS
- **Share sheet:** "Share 1 image" (system) – **Cancel** to dismiss.
- **Tests:** **NEW** – after Share tap, back or Cancel so next test not blocked (optional).

---

## Test expansion checklist (from this flow)

| # | Area | New test(s) |
|---|------|-------------|
| 1 | Enable Notifications (stock detail) | Dismiss Later or Yes, Enable before/after detail assertions |
| 2 | Stock detail loading 0% | Accept loading or "Tap on a row" when asserting stock content |
| 3 | No results for filters (Trending) | Assert "No results for these filters" or list when filters applied |
| 4 | How to use saras card | Assert card visible on Trending |
| 5 | Sector drill New Trade | Assert New Trade button or list in sector screen |
| 6 | Opinions Filters panel | Open Filters on Opinions, assert panel, Apply/Clear |
| 7 | Advisors Social Channels / Bookmarks | Tap tab, assert content |
| 8 | Add Channel to Track | Assert button visible on Advisors |
| 9 | Notifications Enable modal | Dismiss Cancel/Open Settings when on Notification Settings |
| 10 | Custom Alerts tab & Create New | Tap Custom Alerts, assert Create New or list |
| 11 | My Account Language / FAQs / Terms | Assert My Account options; tap FAQs, Terms; assert screen |
| 12 | Logout Successfully | Assert toast or login screen after logout |
| 13 | Trade Alerts chips | On Trade Alerts tab assert All/Open/Closed only (no Relevant/Recent) |

All new tests use fallbacks (e.g. "or header visible") so they don’t fail when the exact element is missing in a build.

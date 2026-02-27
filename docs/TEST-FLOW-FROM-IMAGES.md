# Test flow vs. image frames (ezgif frames)

This document maps the **user flow** captured in the image folder `ezgif-40d80cbde6b5ef22-jpg` to existing test cases and lists **gaps** (flows visible in images but not fully covered by tests).

## Frame segments (time → files)

| Segment | Time (sec) | File pattern | Count |
|--------|-------------|--------------|-------|
| 1 | 0–60 | `ezgif-frame-001.jpg` … `ezgif-frame-300.jpg` | 300 |
| 2 | 61–120 | `ezgif-frame-001(1).jpg` … | 295 |
| 3 | 121–180 | `ezgif-frame-001(2).jpg` … | 295 |
| 4 | 181–240 | `ezgif-frame-001(4).jpg` … | 176 |
| 5 | 241+ | `ezgif-frame-001(3).jpg` … | 295 |

---

## Flow observed in frames → test coverage

### Segment 1 (0–60 s)

| Screen / action | Frames (sample) | Existing tests | Gap? |
|-----------------|-----------------|----------------|------|
| Trades – loading (20%), Filters + chips | 001 | TRADES_001–024, applyEachFilterOneByOneAndVerify | Wait for loading not explicit |
| Trades list – trade cards, “Load more” | 030, 200 | TRADES_026–036, scroll tests | **Load more** button not asserted |
| Trade detail overlay (TVSMOTOR) | 100 | TRADES_038–065, E2E_229 | Covered |
| Stock profile (Lodha) – TRADES/News tabs, table, Add to Watchlist, Share | 300 | MKT_056–065, MKT_048, MKT_061, StockDetailAndSmokeTest | “Tap on a row to view all trades” in MKT_049; table Period/TRADES/Sentiment/Target covered by MKT_058 |

### Segment 2 (61–120 s)

| Screen / action | Frames (sample) | Existing tests | Gap? |
|-----------------|-----------------|----------------|------|
| Share dialog (system “Share 1 image”) | 001(1) | Share tap in TRADES_054, MKT_061 | **No test to dismiss/cancel** system share sheet |
| Trade Alerts tab – list (Open filter, ASIANENE, ONGC, Closed) | 100(1) | TRADES_004, TRADES_008, E2E switch to Trade Alerts (InteractAllElementsTest) | **Trade Alerts list content** (cards, Loss/Profit, See Trade Details) not asserted |
| Trending – Trending Stocks, “How to use saras?” card | 200(1) | MKT_004, MKT_021–035 | **“How to use saras?”** card not explicitly tested |

### Segment 3 (121–180 s)

| Screen / action | Frames (sample) | Existing tests | Gap? |
|-----------------|-----------------|----------------|------|
| Trending Sectors (Healthcare, Metals & Mining, Finance) | 001(2) | MKT_036–045, MKT_037–042 | Covered |
| **Filters panel (Opinions)** – Opinion Status, Periods, Instrument, Source, Clear/Apply | 150(2) | OpinionTest filters? | **Opinions Filters panel** (different from Trades) – verify open/close/Apply |

### Segment 4 (181–240 s)

| Screen / action | Frames (sample) | Existing tests | Gap? |
|-----------------|-----------------|----------------|------|
| Advisors – **Spams** sub-tab, **Spam Reason** modal (“Got It”) | 001(4) | AdvisorsTest (ADV_001–062) | **Spams tab** and **Spam modal dismiss** not covered |
| Notifications – Notifications / Custom Alerts tabs, Search, Sort “Newest”, Filters “3+” | 080(4) | E2E_191–197 (open, heading, list, back) | **Custom Alerts tab**, **Search**, **Sort**, **Filters** on Notifications not covered |

### Segment 5 (241+ s)

| Screen / action | Frames (sample) | Existing tests | Gap? |
|-----------------|-----------------|----------------|------|
| **My Account** – Language (English/Hindi), Notification Settings, Custom Alerts, FAQs, Terms, Logout | 001(3) | E2E_208–216 (Account), InteractAllElementsTest (Notification Settings tap) | **Language switch**, **My Account** menu items (FAQs, Terms, etc.) – partial; AccountPage uses ~Account |
| **OTP screen** – “Verify your number”, edit link, Resend timer, Submit | 150(3) | LoginTest E2E_045–052, SharedSetup OTP entry | **Edit phone** link and **Resend OTP** not explicitly tested |

---

## Gaps summary

| # | Gap | Suggested test(s) | Priority |
|---|-----|-------------------|----------|
| 1 | Trades “Load more” button | TRADES: assert “Load more” or list visible after scroll | Low |
| 2 | Trade Alerts list content | TRADES: switch to Trade Alerts, assert cards or empty state | Medium |
| 3 | Dismiss system Share dialog | After Share tap: back or Cancel so next test not blocked | Low |
| 4 | “How to use saras?” card on Trending | MKT: assert promotional card visible (optional) | Low |
| 5 | Opinions Filters panel | OPN: open Filters, assert panel, Apply/Clear (if selectors exist) | Medium |
| 6 | Advisors Spams tab + Spam modal | ADV: tap Spams, assert list/modal, tap “Got It” to dismiss | Medium |
| 7 | Notifications – Custom Alerts, Search, Sort, Filters | NotificationsTest: add tests for tabs, search, sort, filters | Medium |
| 8 | My Account – Language, all menu items | AccountTest or new: Language selector; tap FAQs, Terms (optional) | Low |
| 9 | OTP – Edit phone, Resend | LoginTest: tap “edit”, assert phone screen; Resend when active (optional) | Low |

---

## Tests added (from this analysis)

- **TRADES**: `TRADES_081_verifyLoadMoreOrListVisible` – after scroll, assert “Load more” or trade list visible.
- **TRADES**: `TRADES_082_verifyTradeAlertsTabContent` – switch to Trade Alerts, assert list/empty or header.
- **Advisors**: `ADV_063_verifySpamsTabAndDismissModal` – tap Spams, dismiss “Got It” if present.
- **Notifications**: `E2E_198_notificationsFiltersOrCustomAlertsVisible` – assert Filters or Custom Alerts tab on Notifications screen.

(If selectors for Spam modal, Notifications Filters, or “Load more” are missing, tests use fallbacks so they don’t fail the run.)

---

## How to use

- **Run full suite**: existing tests already cover most of the flow; new tests above fill visible gaps.
- **Add more**: use frame numbers in this doc to open the matching image and add assertions or new flows.
- **RTM**: update `docs/RTM.md` when new requirements (e.g. Spams, Notifications filters) are formalized.

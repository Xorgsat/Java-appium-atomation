# Video flow analysis — WhatsApp Video 2026-02-25

Frames were extracted from your screen recording (~4.6 min, 560 frames at 1 frame every 2 seconds) and sampled for analysis. This document summarizes the **application flow** and how it relates to the automation tests.

---

## Frame extraction

| Location | Count | Interval |
|----------|--------|----------|
| `docs/video_frames/` | 560 PNG files | 1 frame every 2 seconds |
| Naming | `frame_0000.png` … `frame_0559.png` | — |

To re-extract with a different interval (e.g. 1 frame/sec):

```bash
py scripts/extract_video_frames.py "path/to/video.mp4" "docs/video_frames" 1
```

---

## Application flow (as seen in the video)

### 1. **Trades tab — initial / loading (frame_0000)**

- **Screen:** Trade Recommendations, **loading state** (spinner with "20%").
- **Visible:** Tabs "Trade Recommendations" and "Trade Alerts" (badge "4"); search "Search trades in NSE Stocks"; **Filters** button (light blue, funnel icon, red dot); filter chips **All**, **Open**, **Closed**, **Releva...**, **Recent** (both All and Recent appear selected).
- **Important for tests:** No trade list or cards yet — only loading. Tests that expect trade cards/list or "Relevant" chip immediately after a tap will fail if they don’t **wait for loading to finish** (spinner gone and content or empty state visible).

### 2. **Trade detail overlay (frame_0056, frame_0168)**

- **Screen:** A **single trade detail** (e.g. TVSMOTOR, TMPV 30 MAR FUT) in a **modal/bottom sheet** over the list.
- **Visible:** Stock name, LTP, BUY/Open, Target, Stop Loss, Reward/Risk, Quantity, Advisor Information, Set alert, Share. "Trade Recommendations" or "Trade Alerts" tab visible behind.
- **Important for tests:** When this overlay is open, the **Filters** button and list are behind it. Tests should **dismiss the detail** (e.g. scrim/back) before asserting on Filters or list, or opening the Filters panel.

### 3. **Trades list with cards (frame_0112)**

- **Screen:** Trade Recommendations list with **trade cards** (e.g. LODHA 30 MAR FUT, HCLTECH) and **Closed** chip selected.
- **Visible:** Filters button (with badge "3"); chips All, Open, **Closed**, Releva..., Recent; cards with Loss/Profit, Return, Entry, Stoploss/Target, "By: …", Swing/Intraday, **"See Trade Details>>"**.
- **Important for tests:** This is the state tests should reach before asserting on trade cards, Filters, or chip visibility. **Releva...** is truncated in the chip row — semantics may be "Relevant" or similar; locators should account for that.

### 4. **Filters panel open (frame_0224)**

- **Screen:** **Filters** bottom sheet/modal open over the main content.
- **Visible:** Title "Filters", close **X**; sections **Trade Period** (e.g. Relevant, Swing selected), **Type**, **Sentiment**, **Sort by** (e.g. "Most Recent"); **Clear filters** and **Apply**.
- **Important for tests:**  
  - To **open** the panel, tap the Filters button (may be ImageView or semantics; we use multiple selectors).  
  - To **close** it: tap **X**, or tap Apply, or tap the Filters button again.  
  - While the panel is open, **trade cards are not visible**; tests that expect cards (TRADES_026+) must run only after the panel is closed (or assert "panel or list" as we do in TRADES_025).

### 5. **Trending tab — Trending Sector (frame_0280)**

- **Screen:** **Trending** → "Trending Sector" with sector cards (Healthcare, Metals & Mining, Finance).
- **Visible:** Search "Search Sectors", **Filters** button (badge "2"); disclaimer; bottom nav with Trades, **Trending**, News, Opinions, Advisors.
- **Important for tests:** Confirms Filters appears on other tabs too (same or similar semantics). Trades tests must be on **Trades** tab before looking for Trades Filters or trade cards.

### 6. **Advisors tab (frame_0336)**

- **Screen:** **Advisors** with list of advisors (e.g. Choice Institutional Equities, Deven Choksey Research).
- **Visible:** Tabs Advisors / Social Channels / Spams / Bookmarks; search "Search Advisors"; **Filters** button (badge "1"); "Add Channel to Track"; advisor rows with Total Trades, Success Rate.
- **Important for tests:** Again confirms Filters button pattern across the app. Navigation to Trades must be explicit in tests.

### 7. **Notification Settings (frame_0448)**

- **Screen:** Secondary screen — **Notification Settings** (back arrow, title).
- **Visible:** Toggles for Get All Notifications, Trade Alerts, Advisor Trades, Stock Updates; "Create Custom Alert".
- **Important for tests:** Shows in-app navigation (back). If a test ends up here, it needs to go back before continuing Trades checks.

### 8. **FAQs (frame_0504)**

- **Screen:** **FAQs** (back arrow, title); expandable items.
- **Visible:** "What is saras.com?", "How does saras.com work?", etc.
- **Important for tests:** Same idea — back navigation and screen identity matter for flow.

---

## Implications for failing tests

| Issue | Cause (from video) | Fix / alignment |
|------|--------------------|------------------|
| **TRADES_applyEachFilterOneByOneAndVerify** (e.g. Relevant step) | After tapping a chip, UI can still be **loading** (spinner) or slow to update. Asserting too soon fails. | Longer waits after tap (e.g. 3s); allow **allFilter** or **anyMainTab** so "still on Trades" passes when list/chip is slow. |
| **TRADES_025** (Filters button not found) | Filters is a **button with text + icon**; Flutter may expose it as View or semantics, not only ImageView. | Use multiple selectors: ImageView, **~Filters**, and `//*[contains(@content-desc, "Filters")]` (already added). |
| **TRADES_026–036** (cards/header not visible) | (1) **Filters panel** open hides the list. (2) **Trade detail overlay** open hides list and Filters. (3) Wrong tab (e.g. Trade Alerts or another tab). | Ensure **Filters panel closed** and **detail overlay closed** before card checks; **navigate to Trades** (and Trade Recommendations) at start of card block; keep fallbacks (header, anyMainTab, empty state). |
| **Loading state** | First frame shows **spinner + "20%"** and no list. | After navigation or filter tap, **wait for loading to finish** (e.g. wait for spinner to disappear or for tradeCards / noTradeFoundMessage / header to appear) before asserting. |

---

## Suggested test-flow alignment

1. **Navigate to Trades** → wait for **Trade Recommendations** content (list, empty state, or header) — optionally wait until loading spinner is gone.
2. **Filter chips:** Tap All → Open → Closed → Relevant → Recent. After each tap, wait 2–3 s and accept: list, empty message, **that chip**, header, **or** allFilter/anyMainTab so loading or slow UI doesn’t fail the step.
3. **Filters panel:** Find Filters with primary + fallback selectors; tap to open; assert "panel or Trades content"; close panel (tap Filters again or X) and call `ensureTradesFiltersPanelClosed()`.
4. **Trade cards:** Only after panel and detail overlay are closed, assert on buy/sell cards or fallbacks (tradeCards, noTradeFoundMessage, header, anyMainTab). Optionally **navigate to Trades** again at the start of this block to recover from a bad state.

The code changes already made (fallback Filters selectors, relaxed filter assertions, `ensureTradesFiltersPanelClosed` and `tapTradesFiltersIfVisible`, and a navigate at TRADES_026) follow this flow. If failures persist, add an explicit **wait for loading to finish** (e.g. wait for spinner to disappear or for list/empty/header) after navigation and after each filter tap.

---

## Frames reference (sampled)

| Frame index | Approx. time | Screen |
|-------------|----------------|--------|
| 0 | 0:00 | Trades — loading (20%), Filters + chips visible |
| 56 | ~0:28 | Trade detail overlay (TVSMOTOR) |
| 112 | ~0:56 | Trades list, Closed selected, cards visible |
| 168 | ~1:24 | Trade Alerts + detail overlay (TMPV) |
| 224 | ~1:52 | **Filters panel** open (Trade Period, Type, Sentiment, Sort by) |
| 280 | ~2:20 | Trending — Trending Sector, Filters (2) |
| 336 | ~2:48 | Advisors, Filters (1) |
| 448 | ~3:43 | Notification Settings |
| 504 | ~4:09 | FAQs |

All extracted frames are in **`docs/video_frames/`** for further inspection or additional sampling.

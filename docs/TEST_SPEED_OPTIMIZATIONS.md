# Test speed optimizations (faster, not flaky)

Summary of changes made to speed up test runs while keeping stability.

## Principles

1. **Prefer condition-based waits over fixed sleeps**  
   Use `waitForVisible`, `waitForVisibleAny`, `waitForTradesListVisible`, `waitForFiltersModalOpen` so the test proceeds as soon as the UI is ready instead of waiting a fixed time every run.

2. **Short settle after tap**  
   Use `Actions.SETTLE_AFTER_TAP_MS` (400 ms) or `Actions.pause(300)` after a tap when the next step is already a wait-for-element. Avoid 1000–3000 ms sleeps when a short settle is enough.

3. **Navigation**  
   `NavigationHelper.navigateToTab` already waits for the tab and optional verify selector. Post-navigation `wait(2000)` was removed where the test immediately asserts on the same content; use `waitForVisibleAny(selectors, timeout)` when you need to wait for section content (e.g. market header, news articles).

4. **Filters modal**  
   After opening filters: `waitForFiltersModalOpen(1500)` instead of `wait(1000)`. After Apply: `waitForTradesListVisible(3000)` (or equivalent) instead of fixed sleep. After tapping a filter option: keep a short `pause(300)` for modal update.

5. **Scroll / go back**  
   After scroll or back: wait for expected content (e.g. `waitForVisibleAny([anyMainTab, marketHeader], 1500)`) instead of `wait(1500)`.

## Code changes

### Helpers

- **Actions.java**
  - Added `SETTLE_AFTER_TAP_MS = 400`.
  - `tapApplyFiltersModal` / `tapApplyFiltersModalOnly`: post-tap sleep reduced to `safeSleep(SETTLE_AFTER_TAP_MS)`.
  - `ensureFiltersModalClosed`: loop sleep 600 → 400 ms.
- **NavigationHelper.java**
  - Post-tap wait in `navigateToTab` and `tryTapAndVerify`: 1500 ms → 800 ms (verify still uses full timeout).

### Test classes

- **TradesTest**
  - Post-navigation: removed redundant `wait(2000)`; use `waitForTradesListVisible` or `waitForFiltersModalOpen` where we wait for content.
  - Filter flows: `wait(2000)`/`wait(3000)` after filter tap replaced by `waitForTradesListVisible(2500)` or similar.
  - Apply-each-filter test: each step uses `waitForTradesListVisible` instead of fixed 1500/2000/3000 ms.
  - TRADES_025: `wait(1000)` → `waitForFiltersModalOpen(1500)`.
  - Modal expand/scroll: 600 ms → `pause(SETTLE_AFTER_TAP_MS)`; 400 ms → `pause(SETTLE_AFTER_TAP_MS)`.
  - Trade detail: after tap card use `waitForVisibleAny([scrim, Back], 2500)`; after scroll use `waitForVisibleAny` or `pause(SETTLE_AFTER_TAP_MS)`.
  - Scroll tests: `wait(1000)` replaced by `waitForVisibleAny([anyMainTab, tradeRecommendationsHeader], 1500)`.
  - TRADES_081: `wait(1500)` → `waitForVisibleAny([loadMoreButton, tradeCards, tradeRecommendationsHeader], 2500)`.
  - TRADES_082: after tap Trade Alerts use `waitForTradesListVisible(2500)`.
- **MarketTest**
  - MKT_002, MKT_009: post-navigation `wait(2000)` → `waitForVisibleAny([marketHeader, trendingStocks], 3000)`.
  - MKT_018: after Read More / goBack use `waitForVisibleAny` for market/anyMainTab.
  - MKT_027–029: after tap card use `waitForVisibleAny` for Back/detail; after goBack use `waitForVisibleAny` for market content.
  - MKT_030: removed redundant `wait(2000)` after navigateToTab.
  - MKT_043, MKT_044, MKT_050: after scroll use `waitForVisibleAny([anyMainTab, marketHeader], 1500)`.
  - MKT_045, MKT_055: after tap tab use `waitForVisibleAny` for market/trending.
  - MKT_046: after navigate and after tap Watchlist use `waitForVisibleAny` for market content.
  - Many `wait(2000)` after navigate/tap replaced by `waitForVisibleAny([marketHeader, trendingStocks, anyMainTab], 2500)`.
- **NewsTest**
  - NEWS_002, NEWS_006, NEWS_007: post-navigation waits replaced by `waitForVisibleAny([newsArticles, newsFilterButton, newsHeader], 2000–3000)`.
- **OpinionTest**
  - OPN_002, OPN_006: `wait(2000)` replaced by `waitForVisibleAny([content-desc length > 5, anyMainTab], 3000)`.
  - OPN_007: removed double `wait(1000)`; assert content or anyMainTab with 4s/2s.
- **AdvisorsTest**
  - ADV_002, ADV_006: same as Opinion (waitForVisibleAny for content/anyMainTab).
  - ADV_007: same as OPN_007.

## Speed run (optional)

- `Actions.pause(ms)` and the deprecated `Actions.wait(ms)` use `effectiveWaitMs()`, which shortens waits when `-DspeedRun=true` or `RUN_FAST=true` is set.
- Use for local quick checks; avoid in CI so flakiness doesn’t increase.

## MCP / running tests

After these changes you can run the suite (e.g. with MCP or `run-all-tests.cmd`) and monitor for any new failures. If a test becomes flaky, increase the timeout in the corresponding `waitForVisibleAny` or add back a short `pause` after a specific tap.

# Enterprise Coverage Matrix (Section 1)

| Feature | Smoke | Positive | Negative | Boundary | Data | API | E2E | Offline | Security | Missing? |
|---------|-------|----------|----------|----------|------|-----|-----|---------|----------|---------|
| e2e/AppLaunchTest | Y | - | - | - | - | - | Y | - | - | |
| e2e/DashboardTest | Y | - | - | - | - | - | Y | - | - | |
| e2e/LoginTest | - | - | - | - | - | - | Y | - | - | |
| e2e/OnboardingTest | - | - | - | - | - | - | Y | - | - | |
| e2e/NotificationsTest | - | - | - | - | - | - | Y | - | - | |
| e2e/SearchTest | - | - | - | - | - | - | Y | - | - | |
| e2e/ProfileTest | - | - | - | - | - | - | Y | - | - | |
| e2e/AccountTest | - | - | - | - | - | - | Y | - | - | |
| e2e/StockDetailAndSmokeTest | Y | - | - | - | - | - | Y | - | - | |
| e2e/EdgeCasesAndSmokeTest | Y | - | - | - | - | - | Y | Y | - | |
| e2e/NotificationsSearchAccountExtendedTest | - | - | - | - | - | - | Y | - | - | |
| e2e/NewsOpinionsAdvisorsExtendedTest | - | - | - | - | - | - | Y | - | - | |
| e2e/ProfileAndValidationTest | - | - | - | - | Y | - | Y | - | - | |
| e2e/TradesExtendedTest | - | - | - | - | - | - | Y | - | - | |
| positive/TradesTest | - | Y | - | - | Y | - | - | - | - | |
| positive/MarketTest | - | Y | - | - | Y | - | - | - | - | |
| positive/NewsTest | - | Y | - | - | - | - | - | - | - | |
| positive/OpinionTest | - | Y | - | - | - | - | - | - | - | |
| positive/AdvisorsTest | - | Y | - | - | - | - | - | - | - | |
| positive/DiscoverElementsTest | - | Y | - | - | - | - | - | - | - | |
| negative/ErrorHandlingTest | - | - | Y | - | - | - | - | - | - | |
| negative/InputValidationTest | - | - | Y | Y | - | - | - | - | - | |
| performance/BenchmarksTest | - | - | - | - | - | - | - | - | - | Performance |
| performance/LoadTest | - | - | - | - | - | - | - | Y | - | |
| security/PenetrationTest | - | - | - | - | - | - | - | - | Y | |
| security/DataProtectionTest | - | - | - | - | - | - | - | - | Y | |

## Gaps (auto-generate or add manually)

- **API validation**: No dedicated API response validation tests. Add tests that call APIs (if exposed) and assert response schema and values.
- **Permission handling**: No permission grant/deny tests. Add tests for camera, storage, notifications permission flows.
- **Session expiry**: No session timeout / token expiry flows. Add test that waits for expiry and validates re-login.
- **Offline/online**: Only EdgeCasesAndSmokeTest touches session persist. Add network-off then action then network-on and validate behavior.
- **Boundary value**: InputValidationTest has some. Add min/max length, numeric bounds, empty submit.
- **Data validation**: Extend ProfileAndValidationTest and Trades/Market tests to assert UI value equals expected/API/DB where applicable.

## How to regenerate matrix

Run from repo root:

```bash
python scripts/coverage-audit.py
```

Output: `target/coverage-matrix.txt` and `target/coverage-gaps.txt`.

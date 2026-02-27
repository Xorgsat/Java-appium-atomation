# Requirement Traceability Matrix (Section 12)

**Format:** Feature → Requirement → Test Case → Coverage Type → Risk Level → Status

## Auth & Onboarding

| Feature | Requirement | Test Case | Coverage Type | Risk Level | Status |
|---------|-------------|-----------|---------------|------------|--------|
| Login | REQ-AUTH-001: User can enter phone and request OTP | E2E_036–E2E_045 (LoginTest) | E2E, UI | High | Covered |
| Login | REQ-AUTH-002: User can enter OTP and sign in | E2E_046–E2E_063 (LoginTest) | E2E, Data | High | Covered |
| Onboarding | REQ-ONB-001: First-time user sees language and intro | E2E_016–E2E_027 (OnboardingTest) | E2E, UI | Medium | Covered |
| Profile Setup | REQ-PROF-001: User can set name/email and complete profile | E2E_066–E2E_080 (ProfileTest), E2E_241, E2E_277 (ProfileAndValidationTest) | E2E, Data | High | Covered |

## Main Tabs & Navigation

| Feature | Requirement | Test Case | Coverage Type | Risk Level | Status |
|---------|-------------|-----------|---------------|------------|--------|
| Trades | REQ-TRADE-001: Trades tab shows recommendations and filters | TRADES_001–TRADES_081 (TradesTest), E2E_303–E2E_316 (TradesExtendedTest) | Positive, UI, Data | High | Covered |
| Market | REQ-MKT-001: Market tab shows trending/sectors/watchlist | MKT_010–MKT_083 (MarketTest) | Positive, UI | High | Covered |
| News | REQ-NEWS-001: News tab shows articles and filters | NEWS_001–NEWS_072 (NewsTest) | Positive, UI | Medium | Covered |
| Opinions | REQ-OPN-001: Opinions tab shows list and content | OPN_* (OpinionTest) | Positive, UI | Medium | Covered |
| Advisors | REQ-ADV-001: Advisors tab shows list and profiles | ADV_* (AdvisorsTest) | Positive, UI | Medium | Covered |

## Account & Settings

| Feature | Requirement | Test Case | Coverage Type | Risk Level | Status |
|---------|-------------|-----------|---------------|------------|--------|
| Account | REQ-ACC-001: User can view/edit account and logout | E2E_208–E2E_216 (AccountTest) | E2E, UI | High | Covered |
| Notifications | REQ-NOTIF-001: User can open notifications list | E2E_191–E2E_197, E2E_217–E2E_218 | E2E, UI | Low | Covered |
| Search | REQ-SRCH-001: User can search and see results | E2E_199–E2E_204, E2E_374, E2E_379 | E2E, UI | Medium | Covered |

## Stock Detail & Trading

| Feature | Requirement | Test Case | Coverage Type | Risk Level | Status |
|---------|-------------|-----------|---------------|------------|--------|
| Stock Detail | REQ-STK-001: User can open stock detail, buy/sell, back | E2E_219–E2E_263 (StockDetailAndSmokeTest) | E2E, Smoke, UI | High | Covered |
| Dashboard | REQ-DASH-001: Dashboard shows account and tabs | E2E_082–E2E_095 (DashboardTest) | E2E, UI | High | Covered |

## Negative & Resilience

| Feature | Requirement | Test Case | Coverage Type | Risk Level | Status |
|---------|-------------|-----------|---------------|------------|--------|
| Error handling | REQ-NEG-001: App handles invalid taps/scroll without crash | NERR_001–NERR_008 (ErrorHandlingTest) | Negative | Medium | Covered |
| Input validation | REQ-NEG-002: App handles special chars, SQL, long text | NINP_001–NINP_006 (InputValidationTest) | Negative, Boundary | Medium | Covered |
| Security | REQ-SEC-001: No XSS/SQLi/data exposure | SEC_001–SEC_008 (PenetrationTest), SECDATA_001–006 (DataProtectionTest) | Security | High | Covered |

## Test flow from video/images

- **Flow mapping:** `docs/TEST-FLOW-FROM-IMAGES.md` maps image frames in `ezgif-40d80cbde6b5ef22-jpg` (0–60s, 61–120s, …) to test cases and lists gaps.
- **Full flow (all JPGs):** `docs/TEST-FLOW-FULL-FROM-JPGS.md` lists every screen and interaction from the frames and the test-expansion checklist.
- **Added from flow:** TRADES_081–083, MKT_084–086, E2E_198–200, E2E_217–218, ADV_063–066, OPN_063; Actions.dismissEnableNotificationsIfPresent().

## Uncovered Requirements (gaps)

| Feature | Requirement | Suggested Test | Risk Level |
|---------|-------------|----------------|------------|
| API | REQ-API-001: UI data matches API response | Add API validation test (mock or real endpoint) | High |
| Permissions | REQ-PERM-001: App handles permission grant/deny | Add permission denial test | Medium |
| Session | REQ-SESS-001: Session expiry forces re-login | Add session timeout test | High |
| Offline | REQ-OFF-001: App behaves correctly when network drops | Add network-off/on test | Medium |
| Data persistence | REQ-DATA-001: Data persists after app restart | Extend EdgeCasesAndSmokeTest or add dedicated test | Medium |

## How to use

- **Covered**: Requirement is traced to at least one test.
- **Uncovered**: Add or auto-generate tests and update this table.
- Run `python scripts/coverage-audit.py` and review `target/coverage-gaps.txt` for test-type gaps.
- Run `python scripts/enterprise-coverage-report.py` for Feature/Element/Data/Negative % and Regression/FP scores.

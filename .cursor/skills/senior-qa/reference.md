# Senior QA — Reference

Detailed patterns and templates for test strategy, automation, and CI/CD. Use when implementing test suites, configs, or pipelines.

---

## 1. Test suite architecture

- **Unit tests:** Jest/Mocha/Vitest with coverage (e.g. `collectCoverageFrom`, `coverageThreshold` global 80%).
- **Integration tests:** Run in band; use test DB and services (e.g. Docker Compose for Postgres/Redis); migrations and seed before runs.
- **E2E tests:** Playwright (or Cypress); `baseURL`, trace/screenshot/video on failure; optional webServer to start app.
- **Order:** Unit → Integration → E2E → coverage report; fail fast on first failure if desired.

Coverage thresholds example:

```javascript
coverageThreshold: {
  global: {
    branches: 80,
    functions: 80,
    lines: 80,
    statements: 80
  }
}
```

---

## 2. Test patterns and utilities

- **Page Object Model (E2E):** Wrap selectors in objects with methods like `click()`, `fill()`, `getText()`, `isVisible()`, `waitFor()` to keep tests stable and readable.
- **Test data factory:** Schema-driven `build()` / `buildList()` with overrides; use for consistent, repeatable data.
- **Mock service factory:** `jest.fn()` per method; provide `reset()` and `restore()` for cleanup.
- **DB helpers:** `cleanTables()`, `seedTable()`, `getLastInserted()` for integration tests.
- **API helpers:** Axios client with `get/post/put/delete`, `withAuth(token)`, `clearAuth()`; `validateStatus: () => true` when you assert status in tests.

---

## 3. Config templates

**Playwright:** `testDir: './tests/e2e'`, `fullyParallel`, `retries` in CI, reporters (html, json, junit), `baseURL`, trace/screenshot/video, projects for chromium/firefox/webkit and optional mobile; `webServer` to start the app.

**Jest (unit/integration):** `testEnvironment: 'jsdom'` for front-end, `testMatch` for `*.test.*` / `*.spec.*`, `collectCoverageFrom` (exclude tests and stories), `coverageReporters`, `coverageThreshold`, `setupFilesAfterEnv`, `moduleNameMapping` for `@/` and CSS.

---

## 4. Performance testing

- **Metrics:** Response time (mean, p50/p90/p95/p99), throughput (req/s), error rate.
- **Load test:** Ramp-up users, run for duration, collect per-request timing and status; analyze and compare to thresholds (e.g. max response time, min throughput, max error rate).
- **Recommendations:** Flag high response time, low throughput, or high error rate with concrete suggestions (caching, scaling, error handling).

---

## 5. CI/CD (e.g. GitHub Actions)

- **Unit:** Install deps, run unit tests with coverage; upload coverage (e.g. Codecov); optional PR comment with coverage.
- **Integration:** Services (e.g. Postgres, Redis); migrate and seed; run integration tests with env vars.
- **E2E:** Install deps + Playwright browsers, build app, run E2E; upload playwright report artifact on failure.
- **Performance (optional):** On main branch, run performance suite and upload results.
- **Security (optional):** `npm audit`, CodeQL or similar.

---

## 6. Test organization and style

- **Describe/it structure:** Group by module and method; one behavior per `it`.
- **Arrange/Act/Assert:** Clear setup, single action, clear expectations.
- **Naming:** Describe expected behavior; avoid vague “works” or “test 1”.
- **Always include:** Test strategy, automation pipeline, quality gates, and a plan for test maintenance and refactoring.

Source: davila7/claude-code-templates (testing-suite, test-engineer agent). Adapted for Cursor skill reference.

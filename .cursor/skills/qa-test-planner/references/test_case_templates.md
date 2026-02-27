# Test Case Templates

Standard templates for creating consistent, comprehensive test cases.

---

## Standard Test Case Template

```markdown
## TC-[ID]: [Test Case Title]

**Priority:** P0 (Critical) | P1 (High) | P2 (Medium) | P3 (Low)
**Type:** Functional | UI | Integration | Regression | Performance | Security
**Status:** Not Run | Pass | Fail | Blocked | Skipped
**Estimated Time:** X minutes

### Objective
[Clear statement of what this test validates and why it matters]

### Preconditions
- [ ] [Setup requirement 1]
- [ ] [Setup requirement 2]
- [ ] [Test data/accounts needed]

### Test Steps
1. **[Action]** — **Expected:** [What should happen]
2. **[Action]** — **Expected:** [What should happen]

### Test Data
| Field | Value | Notes |
|-------|-------|-------|

### Post-conditions
- [System state after successful test]
- [Cleanup required]

### Related Test Cases
- TC-XXX: [Related scenario]
```

---

## Functional Test Case Template

**Type:** Functional. **Objective:** Verify [feature] behaves correctly when [scenario]. Include: Preconditions, Test Steps with Expected, Boundary Tests, Negative Tests (invalid input, unauthorized, missing fields).

---

## UI/Visual Test Case Template

**Type:** UI/Visual. **Figma Design:** [URL]. Include: Layout (width, height, padding, margin), Typography (font, size, weight, color), Colors (background, border, text), Interactive States (default, hover, active, focus, disabled). **Responsive:** Desktop, Tablet, Mobile breakpoints.

---

## Integration Test Case Template

**Type:** Integration. **Systems:** [List]. **API Endpoint:** [if applicable]. Include: Preconditions (both systems running), Test Steps (trigger in A, verify B receives, verify A handles response), Data Validation table, Error Scenarios (timeout, invalid response, auth failure).

---

## Regression Test Case Template

**Type:** Regression. **Original Feature:** [name]. Include: Context (recent changes), Critical Path Tests, Integration Points, Performance Baseline.

---

## Security Test Case Template

**Type:** Security. **OWASP Category:** [A01-A10]. Include: Attack vectors (SQLi, XSS, CSRF, auth bypass, escalation), Expected (blocked/sanitized, generic error, log entry), Compliance check.

---

## Performance Test Case Template

**Type:** Performance. Include: Metrics table (response time, throughput, error rate, CPU, memory), Load scenarios (normal, peak, stress), Results vs baseline.

---

## Quick Reference: Test Case Naming

| Type | Prefix | Example |
|------|--------|---------|
| Functional | TC-FUNC- | TC-FUNC-001 |
| UI/Visual | TC-UI- | TC-UI-045 |
| Integration | TC-INT- | TC-INT-012 |
| Regression | TC-REG- | TC-REG-089 |
| Security | TC-SEC- | TC-SEC-005 |
| Performance | TC-PERF- | TC-PERF-023 |
| Smoke | SMOKE- | SMOKE-001 |

## Priority Definitions

| Priority | Description | When to Run |
|----------|-------------|-------------|
| P0 | Critical path, blocks release | Every build |
| P1 | Major features, high impact | Daily/Weekly |
| P2 | Standard features | Weekly/Release |
| P3 | Minor features, low impact | Release only |

# Bug Report Templates

Standard templates for clear, reproducible, actionable bug documentation.

---

## Standard Bug Report Template

```markdown
# BUG-[ID]: [Clear, Specific Title]

**Severity:** Critical | High | Medium | Low
**Priority:** P0 | P1 | P2 | P3
**Type:** Functional | UI | Performance | Security | Data | Crash
**Status:** Open | In Progress | Fixed | Closed

## Environment
| Property | Value |
|----------|-------|
| OS | [Windows 11 / macOS 14] |
| Browser | [Chrome 120 / Firefox 121] |
| Device | [Desktop / iPhone 15] |
| Build/Version | [v2.5.0] |
| URL | [Exact page URL] |

## Description
[2-3 sentences: what the bug is and its impact]

## Steps to Reproduce
**Preconditions:** [Setup, test account]
**Steps:**
1. [Navigate to URL]
2. [Perform action]
3. [Enter data]
4. [Observe issue]
**Reproduction Rate:** [Always / Intermittent]

## Expected Behavior
[What SHOULD happen]

## Actual Behavior
[What ACTUALLY happens]

## Visual Evidence
- Screenshots: [attached]
- Console errors: [paste]
- Network errors: [paste]

## Impact Assessment
- **Users Affected:** [All / Subset / Role]
- **Frequency:** [Every time / Sometimes / Rarely]
- **Workaround:** [Describe or "None"]

## Additional Context
- Related: [Feature/ticket], [Test Case], [Figma if UI bug]
- Regression: [Yes/No], Last working: [version]
```

---

## Quick Bug Report (minor issues)

**BUG-[ID]: [Title]** — Severity, Environment. **Issue:** [One paragraph]. **Steps:** 1–3. **Expected / Actual.** **Screenshot:** [Attached]

---

## UI/Visual Bug Template

**Figma Design:** [URL]. **Expected (Figma)** vs **Actual (Implementation)** table (Background, Font Size, Weight, Padding, Border Radius). **Screenshots:** Figma, Implementation, Side-by-side. **Impact:** e.g. inconsistent branding.

---

## Performance Bug Template

**Metrics table:** Expected vs Actual vs Variance (Page load, API response, Memory, CPU). **Environment:** Data size, network, device. **Reproduction:** Steps. **Evidence:** Trace, waterfall, profile. **Baseline:** Previous version metrics.

---

## Security Bug Template

**CONFIDENTIAL.** **Type:** [XSS / SQL Injection / Auth Bypass]. **Risk Level.** **Description** (without exploit code). **Impact** (data exposure, privilege escalation, etc.). **Proof of Concept** (sanitized). **Recommended Fix.** **References:** CVE, OWASP.

---

## Crash/Error Bug Template

**Error Type, Message, Stack Trace.** **Reproduction** (frequency, steps). **Environment.** **Logs.** **Impact:** Data lost, session terminated, recovery possible.

---

## Severity Definitions

| Level | Criteria | Examples |
|-------|----------|----------|
| Critical | System down, data loss, security | Login broken, payment fails |
| High | Major feature broken, no workaround | Search not working |
| Medium | Feature partial, workaround exists | Filter missing option |
| Low | Cosmetic, rare edge case | Typo, minor alignment |

---

## Bug Title Best Practices

**Good:** "[Login] Password reset email not sent for valid email addresses"  
**Bad:** "Bug in login", "It doesn't work", "Please fix ASAP!!!"

---

## Bug Report Checklist

- [ ] Title specific and descriptive
- [ ] Steps reproducible by someone else
- [ ] Expected vs actual clearly stated
- [ ] Environment complete
- [ ] Screenshots/evidence attached
- [ ] Severity/priority assigned
- [ ] Checked for duplicates
- [ ] Related items linked

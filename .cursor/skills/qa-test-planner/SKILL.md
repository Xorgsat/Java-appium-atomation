---
name: qa-test-planner
description: Generate comprehensive test plans, manual test cases, regression test suites, and bug reports for QA engineers. Use when creating test plans, writing test cases, building regression suites, validating UI against Figma, or documenting bugs.
---

# QA Test Planner

A comprehensive skill for QA engineers to create test plans, generate manual test cases, build regression test suites, validate designs against Figma, and document bugs effectively.

**Activation:** Use when the user asks for test plans, test cases, regression suites, Figma validation, or bug reports (or invokes qa-test-planner by name).

---

## Quick Start

**Create a test plan:** "Create a test plan for the user authentication feature"

**Generate test cases:** "Generate manual test cases for the checkout flow"

**Build regression suite:** "Build a regression test suite for the payment module"

**Validate against Figma:** "Compare the login page against the Figma design at [URL]"

**Create bug report:** "Create a bug report for the form validation issue"

---

## Quick Reference

| Task | What You Get | Time |
|------|--------------|------|
| Test Plan | Strategy, scope, schedule, risks | 10-15 min |
| Test Cases | Step-by-step instructions, expected results | 5-10 min each |
| Regression Suite | Smoke tests, critical paths, execution order | 15-20 min |
| Figma Validation | Design-implementation comparison, discrepancy list | 10-15 min |
| Bug Report | Reproducible steps, environment, evidence | 5 min |

---

## How It Works

1. **ANALYZE** — Parse feature/requirement; identify test types; determine scope and priorities.
2. **GENERATE** — Create structured deliverables; apply templates and best practices; include edge cases.
3. **VALIDATE** — Check completeness; verify traceability; ensure actionable steps.

---

## Core Deliverables

### 1. Test Plans
- Test scope and objectives
- Testing approach and strategy
- Environment requirements
- Entry/exit criteria
- Risk assessment
- Timeline and milestones

### 2. Manual Test Cases
- Step-by-step instructions
- Expected vs actual results
- Preconditions and setup
- Test data requirements
- Priority and severity

### 3. Regression Suites
- Smoke tests (15-30 min)
- Full regression (2-4 hours)
- Targeted regression (30-60 min)
- Execution order and dependencies

### 4. Figma Validation
- Component-by-component comparison
- Spacing and typography checks
- Color and visual consistency
- Interactive state validation

### 5. Bug Reports
- Clear reproduction steps
- Environment details
- Evidence (screenshots, logs)
- Severity and priority

---

## Anti-Patterns

| Avoid | Why | Instead |
|-------|-----|---------|
| Vague test steps | Can't reproduce | Specific actions + expected results |
| Missing preconditions | Tests fail unexpectedly | Document all setup requirements |
| No test data | Tester blocked | Provide sample data or generation |
| Generic bug titles | Hard to track | Specific: "[Feature] issue when [action]" |
| Skip edge cases | Miss critical bugs | Include boundary values, nulls |

---

## Verification Checklist

**Test Plan:** Scope defined, entry/exit criteria, risks with mitigations, realistic timeline.

**Test Cases:** Each step has expected result, preconditions documented, test data available, priority assigned.

**Bug Reports:** Reproducible steps, environment documented, screenshots/evidence, severity/priority set.

---

## References

- [Test Case Templates](references/test_case_templates.md) - Standard formats for all test types
- [Bug Report Templates](references/bug_report_templates.md) - Documentation templates
- [Regression Testing Guide](references/regression_testing.md) - Suite building and execution
- [Figma Validation Guide](references/figma_validation.md) - Design-implementation validation

---

## Test Case Structure (summary)

Use: **TC-[ID]: Title**; Priority (P0–P3); Type (Functional, UI, Integration, Regression, Performance, Security); Objective; Preconditions; Test Steps with Expected per step; Test Data; Post-conditions; Notes.

**Test types:** Functional (business logic), UI/Visual (appearance, Figma), Integration (component interaction), Regression (existing behavior), Performance, Security.

---

## Test Plan Structure (summary)

Executive summary; Test scope (in/out); Test strategy and approach; Test environment; Entry criteria; Exit criteria; Risk assessment; Test deliverables.

---

## Bug Report Structure (summary)

**BUG-[ID]: Title**; Severity (Critical/High/Medium/Low); Priority (P0–P3); Environment (OS, browser, build, URL); Description; Steps to Reproduce; Expected vs Actual; Visual Evidence; Impact.

**Severity:** Critical = crash/data loss/security; High = major feature broken; Medium = workaround exists; Low = cosmetic/rare.

---

## Figma Validation

When Figma MCP is available: get design specs from Figma URL, compare implementation (dimensions, colors, typography, spacing, states), document discrepancies, create bug if mismatch. Validate: colors (hex), spacing (padding/margin), typography (font, size, weight), layout, states (hover, active, focus), responsive breakpoints.

---

## Regression Testing

**Suites:** Smoke (15–30 min, daily), Targeted (30–60 min, per change), Full (2–4 hours, weekly/release). **Order:** Smoke first → P0 → P1/P2. **Pass:** All P0 pass, 90%+ P1, no critical bugs. **Fail:** Any P0 fails, critical bug, security issue.

---

## Best Practices

**Test cases:** Be specific; one expected result per step; one scenario per case; include edge cases. **Bugs:** Clear steps; screenshots; environment; impact; link Figma for UI. **Regression:** Maintain suite; run consistently; automate repetitive tests.

---

For full templates, examples, and deep dives, use the reference files above.

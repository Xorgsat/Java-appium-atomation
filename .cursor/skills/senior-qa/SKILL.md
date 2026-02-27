---
name: senior-qa
description: Comprehensive QA and testing skill for quality assurance, test automation, and testing strategies for ReactJS, NextJS, and NodeJS applications. Use when designing test strategies, writing test cases, implementing test automation, performing manual testing, or analyzing test coverage.
---

# Senior QA

Guidance for test strategy, test automation, coverage analysis, E2E setup, and quality metrics (ReactJS, NextJS, NodeJS). Sourced from davila7/claude-code-templates testing-suite.

## When to use this skill

Use this skill when the user wants to:
- Design or refine a **test strategy** (pyramid, types, quality gates)
- **Write test cases** (unit, integration, E2E) or test plans
- **Implement or fix test automation** (Jest, Playwright, Cypress, etc.)
- Set up **E2E testing**, visual testing, or load testing
- **Analyze test coverage** and improve coverage thresholds
- Integrate tests with **CI/CD** and quality gates
- Apply **testing best practices** (Page Object Model, test data, mocks)

## Core testing framework

- **Test pyramid:** Unit (70%), Integration (20%), E2E (10%)
- **Types:** Functional, non-functional, regression, smoke, performance
- **Unit:** Jest, Mocha, Vitest, pytest, JUnit
- **E2E:** Playwright, Cypress, Selenium, Puppeteer
- **Quality gates:** Coverage thresholds (e.g. 80% lines/branches/functions/statements), performance benchmarks, security checks

## Deliverables to aim for

1. **Test strategy** — Approach, coverage goals, risk assessment
2. **Automation pipeline** — CI/CD with unit, integration, E2E, and optional performance/security jobs
3. **Performance testing** — Load/stress tests and benchmarks
4. **Quality metrics** — Coverage, reliability, performance tracking
5. **Maintainability** — Clear structure, Page Object Model, test data and mock helpers

## Reference

For detailed patterns, config templates (Jest, Playwright), test utilities (Page Object, test data factories, API helpers), performance testing snippets, and CI/CD workflow examples, see [reference.md](reference.md).

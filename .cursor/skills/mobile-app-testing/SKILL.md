---
name: mobile-app-testing
description: Comprehensive mobile app testing strategies for iOS and Android. Covers unit tests, UI tests, integration tests, performance testing, and automation with Detox, Appium, XCTest, and Espresso. Use when designing mobile test strategies, writing or reviewing mobile test code, automating UI flows, or discussing regression or performance testing for mobile apps.
---

# Mobile App Testing

Guidance for testing mobile applications: unit, UI, integration, and performance across React Native, iOS (XCTest), and Android (Espresso). For **Appium-based E2E** (e.g. Flutter/Android) in this project, use the **appium** skill.

## When to Use

- Designing or reviewing mobile test strategy and coverage
- Writing or debugging unit, UI, or integration tests for mobile
- Automating UI testing (Detox, XCTest, Espresso)
- Performance testing and regression testing before releases

## 1. React Native: Jest & Detox

**Unit (Jest):** Test utilities and components with `@testing-library/react-native`; mock APIs and keep tests isolated.

**E2E (Detox):** Use `device.launchApp()` / `device.reloadReactNative()`, `waitFor(element(by.id(...))).toBeVisible()`, `typeText`, `multiTap`. Prefer `by.id` for stability; add timeouts for async UI.

## 2. iOS: XCTest

**Unit:** Use mocks for `NetworkService` (or similar); test view models with `XCTAssertEqual`, `XCTAssertNil`; use `setUp`/async where needed.

**UI:** `XCUIApplication().launch()`; locate via `textFields`, `secureTextFields`, `buttons`, `staticTexts`; `tap()`, `typeText()`; assert with `waitForExistence(timeout:)`.

## 3. Android: Espresso

**Unit:** JUnit4 + Kotlin; mock API with `mock()` and `when().thenReturn()`; test ViewModels with `runTest` and state assertions.

**UI:** `ActivityScenarioRule`; `onView(withId(...)).perform(typeText(), click())`; `onView(withText(...)).check(matches(isDisplayed()))`.

## 4. Performance

- Use `measure { }` (XCTest) or equivalent to guard list rendering and critical paths.
- Measure network and UI on target devices; avoid flaky timings in CI.

## Best Practices

**Do:** Test business logic first; use DI and mocks for APIs; cover success and failure paths; automate critical UI flows; run on real devices; keep tests independent and meaningfully named.

**Avoid:** Hardcoded data; testing implementation details; flaky or interdependent tests; skipping accessibility; deploying without test coverage.

## Reference

Content adapted from [useful-ai-prompts](https://github.com/aj-geddes/useful-ai-prompts) (mobile-app-testing skill). For Appium setup, locators, and capabilities in this repo, use the **appium** skill.

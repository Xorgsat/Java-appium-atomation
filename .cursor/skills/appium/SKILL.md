---
name: appium
description: Provides comprehensive guidance for Appium mobile testing including mobile app automation, element location, gestures, and cross-platform testing. Use when the user asks about Appium, needs to test mobile applications, automate mobile apps, or write Appium test scripts.
---

# Appium

Guidance for Appium-based mobile app automation: Android, iOS, and cross-platform testing.

## When to use this skill

Use this skill when the user wants to:
- Set up or configure Appium for Android or iOS
- Write or debug Appium test scripts (WebDriver protocol, locators, capabilities)
- Automate mobile app flows (taps, gestures, inputs)
- Find elements (IDs, XPath, accessibility, UIAutomator2/XCUITest)
- Run tests on emulators, simulators, or real devices
- Integrate Appium with test frameworks (JUnit, TestNG, pytest, etc.)

## Official resources

- **Docs:** https://appium.io/docs/
- **API:** https://appium.io/docs/en/latest/reference/commands/
- **Capabilities:** https://appium.io/docs/en/latest/guides/caps/
- **Drivers:** Appium UIAutomator2 (Android), XCUITest (iOS), Espresso, etc.

## Core concepts

- **Session:** Start with desired capabilities (platformName, deviceName, app, etc.); session maps to WebDriver protocol.
- **Locators:** Prefer `id`, `accessibility id`, or driver-specific strategies; use XPath only when needed.
- **Drivers:** Android typically uses `UiAutomator2`; iOS uses `XCUITest`. Set via `automationName` capability.

## Best practices

- Use **accessibility ids** or **resource ids** when available for stable locators.
- Avoid **absolute XPath**; prefer relative paths or other strategies.
- Set **explicit waits** for elements; avoid fixed `sleep()` where possible.
- Keep **capabilities** in a config file or env; document device/OS versions.
- For **flakiness:** retry key actions, ensure app state (e.g. clean install or reset), and sync with app readiness (e.g. wait for activity or element).

## Keywords

Appium, mobile testing, Android automation, iOS automation, UiAutomator2, XCUITest, WebDriver, capabilities, locators, gestures, emulator, simulator, real device.

## Reference

For setup, driver options, and advanced flows, see [reference.md](reference.md).

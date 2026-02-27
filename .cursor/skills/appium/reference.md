# Appium reference

## Quick setup (Java/TestNG or similar)

1. Add Appium client dependency (e.g. `io.appium:java-client`).
2. Install Appium 2.x: `npm install -g appium`.
3. Install driver: `appium driver install uiautomator2` (Android) or `appium driver install xcuitest` (iOS).
4. Set capabilities (platformName, app or appPackage/appActivity, deviceName/udid, automationName).
5. Create session and use WebDriver API (findElement, click, sendKeys, etc.).

## Capabilities (common)

| Capability | Android | iOS | Notes |
|------------|---------|-----|--------|
| platformName | Android | iOS | Required |
| automationName | UiAutomator2 | XCUITest | Driver |
| app | path or URL | path or URL | App to install/launch |
| appPackage / appActivity | ✓ | - | Android app component |
| bundleId | - | ✓ | iOS app bundle |
| deviceName / udid | Optional | Optional | Target device |
| noReset / fullReset | ✓ | ✓ | Session/app state |

## Locator strategies

- **id:** Android resource-id; iOS name/accessibility id.
- **accessibility id:** Cross-platform when set in app.
- **xpath:** Use sparingly; prefer id or accessibility id.
- **className:** UI element type (e.g. android.widget.Button).
- **UiAutomator (Android):** `new UiSelector()` expressions via driver.
- **predicate / class chain (iOS):** XCUITest predicates.

## Source

Skill structure and description from [teachingai/full-stack-skills](https://github.com/teachingai/full-stack-skills) (full-stack-skills). Content expanded for Cursor use. Appium docs: https://appium.io/docs/.

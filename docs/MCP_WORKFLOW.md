# Appium MCP Workflow

Use the **appium-mcp** server for mobile automation: create session, find elements, click, set value, screenshot, page source. Reuse the same selectors as your Java Page Objects.

---

## 1. Session

- **create_session**: `platform`: `android`, `remoteServerUrl`: `http://127.0.0.1:4723`, `capabilities`: `appium:app`, `appium:deviceName`, `appium:automationName`, `appium:autoGrantPermissions`.
- Assume emulator and Appium server are already running.

---

## 2. Per-step pattern

1. **find_element** with `strategy` and `selector` (see table below).
2. If the tool returns **"Element id undefined"**, use the **selector string** (e.g. `"English"`, `"Get OTP"`) as `elementUUID` for **appium_click** or **appium_set_value**.
3. If it returns a **UUID**, use that UUID for the next **appium_click** / **appium_set_value**.
4. **After every navigation** (tap that changes screen): wait 1–2s, then **find_element** again for the next action; do **not** reuse old UUIDs across screens.

---

## 3. Selectors (match Page Objects)

| Screen / Element | Strategy | Selector (for MCP) |
|------------------|----------|---------------------|
| **Onboarding** | | |
| English | accessibility id | `English` |
| Get Started | accessibility id | `Get Started →` |
| Proceed | accessibility id | `Proceed →` |
| **Login** | | |
| Phone field | id | `login_input_phone` |
| Phone field (xpath) | xpath | `//android.widget.EditText[@resource-id="login_input_phone"]` or `//android.widget.EditText[1]` |
| Get OTP | accessibility id | `Get OTP` |
| **OTP** | | |
| OTP input | xpath | `//android.widget.EditText` |
| Submit | accessibility id | `Submit` |
| **Dashboard** | | |
| Trades tab | accessibility id | `Trades` or `Trades\nTab 1 of 5` |
| Trending | accessibility id | `Trending` |
| News | accessibility id | `News` |
| Opinions | accessibility id | `Opinions` |
| Advisors | accessibility id | `Advisors` |

---

## 4. Failure debugging

When a step fails:

1. **appium_screenshot** (optionally `maxWidth`: 800).
2. **appium_get_page_source** — inspect hierarchy and content-desc/resource-id.
3. Adjust selector or add explicit wait (re-find after transition), then retry.

---

## 5. Reusable flows (for full coverage)

- **Onboarding**: find `English` → click → find `Get Started →` → click → find `Proceed →` → click.
- **Login**: find phone (id `login_input_phone` or xpath `//android.widget.EditText[1]`) → set_value(phone) → find `Get OTP` → click → wait for OTP screen → find `//android.widget.EditText` → set_value(otp) → find `Submit` → click.
- **Dashboard**: for each of Trades, Trending, News, Opinions, Advisors: find by accessibility id → click → get_page_source or screenshot to verify.

Use **TestData.PHONE** and **TestData.OTP** (or env TEST_PHONE / TEST_OTP) for login when running via MCP with the same credentials as Java tests.

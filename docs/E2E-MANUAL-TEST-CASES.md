# Finosauras (Saras) — Manual E2E Test Cases

**App name:** Finosauras / Saras (stock trading and recommendations)  
**Platform:** Android phone or tablet  
**Type:** Manual end-to-end testing  
**Total test cases:** 584 (19 duplicate-by-content cases removed; all in this file with step-by-step instructions and desired result; includes mobile-specific, general mobile, final regression, and watchlist/bookmark cases)  
**Last updated:** 2026-02-16

---

## How to use this document

This document is for **manual testers**. You do not need any technical or coding knowledge. Each test case tells you exactly what to do and what you should see.

### What each test case contains

| Part | What it means |
|------|----------------|
| **Test ID** | Unique number (e.g. E2E-001). Use this when reporting results. |
| **Title** | Short name of what you are testing. |
| **What you need** | Device, app, network, or account needed before you start. |
| **Before you start** | Things that must already be true (e.g. “You are on the login screen”). |
| **Steps** | Do these in order, one by one. |
| **Desired result** | What you should see or what should happen if the app is working correctly. |
| **Priority** | P1 = Must pass before release. P2 = Important. P3 = Nice to have. |

### How to perform a test

1. Read **What you need** and **Before you start**. If something is missing, get it ready first.
2. Follow the **Steps** in order. Do not skip a step.
3. After the last step, check whether what you see matches the **Desired result**.
4. If it matches → **Pass**. If it does not → **Fail**. Note the Test ID and what you saw instead.

### Words we use

- **Tap** = Touch the screen once with your finger (like clicking).
- **Scroll** = Swipe up or down to move the list or page.
- **Back button** = The back arrow on the phone (or inside the app at the top).
- **Dashboard** = The main screen after login, with five tabs at the bottom: **HOME**, **TRENDING**, **NEWS**, **OPINIONS**, **ADVISORS** (see App elements reference below).
- **OTP** = One-time password sent to your phone by SMS for login.
- **Tab** = One of the five sections at the bottom: HOME (trades/recommendations), TRENDING (market), NEWS, OPINIONS, ADVISORS.
- **Launch the app** = Open the app by tapping its icon on the home screen or app list.
- **Close the app** = Swipe it away from recent apps or press Home and then force close from Settings if needed.

### Test order

Tests are in **user journey order**: first opening the app, then choosing language, then login, then profile, then using each part of the app, then account and logout. You can run them in this order for a full flow, or run only the section you need. **Mobile-specific test cases (E2E-521 to E2E-560)** are placed at the top of this document so you can run them first or anytime.

### Test case coverage (all major areas)

This document covers the main categories recommended for mobile app testing:

- **Installation & launch** — Install, uninstall, open, cold/warm start, version, icon
- **Onboarding & login** — Language, welcome, phone, OTP, validation, paste, errors
- **Profile & account** — Name, email, DOB, photo, logout, edit profile
- **Functional flows** — All tabs (HOME/Trades, TRENDING/Market, News, Opinions, Advisors), sub-tabs (Trades recommendations, Trade Alerts), filters, search, notifications, account
- **App-specific (Finosauras)** — Drawer (Profile, Notification Settings, Alert settings, Check Advisor Credibility, How To Use, Assumption, Disclaimer, Privacy, Terms, FAQS, Support, Logout, Invite Your Trade Buddy, Version), Account screen, Search/News search/Search stock, Notifications, Place order, WebView, PDF view, Stock details, Advisors details, Sector sentiment details (see App elements reference below)
- **Navigation & UI** — Back button, tabs, scroll, empty states, loading states, error messages
- **Mobile-specific (at top)** — Incoming call/SMS/alarm, notification tap, pull-to-refresh, gesture Back, split screen, lock/unlock, font size, dark mode, battery saver, screen sizes, notch, share, copy, double-tap, home/recent gestures, force stop, clear data, rotation
- **Network** — Slow network, Wi‑Fi/mobile switch, offline, timeout, retry
- **Localization** — Date/time/currency format, long text, RTL (if supported)
- **Upgrade & storage** — Upgrade, reinstall, low storage, clear cache
- **Security** — Session timeout, logout, recents preview, no sensitive data in errors, sandbox
- **Accessibility** — TalkBack, touch targets, color contrast
- **Usability** — Loading indicators, empty states, clear errors, consistent Back
- **Deep links** — Valid and invalid app links
- **Compatibility** — Min/latest Android, different OEMs
- **Edge input** — Emoji, long search, special characters
- **Media** — Images load, broken image handling
- **Performance** — Cold start, ANR, memory use
- **Interruption handling** — Calls, SMS, alarms, notifications (in mobile section)

Optional areas you can add if your app supports them: biometric login, social login, in-app payment flows. Use the same step-by-step format for any new cases.

### App elements reference (from flutter_v3_ui)

Use this to map test cases to the actual app. The app (Finosauras/Saras) is built with Flutter; the following screens and elements are present in the codebase.

**Bottom navigation (5 tabs):** HOME | TRENDING | NEWS | OPINIONS | ADVISORS  
- **HOME** — Trade screen: sub-tabs "Trades (Recommendations)" and "Trade Alerts" (bookmarked), filters, search.  
- **TRENDING** — Market screen (trending stocks, sectors, watchlist, etc.).  
- **NEWS** — News screen.  
- **OPINIONS** — Opinion screen: sub-tabs (e.g. Opinion Alerts, Social Opinions).  
- **ADVISORS** — Advisors list and advisor details.

**App bar (top):**  
- **Leading (left)** — Menu/logo tap: when logged in opens **Account** screen; when guest shows login prompt.  
- **Title** — Search field (tap opens **Search** screen).  
- **Actions (right)** — Notifications icon (opens **Notifications** screen; guest gets login prompt).

**Drawer** — Opened by swiping from the left edge of the screen (when logged in). Contains:  
- Drawer header: profile image, name, mobile; edit profile (camera icon).  
- **Profile** — Profile screen (profile details, Chat tab, Demat if present).  
- **Notification Settings** — Alert settings screen.  
- **Check Advisor Credibility** — Opens external URL.  
- **How To Use Finosauras** — Opens external URL.  
- **Assumption** — Opens Assumption dialog.  
- **Disclaimer** — Opens Disclaimer dialog.  
- **Privacy Policy** — Opens privacy policy URL.  
- **Terms of Service** — Opens terms URL.  
- **FAQS** — Opens FAQ dialog.  
- **Support** — Support screen.  
- **Logout** — Logs out and clears session.  
- **Invite Your Trade Buddy** — Share app link.  
- **Version** — App version at bottom of drawer.

**Other screens/routes:**  
- Splash, Onboarding, Features onboarding, Login, OTP verification, Profile setup, Account created.  
- Search, News search, Search stock.  
- Notifications, Alert settings, Custom alert.  
- Profile, Edit profile, Account.  
- Support, WebView, PDF view.  
- Place order, Ask AI chat (if present).  
- Market live trade (stock/ticker), Trade live trades, Advisors details, Sector sentiment details.  
- Stock details, Stock recommendations, Live close trade.  
- Deep link redirect.

**Guest behaviour:**  
- HOME and first tab are allowed for guests; tapping TRENDING, NEWS, OPINIONS, or ADVISORS when not logged in can show a login prompt (e.g. "Login for free to see 1000+ trade ideas & latest stock news").  
- Search or Notifications as guest may also prompt login.

When running test cases, use the labels you see in the app (e.g. HOME, TRENDING, "Trades (Recommendations)", "Trade Alerts"); if your build uses different labels (e.g. "Trades" instead of "HOME"), treat them as the same for the purpose of these tests.

---

## Mobile-specific test cases (E2E-521 to E2E-560) — placed at top for easy access

Run these anytime: before the main journey, after login, or in a dedicated mobile pass. They cover interruptions, gestures, system settings, and device behaviour.

---

E2E-521 — Incoming call while using the app
- What you need: App open, another phone or way to call your test phone
- Before you start: You are on the dashboard or a detail screen
- Steps:
  1. Use the app (e.g. view Trades or open a trade detail).
  2. Have someone call your phone (or use a second phone to call).
  3. Answer the call. Talk for a few seconds, then end the call.
  4. Return to the app (tap the app icon or switch from recent apps).
  5. Look at the screen.
- Desired result: The app is still open. You see the same or previous screen. You can tap and scroll. The app did not close or show a blank screen. Data is still there.
- Priority: P1

---

E2E-522 — Incoming SMS while using the app
- What you need: App open, way to send an SMS to your test phone
- Before you start: You are on the dashboard or any screen
- Steps:
  1. Use the app (e.g. scroll the Trades list).
  2. Receive an SMS on the same phone (from another phone or service).
  3. Dismiss the SMS notification or open and close the SMS app.
  4. Return to the app.
  5. Look at the screen.
- Desired result: The app is still visible and usable. You can continue where you were. The app did not close or crash.
- Priority: P2

---

E2E-523 — Alarm or timer goes off while in the app
- What you need: App open, an alarm or timer set to go off in a few seconds
- Before you start: You are inside the app (e.g. reading a news article)
- Steps:
  1. Stay in the app.
  2. When the alarm or timer rings, dismiss it (snooze or stop).
  3. Return to the app.
  4. Look at the screen.
- Desired result: The app is still open. You can continue using it. The app did not close or show an error.
- Priority: P2

---

E2E-524 — Notification banner appears while in the app
- What you need: App open, way to trigger a notification (e.g. from another app or a test notification)
- Before you start: You are on the dashboard or a list screen
- Steps:
  1. Use the app (e.g. on Trades tab).
  2. Trigger a notification (e.g. set a reminder, or receive a message from another app).
  3. Let the notification banner appear at the top. Do not tap it.
  4. Wait for the banner to disappear or pull the shade down and dismiss it.
  5. Look at the app screen.
- Desired result: The app is still visible. After the notification is gone, you can use the app normally. The app did not close.
- Priority: P2

---

E2E-525 — Tapping a notification from the notification shade opens the right screen
- What you need: App installed, at least one notification from the app (e.g. trade alert or news)
- Before you start: App is open in the background or closed
- Steps:
  1. Pull down the notification shade.
  2. Find a notification from Finosauras / Saras.
  3. Tap that notification.
  4. Look at the screen that opens.
- Desired result: The app opens and shows the screen related to that notification (e.g. a trade, news, or notifications list). You are not on a random or blank screen.
- Priority: P1

---

E2E-526 — Pull-to-refresh on Trades list (if the app supports it)
- What you need: App open
- Before you start: You are on the Trades tab with the list visible
- Steps:
  1. Put your finger at the top of the list and pull down (swipe down).
  2. Hold briefly, then release.
  3. Look at the screen.
- Desired result: Either the list refreshes (e.g. loading indicator, then updated list) or nothing happens. The app does not crash. If the app does not support pull-to-refresh, the list may just scroll; that is acceptable.
- Priority: P2

---

E2E-527 — Pull-to-refresh on Market tab (if supported)
- What you need: App open
- Before you start: You are on the Market / Trending tab
- Steps:
  1. Pull down from the top of the content.
  2. Release.
  3. Look at the screen.
- Desired result: Content refreshes or no change. The app does not crash.
- Priority: P2

---

E2E-528 — Pull-to-refresh on News list (if supported)
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Pull down from the top of the news list.
  2. Release.
  3. Look at the screen.
- Desired result: News list refreshes or no change. The app does not crash.
- Priority: P2

---

E2E-529 — Gesture Back (swipe from edge) works like Back button
- What you need: App open on a phone that uses gesture navigation (swipe from edge to go back)
- Before you start: You are on a detail screen (e.g. trade detail or news article)
- Steps:
  1. Swipe from the left or right edge of the screen toward the center (gesture Back).
  2. Look at the screen.
- Desired result: You go back to the previous screen (e.g. list). The app does not close. Behaviour is the same as tapping the Back button.
- Priority: P1

---

E2E-530 — App in split screen (multi-window)
- What you need: App installed, phone that supports split screen (e.g. recent apps → tap app icon → Split screen)
- Before you start: You are on the dashboard
- Steps:
  1. Open the app. Go to the Trades tab.
  2. Open recent apps. Choose "Split screen" (or long-press the app and select Split screen). Put another app in the other half.
  3. Tap the Finosauras app half. Use it (scroll, tap a tab).
  4. Tap the other half, then tap the app again.
  5. Look at the app.
- Desired result: The app stays in the half screen. You can scroll and tap. Content is visible (may be smaller). The app does not crash. When you switch back to the app, it is still usable.
- Priority: P2

---

E2E-531 — Phone locked while app is open, then unlock
- What you need: App open, phone with lock screen (PIN, pattern, or fingerprint)
- Before you start: You are on the dashboard or a detail screen
- Steps:
  1. Press the power button to lock the phone (or wait for screen timeout).
  2. Unlock the phone (enter PIN, pattern, or use fingerprint).
  3. Look at the screen.
- Desired result: The app is still on screen. You see the same screen as before lock. You can use the app. You are still logged in. The app did not close or show a blank screen.
- Priority: P1

---

E2E-532 — Screen timeout while reading an article
- What you need: App open, phone set to short screen timeout (e.g. 30 seconds)
- Before you start: You have opened a news article or opinion and are reading it
- Steps:
  1. Stay on the article. Do not touch the screen.
  2. Wait for the screen to turn off (timeout).
  3. Turn the screen on and unlock if needed.
  4. Look at the screen.
- Desired result: The app is still showing the article. You can scroll and read. The app did not close or go back to the list on its own.
- Priority: P2

---

E2E-533 — System font size set to Large: text is readable
- What you need: App installed
- Before you start: In phone Settings → Display (or Accessibility) → Font size is set to Large or Largest
- Steps:
  1. Open the app. Complete login if needed.
  2. Go to the dashboard, then Trades, then open a trade detail.
  3. Read the labels and text on each screen.
- Desired result: Text is readable. Nothing important is cut off or overlapping. Buttons and labels are still tappable. The app does not crash.
- Priority: P2

---

E2E-534 — System font size set to Small: layout not broken
- What you need: App installed
- Before you start: Font size is set to Small in system settings
- Steps:
  1. Open the app. Go to dashboard and one tab.
  2. Look at the layout (tabs, buttons, lists).
- Desired result: Layout looks correct. Text may be smaller but readable. No overlapping or missing elements. The app does not crash.
- Priority: P3

---

E2E-535 — Dark mode or Dark theme (if the app supports it)
- What you need: App installed
- Before you start: In system settings, Dark mode (or Dark theme) is turned on
- Steps:
  1. Open the app.
  2. Go through login if needed, then dashboard and one or two tabs.
  3. Look at the screens.
- Desired result: If the app supports dark mode, the screen uses dark background and light text and is readable. If the app does not support it, the app may stay in light mode; that is acceptable. The app does not crash.
- Priority: P2

---

E2E-536 — Battery saver on: app still usable
- What you need: App installed
- Before you start: Turn on Battery saver (or Low power mode) in system settings
- Steps:
  1. Open the app. Log in if needed.
  2. Open the dashboard, tap two tabs, open a trade or news item.
  3. Go back and tap Search. Type something.
  4. Look at the screen.
- Desired result: The app works. Screens load. You can tap and scroll. The app may be a bit slower; that is acceptable. The app does not close or show a persistent error.
- Priority: P2

---

E2E-537 — Small screen phone: all content reachable
- What you need: A phone with a small screen (e.g. under 5.5 inch) or display size set to Small in settings
- Before you start: App is installed
- Steps:
  1. Open the app. Go to dashboard.
  2. On each tab (Trades, Market, News, Opinions, Advisors), scroll to the bottom.
  3. Open a detail screen (trade, news, advisor). Scroll to the bottom.
  4. Check that you can see and tap the main buttons (e.g. Back, tabs).
- Desired result: All main content and buttons are reachable by scrolling. Nothing important is permanently hidden. The bottom bar with tabs is visible or reachable. The app does not crash.
- Priority: P1

---

E2E-538 — Large screen or tablet: layout uses space well
- What you need: A tablet or phone with a large screen (or display size set to Large)
- Before you start: App is installed
- Steps:
  1. Open the app. Go to dashboard and two tabs.
  2. Look at how the content is laid out (lists, cards, spacing).
- Desired result: The layout looks acceptable. Content is not too stretched or too small. You can read and tap. The app does not crash. If the app is not optimized for tablet, it may look like a big phone; that is acceptable.
- Priority: P2

---

E2E-539 — Notch or punch-hole: content not hidden
- What you need: App installed, phone with a notch or camera punch-hole on the screen
- Before you start: You are on the dashboard or any full-screen view
- Steps:
  1. Open the app. Go to dashboard.
  2. Look at the top of the screen (where the notch or punch-hole is).
  3. Check that the app name, search icon, and notifications icon are visible and not hidden behind the cutout.
- Desired result: Important content (title, icons, tabs) is not hidden by the notch or punch-hole. You can tap the icons. The app may add padding or move content; that is acceptable.
- Priority: P2

---

E2E-540 — Share from app opens system share sheet
- What you need: App open
- Before you start: You are on a trade detail screen that has a Share button
- Steps:
  1. Open a trade detail.
  2. Tap the Share button (or Share icon).
  3. Look at the screen.
- Desired result: The phone's share menu (share sheet) opens. You can choose an app (e.g. WhatsApp, Gmail) or see "Copy" or similar. The app does not close. Cancelling the share returns you to the trade detail.
- Priority: P2

---

E2E-541 — Copy text from trade detail (if the app allows)
- What you need: App open
- Before you start: You are on a trade detail screen with visible text (e.g. stock name, price)
- Steps:
  1. Long-press on a piece of text (e.g. stock name or price).
  2. See if a "Copy" or selection option appears. If it does, tap Copy.
  3. Open Notes or Messages and long-press in the text area. Tap Paste.
- Desired result: Either the app lets you select and copy text and the pasted text is correct, or the app does not allow selection; both are acceptable. The app does not crash when you long-press.
- Priority: P3

---

E2E-542 — Double-tap on a button does not trigger twice
- What you need: App open
- Before you start: You are on a screen with a single-action button (e.g. Get OTP, Submit, Proceed)
- Steps:
  1. Double-tap the button quickly (two taps in a row).
  2. Look at the screen.
- Desired result: The action happens once (e.g. one OTP request, one screen change). You do not see duplicate requests or two screens. The app does not crash.
- Priority: P2

---

E2E-543 — Rapid tap on tab: only one switch
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap the News tab several times quickly (e.g. 5 times).
  2. Look at the screen.
- Desired result: You end up on the News tab. The app does not flicker between tabs or close. Only one tab change happens.
- Priority: P2

---

E2E-544 — Home gesture (swipe up) sends app to background
- What you need: App open on a phone with gesture navigation (swipe up for Home)
- Before you start: You are on the dashboard or any screen
- Steps:
  1. Swipe up from the bottom of the screen (Home gesture).
  2. You should see the home screen.
  3. Open the app again from the icon or recent apps.
  4. Look at the screen.
- Desired result: The app goes to the background when you swipe up. When you open it again, the app is on the same screen. You are still logged in. The app did not close.
- Priority: P1

---

E2E-545 — Recent-apps gesture: app appears in recents
- What you need: App open
- Before you start: You are on the dashboard or a detail screen
- Steps:
  1. Swipe up and hold (or tap the Recent button) to open recent apps.
  2. Look at the list of apps.
- Desired result: Finosauras / Saras appears in the list with a preview of the screen you were on. Tapping it brings you back to the app. The app did not close.
- Priority: P2

---

E2E-546 — Multiple app notifications: tapping the second one opens correct content
- What you need: At least two different notifications from the app (e.g. two trade alerts or one trade and one news)
- Before you start: App is in background or closed
- Steps:
  1. Pull down the notification shade.
  2. Tap the second notification (not the first).
  3. Look at the screen that opens.
- Desired result: The app opens and shows the content for the notification you tapped (e.g. the second trade or the news item). You do not see the first notification's content.
- Priority: P2

---

E2E-547 — App icon badge shows count (if the app uses it)
- What you need: App installed, unread notifications in the app if the app supports badges
- Before you start: You have some unread notifications
- Steps:
  1. Go to the home screen.
  2. Look at the app icon.
- Desired result: If the app shows a badge (number or dot) on the icon for unread count, you see it. If the app does not use badges, the icon looks normal; both are acceptable.
- Priority: P3

---

E2E-548 — Force stop then open: app opens from start
- What you need: App installed
- Before you start: App is not running (or run it, then force stop from Settings → Apps → Saras → Force stop)
- Steps:
  1. Open the app (tap the icon).
  2. Wait for the first screen to load.
  3. Look at the screen.
- Desired result: The app opens. You see the login screen or dashboard (if session was stored). The app does not crash. If you had force stopped, the app may show login again; that is acceptable.
- Priority: P2

---

E2E-549 — Clear app data: onboarding or login shown again
- What you need: App installed and used before (logged in)
- Before you start: In Settings → Apps → Saras → Storage, tap "Clear data" (or "Clear storage")
- Steps:
  1. Clear the app data. Confirm.
  2. Open the app.
  3. Look at the first screen.
- Desired result: The app shows onboarding (language screen) or login. You do not see the dashboard or your previous session. The app does not crash. This confirms that clearing data resets the app as expected.
- Priority: P2

---

E2E-550 — Low battery warning: app still works
- What you need: App open, phone battery low enough that a low-battery warning appears (or simulate by enabling Battery saver)
- Before you start: You are using the app
- Steps:
  1. Use the app (open a tab, open a detail, go back).
  2. If a low-battery or Battery saver message appears, dismiss it or note it.
  3. Continue using the app for a short while.
- Desired result: The app continues to work. You can tap and scroll. The app may run a bit slower. The app does not close or show a fatal error.
- Priority: P2

---

E2E-551 — System time or date changed: app still works
- What you need: App installed
- Before you start: You can change the device date/time (Settings → Date & time; use only for testing, then restore)
- Steps:
  1. Open the app. Use it briefly (dashboard, one tab).
  2. Go to Settings and change the date (e.g. one day forward) or time zone. Save.
  3. Return to the app. Tap a tab, open a detail, go back.
  4. Restore the correct date/time when done.
- Desired result: The app still opens and works. Content may load with the new date. The app does not crash or show a persistent error. When you restore the correct date, the app still works.
- Priority: P3

---

E2E-552 — Do Not Disturb on: app notifications respect it (if applicable)
- What you need: App installed, Do Not Disturb (DND) or Focus mode enabled in system settings
- Before you start: DND is on; the app may send notifications
- Steps:
  1. Enable Do Not Disturb (or Focus mode).
  2. Trigger something in the app that could send a notification (e.g. set an alert if the app supports it), or wait for a scheduled notification.
  3. Check the notification shade.
- Desired result: Either notifications are suppressed while DND is on, or they appear according to system rules (e.g. "Only alarms"). The app does not crash. When you turn DND off, normal notifications work again.
- Priority: P3

---

E2E-553 — Long-press on list item (if context menu exists)
- What you need: App open
- Before you start: You are on the Trades tab with at least one trade card
- Steps:
  1. Long-press on one trade card (press and hold for about 2 seconds).
  2. Look at the screen.
- Desired result: Either a context menu or options appear (e.g. Share, Delete), or nothing happens. The app does not crash. If a menu appears, you can dismiss it (tap outside or Back) and the list is unchanged.
- Priority: P3

---

E2E-554 — Swipe down to close keyboard on login
- What you need: App open
- Before you start: You are on the login screen and the keyboard is open (phone number or OTP field focused)
- Steps:
  1. Tap the phone number box so the keyboard opens.
  2. Swipe down from above the keyboard (or tap the down-arrow on the keyboard if present).
  3. Look at the screen.
- Desired result: The keyboard closes. The login form is still visible. You can tap the field again to type. The app does not close.
- Priority: P2

---

E2E-555 — Rotation on Notifications screen
- What you need: App open, rotation not locked
- Before you start: You are on the Notifications screen
- Steps:
  1. Hold the phone in portrait. Note the list.
  2. Rotate to landscape. Wait 2 seconds.
  3. Rotate back to portrait.
- Desired result: The screen rotates. The notifications list is still visible and scrollable. When you rotate back, the screen looks correct. The app does not close.
- Priority: P2

---

E2E-556 — Rotation on Search screen
- What you need: App open, rotation not locked
- Before you start: You are on the Search screen (search box visible)
- Steps:
  1. Rotate the phone to landscape.
  2. Type a character in the search box. See if the keyboard and results are visible.
  3. Rotate back to portrait.
- Desired result: The Search screen rotates. You can type and see results. After rotating back, the screen is correct. The app does not close.
- Priority: P2

---

E2E-557 — Rotation on Account/Profile screen
- What you need: App open, rotation not locked
- Before you start: You are on the Account or Profile screen
- Steps:
  1. Rotate to landscape.
  2. Look at the options (Edit Profile, Logout, etc.).
  3. Rotate back to portrait.
- Desired result: The screen rotates. All options are visible and tappable. After rotating back, the screen is correct. The app does not close.
- Priority: P2

---

E2E-558 — App opens after system update (if possible to test)
- What you need: App installed, device updated (e.g. Android security update) or same version
- Before you start: Device has been restarted after an update (or skip if no update available)
- Steps:
  1. Open the app.
  2. Go to dashboard and one tab.
  3. Look at the screen.
- Desired result: The app opens and works. No crash or persistent error. If you cannot test after a real update, note "N/A – no update applied".
- Priority: P3

---

E2E-559 — Install on a device with another user profile (if supported)
- What you need: Device with multiple user accounts (e.g. Owner and Guest)
- Before you start: You are on the second user profile (e.g. Guest)
- Steps:
  1. Install the app on this profile (or open it if already installed).
  2. Open the app. Complete onboarding and login if possible.
  3. Use the dashboard and one tab.
- Desired result: The app installs and opens. You can use it the same way as on the main profile, or you see a clear message if the app is not supported on this profile. The app does not crash.
- Priority: P3

---

E2E-560 — Summary: all mobile-specific checks
- What you need: App installed, phone with normal settings
- Before you start: You have run at least the P1 mobile cases (incoming call, gesture Back, lock/unlock, split screen, small screen, home gesture)
- Steps:
  1. Skim the list of mobile-specific cases (E2E-521 to E2E-559).
  2. Note any that failed in your test run.
  3. Re-test critical ones (call interrupt, gesture Back, lock/unlock) if needed.
- Desired result: You have a clear list of which mobile-specific cases passed or failed. P1 cases must pass for release.
- Priority: P1

---

---

## 1. App launch and installation

---

E2E-001 — App installs successfully
- What you need: The app installation file (APK) and an Android phone or tablet.
- Before you start: Your phone allows installing apps from the place you got the file (e.g. in Settings → Security, “Install unknown apps” is allowed for that source).
- Steps:
  1. Open the folder or link where the app file (APK) is.
  2. Tap the APK file.
  3. If the phone asks, tap “Install” (or “Next” and then “Install”).
  4. Wait until the installation finishes.
  5. See if any error message appears.
- Desired result: The app installs without errors. You see “Installed” or “Open” at the end. The app icon appears on your home screen or in the app list. No error pop-up is shown.
- Priority: P1

---

E2E-002 — App opens when you tap its icon
- What you need: The app already installed on your phone.
- Before you start: The app is not currently open (if it is, close it from recent apps first).
- Steps:
  1. Go to the home screen or app list.
  2. Find the Finosauras / Saras app icon.
  3. Tap the icon once.
  4. Wait a few seconds.
- Desired result: The app opens and the first screen appears (either a language/welcome screen or the login screen). The app does not close immediately and does not show “App has stopped”.
- Priority: P1

---

E2E-003 — App opens within a reasonable time
- What you need: The app installed; the app not running in the background.
- Before you start: Close the app from recent apps so it is not running.
- Steps:
  1. Tap the app icon to open the app.
  2. Note the time from tap until you see the first usable screen (where you can tap something).
  3. Check whether this time is 10 seconds or less.
- Desired result: Within 10 seconds you see the first screen where you can do something (e.g. choose language or enter phone number). The screen is not stuck on a blank or loading screen for more than 10 seconds.
- Priority: P1

---

E2E-004 — First screen shows a loading or welcome state
- What you need: The app installed.
- Before you start: None.
- Steps:
  1. Tap the app icon to open the app.
  2. Look at the very first thing that appears (for 2–3 seconds).
- Desired result: You see either a splash screen (logo or “Saras”/“Finosauras”), or a loading indicator, or the language/welcome screen. The screen is not completely blank with no logo or text at all.
- Priority: P2

---

E2E-005 — App does not close by itself on first open
- What you need: The app installed.
- Before you start: Close the app if it is open.
- Steps:
  1. Tap the app icon to open the app.
  2. Wait 5 seconds without tapping anything.
  3. Check if the app is still on screen or if it closed and you are back at the home screen.
- Desired result: After 5 seconds the app is still open and you still see the app’s screen. The app does not close by itself and does not show “App has stopped”.
- Priority: P1

---

E2E-006 — Screen rotates correctly when you turn the phone
- What you need: The app installed; a phone that can rotate the screen (rotation not locked).
- Before you start: Open the app so that you see any screen (e.g. language or login). Ensure rotation is allowed in your phone’s quick settings.
- Steps:
  1. Hold the phone in portrait (vertical). Note what you see.
  2. Rotate the phone to landscape (horizontal).
  3. Wait 2 seconds. Look at the screen.
  4. Rotate back to portrait.
- Desired result: When you rotate the phone, the screen content rotates with it. Buttons and text remain visible and usable. Nothing is cut off or overlapping in a way that makes the app unusable. When you rotate back, the screen returns to normal.
- Priority: P2

---

E2E-007 — App icon and name are correct
- What you need: The app installed.
- Before you start: None.
- Steps:
  1. Go to the home screen or the list of all apps.
  2. Find the app you installed.
  3. Look at the icon and the name under the icon.
- Desired result: The icon looks like the official app icon (not a generic Android icon). The name is “Saras” or “Finosauras” (or the exact name your team uses). There are no wrong or placeholder names.
- Priority: P3

---

E2E-008 — App opens correctly when opened several times in a row
- What you need: The app installed.
- Before you start: None.
- Steps:
  1. Open the app. Wait until you see the first screen. Then close the app (swipe away from recent apps).
  2. Open the app again. Wait for the first screen. Close again.
  3. Open the app a third time. Wait for the first screen.
- Desired result: Each time you open the app, it opens and shows the correct first screen. The app does not show a blank screen, wrong screen, or “App has stopped” on the second or third open.
- Priority: P2

---

E2E-009 — App resumes when opened from recent apps
- What you need: The app installed and logged in (or on any screen).
- Before you start: You have the app open and you are on a specific screen (e.g. Trades tab).
- Steps:
  1. Press the phone’s Home button (or swipe up) so the app goes to the background.
  2. Open the list of recent apps (square or recent-apps button).
  3. Tap the Finosauras / Saras app to bring it back.
  4. Look at the screen.
- Desired result: The app comes back to the same screen you were on (e.g. still on Trades). You do not have to log in again. The app does not restart from the beginning.
- Priority: P1

---

E2E-010 — App opens even when the phone has little free memory
- What you need: The app installed; a phone that might have limited free RAM (e.g. many apps open, or an older phone).
- Before you start: You can try closing other apps to simulate low memory, or use the phone as you normally do.
- Steps:
  1. Open the app.
  2. See whether it opens or shows an error.
- Desired result: The app either opens and shows the first screen, or shows a clear message (e.g. “Not enough memory” or “Please close other apps”). The app does not close immediately without any message.
- Priority: P2

---

E2E-011 — App version can be seen in phone settings
- What you need: The app installed.
- Before you start: None.
- Steps:
  1. Open your phone’s Settings.
  2. Go to Apps (or Application manager).
  3. Find “Saras” or “Finosauras” in the list and tap it.
  4. Look for “Version” or similar on the app info screen.
- Desired result: You can see a version number (e.g. 1.0.0 or 2.3.1). This helps you report which version you tested.
- Priority: P3

---

E2E-012 — App opens with airplane mode on
- What you need: The app installed.
- Before you start: Turn on Airplane mode in your phone’s quick settings or Settings.
- Steps:
  1. Open the app.
  2. Wait until the first screen appears.
- Desired result: The app opens and shows a screen (e.g. language or login). It may later show “No internet” or “Check connection” when you try to log in or load data, but the app itself opens and does not crash on launch.
- Priority: P2

---

E2E-013 — App opens with mobile data and Wi‑Fi off
- What you need: The app installed.
- Before you start: Turn off Wi‑Fi and mobile data (or use a phone without SIM and no Wi‑Fi).
- Steps:
  1. Open the app.
  2. Wait until the first screen appears.
- Desired result: The app opens and shows the first screen. When you try to log in or load content, it may show a “No internet” or “Check your connection” message, but the app does not crash on opening.
- Priority: P2

---

E2E-014 — App opens after phone restart
- What you need: The app installed.
- Before you start: Restart your phone (power off and on, or restart from Settings).
- Steps:
  1. After the phone has restarted, unlock it.
  2. Find and tap the app icon.
  3. Wait for the app to open.
- Desired result: The app opens and shows the correct first screen (language, login, or dashboard if you were logged in before). The app does not crash or stay on a blank screen.
- Priority: P2

---

E2E-015 — Installing the app does not remove other apps or data
- What you need: The app installation file (APK); a phone with other apps and photos/files.
- Before you start: Note that you have other apps and some photos or files.
- Steps:
  1. Install the Finosauras / Saras app using the APK.
  2. After installation, open your app list and check a few other apps.
  3. Open your gallery or file manager and check that your files are still there.
- Desired result: Other apps are still installed and open normally. Your photos and files are still there. Installing this app does not delete or damage other apps or your data.
- Priority: P2

---

## 2. Onboarding — language and welcome screens

---

E2E-016 — First-time user sees the onboarding screen
- What you need: The app installed; first time opening the app (or app data cleared so it behaves like first time).
- Before you start: The app has never been fully set up on this device, or you have cleared the app’s data.
- Steps:
  1. Open the app.
  2. Look at the first screen that appears.
- Desired result: You see either a language selection screen (e.g. “English” and “Hindi”) or a welcome screen with a “Get Started” or similar button. You do not go straight to the login screen without seeing any welcome or language choice (unless the app design says otherwise).
- Priority: P1

---

E2E-017 — English option is visible and can be tapped
- What you need: The app open on the first onboarding screen (language or welcome).
- Before you start: You are on the screen where you can choose language or see “Get Started”.
- Steps:
  1. Look at the screen for an option that says “English”.
  2. Tap “English” once.
  3. See what happens.
- Desired result: You can see the “English” option clearly. When you tap it, something happens (e.g. it gets selected, or the next screen appears). The tap is registered and the app does not ignore it.
- Priority: P1

---

E2E-018 — Hindi option is visible
- What you need: The app open on the language selection screen.
- Before you start: You are on the first onboarding screen where language is chosen.
- Steps:
  1. Look for an option that says “Hindi” or “हिंदी (Hindi)”.
  2. Check that you can see it and tap it.
- Desired result: You can see the Hindi option. When you tap it, the app responds (e.g. selects Hindi or moves to the next step). The option is not hidden or unresponsive.
- Priority: P1

---

E2E-019 — Choosing English takes you to the next onboarding step
- What you need: The app open on the language screen.
- Before you start: You see “English” and “Hindi” (or similar).
- Steps:
  1. Tap “English”.
  2. Look at the screen that appears next.
- Desired result: The next screen appears. You see something like “Get Started” or a short welcome message and a button to continue. The screen is in English. You do not stay on the same language screen with no change.
- Priority: P1

---

E2E-020 — Choosing Hindi shows the next step in Hindi
- What you need: The app open on the language screen.
- Before you start: You see “English” and “Hindi”.
- Steps:
  1. Tap “Hindi” (or “हिंदी”).
  2. Look at the next screen.
- Desired result: The next onboarding screen appears. The text on that screen is in Hindi (or the language you selected). You see a button like “Get Started” or “आगे बढ़ें” or similar to continue.
- Priority: P1

---

E2E-021 — “Get Started” button is visible
- What you need: You have chosen a language and are on the next onboarding screen.
- Before you start: You are on the screen that appears after choosing English or Hindi.
- Steps:
  1. Look at the screen for a button that says “Get Started” (or “शुरू करें” in Hindi).
  2. Check that the button is visible and not cut off.
- Desired result: You can clearly see a “Get Started” (or equivalent) button. It is fully visible and looks tappable. You do not have to scroll to see it (unless the design has a scrollable screen).
- Priority: P1

---

E2E-022 — Tapping “Get Started” moves you to the next screen
- What you need: You are on the screen that has the “Get Started” button.
- Before you start: You see “Get Started” (or equivalent).
- Steps:
  1. Tap the “Get Started” button once.
  2. Wait 1–2 seconds.
  3. Look at the new screen.
- Desired result: The app moves to the next screen. You might see “Proceed” or another welcome message. You do not stay on the same “Get Started” screen. The app does not close.
- Priority: P1

---

E2E-023 — “Proceed” button is visible
- What you need: You have tapped “Get Started” and are on the next onboarding screen.
- Before you start: You are on the screen that has “Proceed” or an arrow (e.g. “Proceed →”).
- Steps:
  1. Look for a button that says “Proceed” or “Proceed →” (or equivalent in Hindi).
  2. Check that it is visible.
- Desired result: You can see the “Proceed” (or equivalent) button clearly. It is not hidden or cut off.
- Priority: P1

---

E2E-024 — Tapping “Proceed” takes you to the login or main app
- What you need: You are on the screen with the “Proceed” button.
- Before you start: You have completed the previous onboarding steps (language and Get Started).
- Steps:
  1. Tap the “Proceed” or “Proceed →” button.
  2. Wait 2–3 seconds.
  3. Look at the screen.
- Desired result: Onboarding ends. You see either the login screen (where you enter your phone number) or the main app screen (dashboard). You do not see another onboarding or welcome screen. The app does not close.
- Priority: P1

---

E2E-025 — Welcome or greeting text is shown on onboarding
- What you need: The app open on any onboarding screen.
- Before you start: None.
- Steps:
  1. Look at the first or second onboarding screen.
  2. Look for text that says “Welcome” or a greeting like “Saras is free!” or similar.
- Desired result: You see some welcome or greeting text (e.g. “Welcome” or “Saras is free!”). The screen does not look empty or show only a button with no explanation.
- Priority: P2

---

E2E-026 — App name or logo is visible on onboarding
- What you need: The app open on an onboarding screen.
- Before you start: None.
- Steps:
  1. Look at the onboarding screens.
  2. Look for the app name “Saras” or “Finosauras” or a logo.
- Desired result: You can see the app name or logo on at least one onboarding screen. This confirms to the user which app they are using.
- Priority: P2

---

E2E-027 — Full onboarding in English works from start to finish
- What you need: The app open for the first time (or app data cleared).
- Before you start: You are on the very first screen.
- Steps:
  1. Tap “English”.
  2. Tap “Get Started” (or the button that appears).
  3. Tap “Proceed” (or the button that appears).
  4. Look at the screen.
- Desired result: You finish onboarding and reach either the login screen (phone number and “Get OTP”) or the main app. No step is missing. You do not get stuck on any screen. The app does not close.
- Priority: P1

---

E2E-028 — Back button on second onboarding screen goes back
- What you need: You are on the second onboarding screen (the one after “Get Started” or with “Proceed”).
- Before you start: You have reached the screen with “Proceed”.
- Steps:
  1. Press the phone’s Back button (or the back arrow on screen if there is one).
  2. Look at the screen.
- Desired result: You go back to the previous onboarding screen (e.g. the one with “Get Started” or the language screen). You do not exit the app. You can tap “Get Started” or “Proceed” again to move forward.
- Priority: P2

---

E2E-029 — Tapping “Get Started” twice does not break the flow
- What you need: You are on the screen with the “Get Started” button.
- Before you start: None.
- Steps:
  1. Tap “Get Started” two times quickly (double-tap).
  2. Look at the screen.
- Desired result: The app moves to the next screen only once. You do not see two identical screens, and the app does not close or show an error. You can continue normally (e.g. tap “Proceed”).
- Priority: P2

---

E2E-030 — Tapping “Proceed” twice does not break the flow
- What you need: You are on the screen with the “Proceed” button.
- Before you start: None.
- Steps:
  1. Tap “Proceed” two times quickly (double-tap).
  2. Look at the screen.
- Desired result: The app moves to the login or main app screen only once. The app does not close, show an error, or open the same screen twice. You see the login screen or dashboard.
- Priority: P2

---

E2E-031 — Rotating the phone during onboarding keeps the screen usable
- What you need: The app open on any onboarding screen; phone rotation enabled.
- Before you start: You are on the language screen or the “Get Started” / “Proceed” screen.
- Steps:
  1. Rotate the phone from portrait to landscape.
  2. Look at the screen. Check if you can still see and tap the buttons.
  3. Rotate back to portrait.
- Desired result: After rotation, the screen adjusts. All buttons (English, Hindi, Get Started, Proceed) are still visible and you can tap them. Nothing important is cut off. When you rotate back, the screen looks correct again.
- Priority: P2

---

E2E-032 — After completing onboarding once, reopening the app skips onboarding
- What you need: You have already completed onboarding and (if required) logged in at least once.
- Before you start: You have closed the app completely (swipe away from recent apps).
- Steps:
  1. Open the app again.
  2. Look at the first screen.
- Desired result: You do not see the language or “Get Started” / “Proceed” screens again. You see either the login screen or the main app (dashboard) if you were already logged in. Onboarding is not shown a second time.
- Priority: P1

---

E2E-033 — Long press on “English” does not break anything
- What you need: The app open on the language selection screen.
- Before you start: You see “English” and “Hindi”.
- Steps:
  1. Press and hold your finger on “English” for about 2 seconds (long press).
  2. Release. Then tap “English” once normally.
  3. See what happens.
- Desired result: After the long press and then normal tap, the app still works. You either move to the next screen or “English” is selected. The app does not close or show an error.
- Priority: P3

---

E2E-034 — Swiping left or right on onboarding (if the screen has slides)
- What you need: The app open on onboarding; if the design has multiple slides or pages.
- Before you start: You are on the first or second onboarding screen.
- Steps:
  1. Swipe your finger left across the screen. See if the content changes.
  2. Swipe right. See if it goes back.
  3. If there are no slides, just note “No swipeable slides”.
- Desired result: If the app has multiple onboarding slides, swiping changes the slide and you can go back with a swipe the other way. If the app has no slides, swiping does nothing and the app does not crash.
- Priority: P3

---

E2E-035 — All onboarding buttons are easy to tap
- What you need: The app open on any onboarding screen.
- Before you start: None.
- Steps:
  1. On each onboarding screen, tap each button once (English, Hindi, Get Started, Proceed).
  2. Note whether every tap is registered (something happens).
- Desired result: Every button responds to a single tap. Buttons are not too small and do not require multiple taps. You can complete onboarding by tapping each button once in order.
- Priority: P3

---

## 3. Login — phone number and OTP

---

E2E-036 — Login screen appears after onboarding
- What you need: You have just finished onboarding (tapped Proceed).
- Before you start: You completed the language and Get Started / Proceed steps.
- Steps:
  1. After tapping “Proceed”, wait 2–3 seconds.
  2. Look at the screen.
- Desired result: You see the login screen. There is a place to enter your phone number and a button that says “Get OTP” (or similar). You do not see the onboarding screens anymore.
- Priority: P1

---

E2E-037 — Phone number box is visible and tappable
- What you need: You are on the login screen.
- Before you start: None.
- Steps:
  1. Look at the screen for a box or field where you type your phone number.
  2. Tap inside that box once.
- Desired result: You can see the phone number input box clearly. When you tap it, the box is selected (maybe a cursor appears or the box is highlighted) and the keyboard may appear. You can type in it.
- Priority: P1

---

E2E-038 — “Get OTP” button is visible
- What you need: You are on the login screen.
- Before you start: None.
- Steps:
  1. Look for a button that says “Get OTP” (or “Send OTP” or similar).
  2. Check that it is visible and not hidden.
- Desired result: You can see the “Get OTP” button. It is clear and looks like a button you can tap.
- Priority: P1

---

E2E-039 — Entering a valid 10-digit phone and tapping Get OTP
- What you need: You are on the login screen; a valid Indian mobile number (10 digits); phone has SMS/network so OTP can be sent.
- Before you start: None.
- Steps:
  1. Tap the phone number box.
  2. Type your 10-digit mobile number (e.g. 9876543210). Do not add +91 or spaces unless the box allows it.
  3. Tap the “Get OTP” button.
  4. Wait 5–10 seconds. Look at the screen.
- Desired result: After you tap “Get OTP”, the app shows either the OTP entry screen (where you type the 6-digit code) or a message like “OTP sent”. You may receive an SMS with the OTP on your phone. The app does not close.
- Priority: P1

---

E2E-040 — Leaving phone number empty and tapping Get OTP
- What you need: You are on the login screen.
- Before you start: The phone number box is empty.
- Steps:
  1. Do not type anything in the phone number box (leave it empty).
  2. Tap the “Get OTP” button (if the button is enabled and you can tap it).
  3. Look at the screen.
- Desired result: The app shows an error message like “Please enter phone number” or “Enter valid mobile number”. The app does not send an OTP and does not go to the next screen. Or the “Get OTP” button is disabled (greyed out) so you cannot tap it when the box is empty.
- Priority: P1

---

E2E-041 — Entering only 9 digits and tapping Get OTP
- What you need: You are on the login screen.
- Before you start: None.
- Steps:
  1. Tap the phone number box and type exactly 9 digits (e.g. 987654321).
  2. Tap “Get OTP”.
  3. Look at the screen.
- Desired result: The app shows an error message like “Enter valid 10-digit number” or “Invalid phone number”. The app does not go to the OTP screen. You stay on the login screen so you can correct the number.
- Priority: P1

---

E2E-042 — Entering letters or symbols in the phone number box
- What you need: You are on the login screen.
- Before you start: None.
- Steps:
  1. Tap the phone number box.
  2. Try to type letters (e.g. “abc”) or symbols (e.g. @ #).
  3. See what appears in the box.
- Desired result: Either the box accepts only numbers (letters and symbols do not appear), or when you tap “Get OTP” the app shows an error like “Enter valid phone number”. The app does not accept invalid characters as a valid phone number.
- Priority: P1

---

E2E-043 — Keyboard appears when you tap the phone number box
- What you need: You are on the login screen.
- Before you start: The keyboard is not visible.
- Steps:
  1. Tap inside the phone number box.
  2. Look at the bottom of the screen.
- Desired result: The phone’s keyboard appears so you can type. It may be a number-only keyboard or a full keyboard. You can type digits in the box.
- Priority: P2

---

E2E-044 — Keyboard goes away when you tap outside
- What you need: You are on the login screen and the keyboard is open.
- Before you start: You have tapped the phone box and the keyboard is showing.
- Steps:
  1. Tap somewhere outside the phone number box (e.g. on an empty area of the screen).
  2. Or press the phone’s Back button.
  3. Look at the screen.
- Desired result: The keyboard closes and hides. You can still see the login form. The app does not close.
- Priority: P2

---

E2E-045 — OTP screen appears after tapping Get OTP with valid number
- What you need: You entered a valid 10-digit number and tapped “Get OTP”; your phone can receive SMS.
- Before you start: You have received or will receive an OTP on your phone (or use a test number that gives a fixed OTP).
- Steps:
  1. Enter a valid 10-digit mobile number.
  2. Tap “Get OTP”.
  3. Wait up to 15 seconds.
  4. Look at the screen.
- Desired result: The screen changes to the OTP screen. You see a box to enter the 6-digit OTP and a “Submit” (or “Verify”) button. You do not stay on the phone number screen with no change.
- Priority: P1

---

E2E-046 — You can type a 6-digit OTP in the OTP box
- What you need: You are on the OTP screen (after Get OTP).
- Before you start: You have the OTP code (from SMS or test data).
- Steps:
  1. Tap the OTP input box.
  2. Type the 6-digit OTP (e.g. 123456).
  3. Check that all 6 digits appear.
- Desired result: The OTP box accepts 6 digits. All digits appear in the box. You can see what you typed (or dots if the app hides the digits for security).
- Priority: P1

---

E2E-047 — Entering correct OTP and tapping Submit completes login
- What you need: You are on the OTP screen; you have the correct 6-digit OTP (from SMS or test account).
- Before you start: None.
- Steps:
  1. Type the correct 6-digit OTP in the OTP box.
  2. Tap the “Submit” (or “Verify”) button.
  3. Wait 5–10 seconds.
  4. Look at the screen.
- Desired result: Login succeeds. You see either the profile setup screen (if first time) or the main app screen (dashboard with Trades, News, etc.). You do not see an error. The app does not close.
- Priority: P1

---

E2E-048 — “Submit” button is visible on the OTP screen
- What you need: You are on the OTP screen.
- Before you start: None.
- Steps:
  1. Look for the button that submits the OTP (usually “Submit” or “Verify”).
  2. Check that it is visible and not covered by the keyboard.
- Desired result: You can see the Submit/Verify button. If the keyboard is open, you can either see the button or scroll the screen to tap it. The button is not permanently hidden.
- Priority: P1

---

E2E-049 — Entering wrong OTP shows an error
- What you need: You are on the OTP screen.
- Before you start: None. Use a wrong OTP on purpose (e.g. 000000 or 111111).
- Steps:
  1. Type a wrong 6-digit OTP (not the one sent to your phone).
  2. Tap “Submit”.
  3. Look at the screen.
- Desired result: The app shows an error message like “Invalid OTP” or “Wrong code. Please try again.” You stay on the OTP screen so you can enter the correct OTP. The app does not log you in and does not close.
- Priority: P1

---

E2E-050 — Leaving OTP empty and tapping Submit
- What you need: You are on the OTP screen.
- Before you start: The OTP box is empty.
- Steps:
  1. Do not type anything in the OTP box.
  2. Tap “Submit” (if the button is enabled).
  3. Look at the screen.
- Desired result: The app shows an error like “Please enter OTP” or “Enter verification code”. You stay on the OTP screen. The app does not proceed to the next screen.
- Priority: P1

---

E2E-051 — Entering only 4 digits in OTP and tapping Submit
- What you need: You are on the OTP screen.
- Before you start: None.
- Steps:
  1. Type only 4 digits in the OTP box (e.g. 1234).
  2. Tap “Submit”.
  3. Look at the screen.
- Desired result: The app shows an error like “Enter 6-digit OTP” or “Invalid OTP”. You stay on the OTP screen. The app does not accept 4 digits as a valid OTP.
- Priority: P1

---

E2E-052 — Back button on OTP screen returns to phone number screen
- What you need: You are on the OTP screen.
- Before you start: None.
- Steps:
  1. Press the phone’s Back button (or tap a back arrow on screen if there is one).
  2. Look at the screen.
- Desired result: You go back to the login screen where you enter your phone number. You can change the number and tap “Get OTP” again. The app does not close.
- Priority: P2

---

E2E-053 — “Resend OTP” works (if the option is shown)
- What you need: You are on the OTP screen; the app shows a “Resend OTP” or “Send again” link.
- Before you start: You have been on the OTP screen for a while (you may need to wait 30–60 seconds for Resend to appear).
- Steps:
  1. Tap “Resend OTP” (or “Send again”).
  2. Wait a few seconds. Check your phone for a new SMS.
  3. Look at the screen (e.g. for a countdown or “OTP sent again” message).
- Desired result: Either a new OTP is sent and you get an SMS, or the app shows a message like “OTP sent again” or a countdown (e.g. “Resend in 60 seconds”). The app does not close. You can enter the new OTP and submit.
- Priority: P2

---

E2E-054 — Login with the test phone number and test OTP
- What you need: The test phone number and test OTP given by your team (e.g. from a test document or environment variables).
- Before you start: You are on the login screen.
- Steps:
  1. Enter the test phone number in the phone box.
  2. Tap “Get OTP”.
  3. Wait for the OTP screen.
  4. Enter the test OTP in the OTP box.
  5. Tap “Submit”.
  6. Wait and look at the screen.
- Desired result: Login succeeds. You reach the profile setup screen or the main app (dashboard). You can use the app normally. This confirms the test account works.
- Priority: P1

---

E2E-055 — After login, sending app to background and opening again keeps you logged in
- What you need: You have just logged in and are on the profile screen or dashboard.
- Before you start: None.
- Steps:
  1. Press the Home button (or swipe up) so the app goes to the background.
  2. Wait 5 seconds.
  3. Open the app again from recent apps or the app icon.
  4. Look at the screen.
- Desired result: The app opens and you are still logged in. You see the same screen (profile or dashboard) or the main app. You do not see the login screen again.
- Priority: P1

---

E2E-056 — Entering wrong OTP several times (3–5 times)
- What you need: You are on the OTP screen.
- Before you start: None.
- Steps:
  1. Type a wrong OTP (e.g. 000000). Tap Submit. Note the message.
  2. Repeat 2–4 more times (wrong OTP, then Submit).
  3. See if the app shows a different message or blocks you after several attempts.
- Desired result: The app shows an error each time (e.g. “Invalid OTP”). After several wrong attempts, the app may show a message like “Too many attempts. Try again later” or “Resend OTP after X minutes”. The app does not close and does not allow login with wrong OTP.
- Priority: P2

---

E2E-057 — Pasting a phone number into the phone box
- What you need: You are on the login screen; a 10-digit number copied (e.g. from Notes or SMS).
- Before you start: Copy a valid 10-digit number to the clipboard.
- Steps:
  1. Tap the phone number box.
  2. Long-press in the box and choose “Paste” (or use the paste option from the keyboard).
  3. See if the number appears.
  4. Tap “Get OTP”.
- Desired result: The pasted number appears in the phone box. You can tap “Get OTP” and the app sends the OTP (or shows the OTP screen). Pasting works and does not cause an error.
- Priority: P2

---

E2E-058 — Pasting the OTP into the OTP box
- What you need: You are on the OTP screen; the OTP is copied (e.g. from the SMS app).
- Before you start: Copy the 6-digit OTP from the SMS to the clipboard.
- Steps:
  1. Tap the OTP box.
  2. Long-press and choose “Paste” (or paste from keyboard).
  3. See if the OTP appears.
  4. Tap “Submit”.
- Desired result: The pasted OTP appears in the box. When you tap “Submit”, the app accepts it and logs you in (if the OTP is correct). Pasting works and does not cause an error.
- Priority: P2

---

E2E-059 — Already logged in: reopening app does not show login
- What you need: You have already logged in and used the app; you are on the dashboard or any screen inside the app.
- Before you start: Close the app completely (swipe away from recent apps).
- Steps:
  1. Open the app again by tapping the icon.
  2. Wait for the app to load.
  3. Look at the first screen.
- Desired result: The app opens directly to the main app (dashboard or last screen). You do not see the login screen or the phone number / OTP screen. You are still logged in.
- Priority: P1

---

E2E-060 — No internet: Get OTP shows an error
- What you need: You are on the login screen; phone has no internet (turn off Wi‑Fi and mobile data, or use airplane mode).
- Before you start: Ensure no internet connection.
- Steps:
  1. Enter a valid 10-digit phone number.
  2. Tap “Get OTP”.
  3. Wait 10–15 seconds.
  4. Look at the screen.
- Desired result: The app shows an error message like “No internet connection”, “Check your network”, or “Could not send OTP. Try again.” The app does not close. When you turn the internet back on, you can try again.
- Priority: P1

---

E2E-061 — No internet: Submit OTP shows an error
- What you need: You are on the OTP screen with a valid OTP entered; then turn off internet before submitting.
- Before you start: Enter phone number, get OTP, reach OTP screen. Enter the OTP. Then turn off Wi‑Fi and mobile data.
- Steps:
  1. Type the OTP in the box.
  2. Tap “Submit”.
  3. Wait 10–15 seconds.
  4. Look at the screen.
- Desired result: The app shows an error like “No internet” or “Could not verify. Check connection.” You stay on the OTP screen. The app does not close. When you turn the internet back on, you can tap Submit again.
- Priority: P1

---

E2E-062 — Submit button is visible even when keyboard is open (small screen)
- What you need: You are on the OTP screen; use a phone with a small screen if possible.
- Before you start: Tap the OTP box so the keyboard opens.
- Steps:
  1. Tap the OTP box. Let the keyboard open.
  2. Look at the screen. Try to see the “Submit” button.
  3. If needed, scroll the screen a little (swipe up) to see if Submit appears.
- Desired result: You can see the “Submit” button (either fully visible or by scrolling a bit). You can tap it without closing the keyboard first. The button is not permanently hidden behind the keyboard.
- Priority: P2

---

E2E-063 — Login screen shows correct labels and placeholders
- What you need: You are on the login screen.
- Before you start: None.
- Steps:
  1. Look at the phone number box. See if there is a label (e.g. “Mobile number”) or placeholder text (e.g. “Enter 10-digit number”).
  2. Look at the “Get OTP” button. Check that the text is clear and spelled correctly.
- Desired result: The phone number field has a clear label or placeholder. The button clearly says “Get OTP” (or the correct text in your language). There are no spelling mistakes or wrong language. A new user can understand what to do.
- Priority: P2

---

E2E-064 — Very long number in phone box (e.g. 20 digits)
- What you need: You are on the login screen.
- Before you start: None.
- Steps:
  1. Tap the phone number box.
  2. Type 20 or more digits (e.g. 98765432109876543210).
  3. Look at what appears in the box. Then tap “Get OTP”.
- Desired result: Either the box allows only 10 digits (extra digits do not appear), or the app shows an error like “Enter valid 10-digit number” when you tap “Get OTP”. The app does not crash. You can delete the extra digits and enter a valid number.
- Priority: P2

---

E2E-065 — OTP screen shows correct labels
- What you need: You are on the OTP screen.
- Before you start: None.
- Steps:
  1. Look at the OTP input box. See if there is a label or placeholder (e.g. “Enter OTP”, “6-digit code”).
  2. Look at the Submit button. Check the text.
- Desired result: The OTP box has a clear label or placeholder. The button says “Submit” or “Verify” (or correct text in your language). The user can understand what to enter and what to tap.
- Priority: P2

---

## 4. Profile setup (first-time user after login)

---

E2E-066 — Profile screen appears after first-time login
- What you need: You have just logged in for the first time (entered OTP and tapped Submit).
- Before you start: You have never completed profile setup on this device before.
- Steps:
  1. Complete login with phone and OTP. Tap Submit.
  2. Wait 3–5 seconds.
  3. Look at the screen.
- Desired result: You see the profile setup screen. There are boxes to enter your name and email (and maybe date of birth or gender). There is a “Submit” or “Next” or “Continue” button. You do not go straight to the main app without seeing the profile form.
- Priority: P1

---

E2E-067 — Name box is visible and you can type in it
- What you need: You are on the profile setup screen.
- Before you start: None.
- Steps:
  1. Look for the box where you enter your name.
  2. Tap the name box. Type your name (e.g. “Test User”).
  3. Check that the letters appear.
- Desired result: The name box is visible. When you tap it, you can type and the letters appear in the box. The keyboard opens. You can type at least a few words.
- Priority: P1

---

E2E-068 — Email box is visible and you can type in it
- What you need: You are on the profile setup screen.
- Before you start: None.
- Steps:
  1. Look for the box where you enter your email.
  2. Tap the email box. Type an email (e.g. “test@example.com”).
  3. Check that the text appears.
- Desired result: The email box is visible. When you tap it, you can type and the text appears. You can enter a full email address with @ and a domain.
- Priority: P1

---

E2E-069 — Submit or Next or Continue button is visible
- What you need: You are on the profile setup screen.
- Before you start: None.
- Steps:
  1. Look at the bottom or middle of the screen for a button to finish profile setup.
  2. Check if it says “Submit”, “Next”, “Continue”, or “Done”.
- Desired result: You can see a clear button to submit or continue. The button is not hidden and is easy to tap.
- Priority: P1

---

E2E-070 — Entering name and email and tapping Submit completes profile
- What you need: You are on the profile setup screen.
- Before you start: None.
- Steps:
  1. Type your name in the name box (e.g. “Automation User”).
  2. Type your email in the email box (e.g. “user@example.com”).
  3. Tap “Submit” (or “Next” or “Continue”).
  4. Wait 3–5 seconds. Look at the screen.
- Desired result: The app saves your profile. You see either a “Account Created” or “Success” message, or you go directly to the main app (dashboard with Trades, News, etc.). The app does not show an error and does not close.
- Priority: P1

---

E2E-071 — Leaving name empty and tapping Submit
- What you need: You are on the profile setup screen.
- Before you start: Leave the name box empty. You can fill the email or leave it.
- Steps:
  1. Do not type anything in the name box.
  2. Tap “Submit” (or “Next”).
  3. Look at the screen.
- Desired result: The app shows an error message like “Please enter name” or “Name is required”. You stay on the profile screen. The app does not go to the next screen until you enter a name.
- Priority: P1

---

E2E-072 — Entering invalid email and tapping Submit
- What you need: You are on the profile setup screen.
- Before you start: None.
- Steps:
  1. Type a name in the name box.
  2. Type an invalid email (e.g. “notanemail”, “test@”, “@nodomain.com”).
  3. Tap “Submit”.
  4. Look at the screen.
- Desired result: The app shows an error like “Enter valid email” or “Invalid email address”. You stay on the profile screen. You can correct the email and try again.
- Priority: P1

---

E2E-073 — Date of birth field works (if the screen has it)
- What you need: You are on the profile setup screen and there is a date of birth (DOB) field.
- Before you start: None.
- Steps:
  1. Tap the date of birth field.
  2. See if a calendar or date picker opens. Select a date (e.g. 01-Jan-1990).
  3. Check that the chosen date appears in the field.
- Desired result: When you tap the DOB field, you can select a date (via calendar or list). The selected date is shown in the field. You can continue with profile submit.
- Priority: P2

---

E2E-074 — Gender dropdown works (if the screen has it)
- What you need: You are on the profile setup screen and there is a gender or title dropdown.
- Before you start: None.
- Steps:
  1. Tap the gender (or title) dropdown.
  2. Select an option (e.g. Male, Female, Other, or Prefer not to say).
  3. See that the selection is saved and shown.
- Desired result: The dropdown opens and shows options. When you select one, it is saved and displayed. You can then submit the profile.
- Priority: P2

---

E2E-075 — Skip or Later button (if present) skips profile
- What you need: You are on the profile setup screen and there is a “Skip” or “Later” or “I’ll do this later” option.
- Before you start: None.
- Steps:
  1. Do not fill the name or email (or fill only some fields).
  2. Tap “Skip” or “Later” (or equivalent).
  3. Look at the screen.
- Desired result: The app skips profile setup and takes you to the main app (dashboard). You can use the app. You may be able to complete profile later from Account or Settings.
- Priority: P2

---

E2E-076 — Returning user does not see profile setup again
- What you need: You have already completed profile setup once and logged in again (or reopened the app).
- Before you start: You are logging in with an account that already has a completed profile.
- Steps:
  1. Log in with phone and OTP.
  2. After Submit on OTP screen, wait and look at the screen.
- Desired result: You do not see the profile setup screen. You go directly to the main app (dashboard). The app remembers that you already completed profile.
- Priority: P1

---

E2E-077 — Keyboard closes after tapping Submit on profile
- What you need: You are on the profile setup screen and the keyboard is open (you have tapped name or email).
- Before you start: None.
- Steps:
  1. Type something in the name or email box so the keyboard is open.
  2. Tap “Submit” (or “Next”).
  3. Look at the screen.
- Desired result: The keyboard closes and the next screen appears (Account Created or dashboard). The keyboard does not stay on screen and block the next screen.
- Priority: P2

---

E2E-078 — Very long name (e.g. 100 characters)
- What you need: You are on the profile setup screen.
- Before you start: None.
- Steps:
  1. Type a very long name (e.g. 100 letters or more, or copy-paste a long text).
  2. Tap “Submit”.
  3. See what happens.
- Desired result: Either the app accepts the name (maybe it has a limit and cuts the rest), or it shows an error like “Name is too long”. The app does not close. You can correct and submit.
- Priority: P2

---

E2E-079 — Name with special characters (e.g. accents, apostrophe)
- What you need: You are on the profile setup screen.
- Before you start: None.
- Steps:
  1. Type a name with special characters (e.g. “José”, “O’Brien”, “Prashant-Kumar”).
  2. Tap “Submit”.
  3. Look at the screen.
- Desired result: The app accepts the name and saves the profile, or shows a clear error if such names are not allowed. The app does not crash. If accepted, the name is saved correctly.
- Priority: P2

---

E2E-080 — Profile screen labels are clear
- What you need: You are on the profile setup screen.
- Before you start: None.
- Steps:
  1. Read the labels next to or above each box (Name, Email, etc.).
  2. Check that the Submit/Next button text is clear.
- Desired result: Each field has a clear label (e.g. “Full name”, “Email address”). The button text is clear (e.g. “Submit”, “Continue”). A new user can understand what to enter without help.
- Priority: P3

---

E2E-081 — Add photo or profile picture (if the screen has it)
- What you need: You are on the profile setup screen and there is an “Add photo” or profile picture option.
- Before you start: None.
- Steps:
  1. Tap “Add photo” or the profile picture area.
  2. If the app asks for permission to access photos, allow it. Choose a photo from the gallery (or take one if the app offers).
  3. See if the photo appears on the profile screen.
- Desired result: You can tap to add a photo. After selecting, the photo appears on the profile screen. You can then submit the profile. If you skip it, you can still submit without a photo.
- Priority: P3

---

## 5. Account created and dashboard

---

E2E-082 — “Account Created” or success message after profile submit
- What you need: You have just filled the profile form and tapped Submit.
- Before you start: None.
- Steps:
  1. After tapping Submit on the profile screen, wait 3–5 seconds.
  2. Look at the screen for a success message.
- Desired result: You see a message like “Account Created”, “Success”, or “Welcome”. The screen may have a “Get Started” or “Continue” button to enter the app. You do not see an error.
- Priority: P1

---

E2E-083 — Tapping “Get Started” on Account Created screen opens the main app
- What you need: You are on the “Account Created” (or success) screen and there is a “Get Started” or “Continue” button.
- Before you start: None.
- Steps:
  1. Tap the “Get Started” or “Continue” button.
  2. Wait 2–3 seconds.
  3. Look at the screen.
- Desired result: The main app opens. You see the dashboard with the five tabs at the bottom (Trades, Trending, News, Opinions, Advisors). You can tap each tab and use the app.
- Priority: P1

---

E2E-084 — Dashboard appears after login when profile was already done
- What you need: You are a returning user; you have already completed profile earlier.
- Before you start: You have just entered OTP and tapped Submit.
- Steps:
  1. Log in with phone and OTP. Tap Submit.
  2. Wait 3–5 seconds.
  3. Look at the screen.
- Desired result: You go straight to the dashboard (main app with five tabs). You do not see the profile setup screen or the Account Created screen. The app opens to the main content.
- Priority: P1

---

E2E-085 — Bottom bar with five tabs is visible on the dashboard
- What you need: You are on the main app (dashboard) after login.
- Before you start: None.
- Steps:
  1. Look at the bottom of the screen.
  2. Count and read the tab names.
- Desired result: You see a bottom bar with five tabs. Usually they are: Trades, Trending (or Market), News, Opinions, Advisors (names may vary slightly). All five are visible and you can tap each one.
- Priority: P1

---

E2E-086 — First tab (Trades) is selected by default
- What you need: You have just opened the main app (dashboard).
- Before you start: You have not tapped any other tab yet.
- Steps:
  1. As soon as the dashboard loads, look at the bottom bar.
  2. See which tab is highlighted or selected (often the first one).
- Desired result: The first tab (usually “Trades”) is selected or highlighted. The screen shows the content for that tab (e.g. trade recommendations or a list). You do not see a blank screen.
- Priority: P1

---

E2E-087 — App name or logo is visible at the top of the dashboard
- What you need: You are on the dashboard.
- Before you start: None.
- Steps:
  1. Look at the top of the screen (header area).
  2. Look for the app name “Saras” or “Finosauras” or a logo.
- Desired result: You can see the app name or logo in the header. It helps you confirm you are in the right app.
- Priority: P2

---

E2E-088 — Search icon is visible at the top
- What you need: You are on the dashboard (any tab).
- Before you start: None.
- Steps:
  1. Look at the top-right or top area of the screen.
  2. Look for a search icon (magnifying glass) or “Search” button.
- Desired result: You can see a search icon or Search button. It is visible on the dashboard so you can search for stocks or content later.
- Priority: P1

---

E2E-089 — Notifications icon is visible at the top
- What you need: You are on the dashboard.
- Before you start: None.
- Steps:
  1. Look at the top area of the screen (often top-right).
  2. Look for a bell icon or “Notifications” button.
- Desired result: You can see a notifications (bell) icon or Notifications button. You can tap it later to open notifications.
- Priority: P1

---

E2E-090 — Dashboard does not close or freeze for 5 seconds
- What you need: You are on the dashboard.
- Before you start: None.
- Steps:
  1. Reach the dashboard and do not tap anything.
  2. Wait 5 seconds.
  3. Try tapping a tab or scrolling.
- Desired result: The app stays open. After 5 seconds you can tap tabs and scroll. The app does not close and does not show “App has stopped”. The screen does not freeze.
- Priority: P1

---

E2E-091 — Dashboard loads within about 10 seconds
- What you need: You have just tapped “Get Started” on the Account Created screen (or just logged in).
- Before you start: None.
- Steps:
  1. Tap “Get Started” (or complete login).
  2. Note the time. Wait until you see the dashboard with the five tabs and some content.
  3. Check if this took 10 seconds or less.
- Desired result: Within 10 seconds you see the dashboard: bottom tabs and at least some content (e.g. trade list or “No trades” message). The screen is not stuck on a loading spinner for more than 10 seconds.
- Priority: P2

---

E2E-092 — Rotating the phone on the dashboard keeps the screen usable
- What you need: You are on the dashboard; phone rotation is enabled.
- Before you start: None.
- Steps:
  1. Hold the phone in portrait. Note the tabs and content.
  2. Rotate the phone to landscape. Wait 2 seconds.
  3. Look at the screen. Try tapping a tab.
  4. Rotate back to portrait.
- Desired result: In landscape, the screen rotates and the bottom tabs and content are still visible and tappable. Nothing important is cut off. When you rotate back, the screen looks correct again.
- Priority: P2

---

E2E-093 — Trades tab shows recommendations or a list (or empty message)
- What you need: You are on the dashboard with the Trades tab selected.
- Before you start: None.
- Steps:
  1. Make sure the first tab (Trades) is selected.
  2. Look at the main area of the screen (below the header).
- Desired result: You see either a list of trade recommendations (cards with stock names, BUY/SELL, etc.) or a message like “No trades” or “No recommendations”. The screen is not blank. You can scroll if there are many items.
- Priority: P1

---

E2E-094 — Refresh button works (if there is one on the dashboard)
- What you need: You are on the dashboard and you see a Refresh button or icon.
- Before you start: None.
- Steps:
  1. Find the Refresh button (often near the top or on the Trades screen).
  2. Tap it once.
  3. Wait 3–5 seconds. Look at the screen.
- Desired result: After tapping Refresh, the app shows a loading state (spinner or “Loading…”) and then the content updates or stays the same. The app does not close. You can use the app normally after that.
- Priority: P2

---

E2E-095 — You can open Account or Profile from the dashboard
- What you need: You are on the dashboard.
- Before you start: None.
- Steps:
  1. Look for a way to open Account, Profile, or Settings (often in the header, or a menu, or the last tab).
  2. Tap it.
  3. Look at the screen.
- Desired result: The Account or Profile or Settings screen opens. You see options like Edit Profile, Logout, Notifications, etc. You can go back to the dashboard using the Back button.
- Priority: P1

---

---

## 6. Trades tab — navigation and layout

---

E2E-096 — Trades tab is visible in the bottom bar
- What you need: App open and you are logged in.
- Before you start: You are on the dashboard.
- Steps:
  1. Look at the bottom of the screen.
  2. Find the first tab (usually “Trades”).
- Desired result: You can see the Trades tab. It is visible and not greyed out.
- Priority: P1

---

E2E-097 — Tapping Trades opens the Trades screen
- What you need: App open.
- Before you start: You are on another tab (e.g. News).
- Steps:
  1. Tap the “Trades” tab at the bottom.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The screen shows Trades content (e.g. “Trade Recommendations” or a list). You are not on News or another tab.
- Priority: P1

---

E2E-098 — “Trade Recommendations” heading is visible
- What you need: App open.
- Before you start: You are on the Trades tab.
- Steps:
  1. Make sure Trades is selected.
  2. Look at the top of the content area.
- Desired result: You see a heading like “Trade Recommendations” or similar. The list or empty message is below it.
- Priority: P1

---

E2E-099 — “Trade Alerts” sub-tab is visible
- What you need: App open.
- Before you start: You are on the Trades tab.
- Steps:
  1. Look for a second sub-tab or segment (e.g. “Trade Alerts”).
  2. Check that you can see it.
- Desired result: You see “Trade Alerts” or a similar label. You can tap it to switch from Recommendations to Alerts.
- Priority: P1

---

E2E-100 — Bottom bar stays visible when you are on Trades
- What you need: App open.
- Before you start: You are on the Trades tab.
- Steps:
  1. Scroll down the list a little (if there are items).
  2. Look at the bottom of the screen.
- Desired result: The bottom bar with the five tabs is still visible. You can still tap any tab.
- Priority: P1

---

E2E-101 — Tapping “Trade Alerts” shows alerts content
- What you need: App open.
- Before you start: You are on the Trades tab.
- Steps:
  1. Tap “Trade Alerts” (or the second sub-tab).
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The content changes to show Trade Alerts (or an empty list). You are not still on Recommendations.
- Priority: P1

---

E2E-102 — Tapping “Recommendations” again shows recommendations
- What you need: App open.
- Before you start: You are on Trade Alerts.
- Steps:
  1. Tap the first sub-tab (Recommendations).
  2. Look at the screen.
- Desired result: The screen shows Trade Recommendations again. The list or empty state is visible.
- Priority: P1

---

E2E-103 — Going to another tab and back to Trades works
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Tap the “Trending” or “Market” tab.
  2. Wait 2 seconds.
  3. Tap the “Trades” tab again.
  4. Look at the screen.
- Desired result: Trades screen loads again. You see the same Trades content. The app does not close.
- Priority: P1

---

E2E-104 — Trades screen does not close or freeze
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Stay on the Trades screen.
  2. Wait 5 seconds.
  3. Try scrolling or tapping a tab.
- Desired result: The app stays open. You can scroll and tap. The app does not show “App has stopped”.
- Priority: P1

---

E2E-105 — You can scroll down the Trades list
- What you need: App open.
- Before you start: You are on Trades and there are several items.
- Steps:
  1. Swipe up to scroll down the list.
  2. See if more items appear or you reach the end.
- Desired result: The list scrolls. You see more trades or a message that you have reached the end. Scrolling is smooth.
- Priority: P1

---

E2E-106 — You can scroll back up to the top
- What you need: App open.
- Before you start: You have scrolled down on Trades.
- Steps:
  1. Swipe down (or up repeatedly) to go back to the top of the list.
  2. Look at the screen.
- Desired result: You are back at the top. You see the first items and the “Trade Recommendations” heading.
- Priority: P2

---

E2E-107 — Tapping Trades twice does not break the app
- What you need: App open.
- Before you start: You are on another tab.
- Steps:
  1. Tap the Trades tab two times quickly.
  2. Look at the screen.
- Desired result: You are on the Trades screen. The app does not close or show an error. You see normal Trades content.
- Priority: P2

---

E2E-108 — “How to find best trades” banner (if present)
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Look for a banner or tip that says something like “How to find best trades”.
  2. Note if it is there.
- Desired result: Either you see the banner and it is readable, or there is no such banner. The app does not show an error.
- Priority: P3

---

## 7. Trades tab — filters and search

---

E2E-109 — “All” filter is visible
- What you need: App open.
- Before you start: You are on the Trades tab.
- Steps:
  1. Look for filter chips or buttons (All, Open, Closed, etc.).
  2. Find “All”.
- Desired result: You can see the “All” filter. It is tappable.
- Priority: P1

---

E2E-110 — “Open” filter is visible
- What you need: App open.
- Before you start: You are on the Trades tab.
- Steps:
  1. Look at the filter options.
  2. Find “Open”.
- Desired result: You can see the “Open” filter.
- Priority: P1

---

E2E-111 — “Closed” filter is visible
- What you need: App open.
- Before you start: You are on the Trades tab.
- Steps:
  1. Look at the filter options.
  2. Find “Closed”.
- Desired result: You can see the “Closed” filter.
- Priority: P1

---

E2E-112 — Tapping “All” shows all trades (or keeps list as is)
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Tap the “All” filter.
  2. Look at the list.
- Desired result: The list shows all trades (or stays the same). The filter is selected.
- Priority: P1

---

E2E-113 — Tapping “Open” filters to open trades only
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Tap the “Open” filter.
  2. Wait 2 seconds.
  3. Look at the list.
- Desired result: The list shows only open trades (or “No Trade Found” if none). The list is different from “All” if you had closed trades.
- Priority: P1

---

E2E-114 — Tapping “Closed” filters to closed trades only
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Tap the “Closed” filter.
  2. Wait 2 seconds.
  3. Look at the list.
- Desired result: The list shows only closed trades (or “No Trade Found” if none).
- Priority: P1

---

E2E-115 — Filters icon/button is visible
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Look for a Filters icon (e.g. funnel) or “Filters” button.
  2. Note where it is.
- Desired result: You can see the Filters control. You can tap it.
- Priority: P1

---

E2E-116 — Tapping Filters opens filter options
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Tap the Filters icon or button.
  2. Look at the screen.
- Desired result: A filter menu or sheet opens. You see options to filter the list. You can close it (e.g. tap outside or Back).
- Priority: P1

---

E2E-117 — Search box or icon is visible on Trades
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Look for a search box or search icon on the Trades screen.
  2. Tap it if there is one.
- Desired result: You can see a search box or icon. When you tap it, you can type a search term.
- Priority: P1

---

E2E-118 — Typing a stock name in search filters the list
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Open search on Trades.
  2. Type a stock name (e.g. RELIANCE or INFY).
  3. Confirm or tap Search.
  4. Look at the list.
- Desired result: The list shows only trades that match the search (or “No Trade Found”). The list updates.
- Priority: P1

---

E2E-119 — Clearing search shows the full list again
- What you need: App open.
- Before you start: You have searched on Trades.
- Steps:
  1. Clear the search text (delete all characters).
  2. Look at the list.
- Desired result: The list goes back to showing all trades (or the previous filter). You are not stuck on the search result.
- Priority: P1

---

E2E-120 — When no trades match, “No Trade Found” (or similar) is shown
- What you need: App open.
- Before you start: You are on Trades.
- Steps:
  1. Apply a filter or search that has no results (e.g. search “XYZZZ”).
  2. Look at the screen.
- Desired result: You see a message like “No Trade Found” or “No results”. The app does not show a blank screen or crash.
- Priority: P1

---

E2E-121 — “Relevant” filter (if present) works
- What you need: App open.
- Before you start: You are on Trades and “Relevant” exists.
- Steps:
  1. Tap “Relevant”.
  2. Look at the list.
- Desired result: The list updates. You see relevant trades or an empty state. The app does not crash.
- Priority: P2

---

E2E-122 — “Recent” filter (if present) works
- What you need: App open.
- Before you start: You are on Trades and “Recent” exists.
- Steps:
  1. Tap “Recent”.
  2. Look at the list.
- Desired result: The list updates to show recent trades. The app does not crash.
- Priority: P2

---

E2E-123 — Using Open filter then going to another tab and back
- What you need: App open.
- Before you start: You are on Trades with “Open” selected.
- Steps:
  1. Tap the News tab.
  2. Wait 1 second.
  3. Tap the Trades tab again.
  4. Look at the list.
- Desired result: You are back on Trades. The list may still show Open trades or may reset; either is acceptable. The app does not crash.
- Priority: P2

---

## 8. Trades tab — trade cards and detail screen

E2E-124 — At least one trade card or "No Trade Found" is shown
- What you need: App open
- Before you start: You are on Trades
- Steps:
  1. Look at the main content area.
  2. See if there are cards or a message.
- Desired result: You see either trade cards (with stock name, BUY/SELL, price, etc.) or a clear message like "No Trade Found". The screen is not blank.
- Priority: P1

---

E2E-125 — A BUY trade card shows "BUY" and price (LTP)
- What you need: App open
- Before you start: You are on Trades and there is a BUY trade
- Steps:
  1. Find a card that is a BUY recommendation.
  2. Look at the card.
- Desired result: The card clearly shows "BUY" and a price (LTP or similar). The text is readable.
- Priority: P1

---

E2E-126 — A SELL trade card shows "SELL" and price
- What you need: App open
- Before you start: You are on Trades and there is a SELL trade
- Steps:
  1. Find a card that is a SELL recommendation.
  2. Look at the card.
- Desired result: The card clearly shows "SELL" and a price. The text is readable.
- Priority: P1

---

E2E-127 — Trade card shows advisor name ("By: ...")
- What you need: App open
- Before you start: You are on Trades with at least one card
- Steps:
  1. Look at one trade card.
  2. Find where it says who gave the recommendation.
- Desired result: You see something like "By: [Advisor name]" or similar. The card shows who recommended the trade.
- Priority: P2

---

E2E-128 — Trade card shows risk:reward (R:R) if applicable
- What you need: App open
- Before you start: You are on Trades with at least one card
- Steps:
  1. Look at a trade card.
  2. Look for R:R or risk/reward.
- Desired result: You see R:R or a risk/reward ratio on the card (if the app shows it). If not shown, that is acceptable.
- Priority: P2

---

E2E-129 — Tapping "See Trade Details" opens the detail screen
- What you need: App open
- Before you start: You are on Trades and see "See Trade Details" on a card
- Steps:
  1. Tap "See Trade Details" (or tap the whole card if that opens detail).
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: A new screen opens showing full trade details (Entry, Target, Stop Loss, etc.). You are not still on the list.
- Priority: P1

---

E2E-130 — Tapping the first trade card opens its detail
- What you need: App open
- Before you start: You are on Trades with at least one card
- Steps:
  1. Tap the first trade card.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The trade detail screen opens for that trade. You see details like Entry, Target, Stop Loss.
- Priority: P1

---

E2E-131 — Trade detail shows "Entry" and entry price
- What you need: App open
- Before you start: You have opened a trade detail
- Steps:
  1. Look for "Entry" or "Entry price" on the detail screen.
  2. Check that a value is shown.
- Desired result: You see "Entry:" or similar and a price or value. The information is clear.
- Priority: P1

---

E2E-132 — Trade detail shows "Target 1" (or target price)
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Look for "Target 1" or target price.
  2. Check that a value is shown.
- Desired result: You see "Target 1:" or target and a value. The text is readable.
- Priority: P1

---

E2E-133 — Trade detail shows "Stop Loss"
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Look for "Stop Loss" on the screen.
  2. Check that a value is shown.
- Desired result: You see "Stop Loss:" and a value. The information is clear.
- Priority: P1

---

E2E-134 — "Set alert" button is visible on trade detail
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Look for a "Set alert" button or link.
  2. Check that you can tap it.
- Desired result: You see "Set alert" (or similar). You can tap it. Tapping may open an alert setup or show a message.
- Priority: P1

---

E2E-135 — "Share" button is visible on trade detail
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Look for a "Share" button or icon.
  2. Check that you can tap it.
- Desired result: You see "Share". When you tap it, the phone’s share menu may open so you can share the trade.
- Priority: P2

---

E2E-136 — You can scroll on the trade detail to see all sections
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Swipe up to scroll down the detail screen.
  2. Look for sections like Advisor Information, Sentiment, Timeline.
- Desired result: You can scroll and see more sections (Advisor Information, Sentiment Analysis, Trade Timeline, etc.). All important information is reachable.
- Priority: P1

---

E2E-137 — Back from trade detail returns to the Trades list
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Tap the Back button (phone back or on-screen back).
  2. Look at the screen.
- Desired result: You return to the Trades list. You see the same list you had before. You are not on a blank screen.
- Priority: P1

---

E2E-138 — Opening a second trade card shows that trade’s details
- What you need: App open
- Before you start: You are on the Trades list
- Steps:
  1. Tap the first card. Note the stock or trade.
  2. Tap Back.
  3. Tap the second card.
  4. Look at the detail screen.
- Desired result: The detail screen shows the second trade’s details (different stock/trade from the first). The app did not show the first trade again.
- Priority: P1

---



## 9. Market (Trending) tab

E2E-139 — "Trending" or "Market" tab is visible in the bottom bar
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Look at the bottom bar.
  2. Find the second tab (Trending or Market).
- Desired result: You can see the Trending/Market tab. It is tappable.
- Priority: P1

---

E2E-140 — Tapping Trending opens the Market screen
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the "Trending" (or "Market") tab.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The Market/Trending screen opens. You see content like "Trending Stocks" or "Market" or stock lists.
- Priority: P1

---

E2E-141 — "Trending Stocks" (or similar) is visible
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Look at the top or middle of the content.
  2. Find the section title.
- Desired result: You see "Trending Stocks" or "Market" or a similar heading. The screen is not blank.
- Priority: P1

---

E2E-142 — "Trending Sectors" sub-tab or section is visible
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Look for a sub-tab or section called "Trending Sectors" or "Sectors".
  2. Tap it if you see it.
- Desired result: You see Trending Sectors (or Sectors). When you tap it, the content changes to show sectors.
- Priority: P1

---

E2E-143 — "Watchlist" sub-tab or section is visible
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Look for "Watchlist".
  2. Tap it if you see it.
- Desired result: You see Watchlist. When you tap it, your watchlist or an empty state is shown.
- Priority: P1

---

E2E-144 — Tapping a market stock card opens stock detail
- What you need: App open
- Before you start: You are on the Market tab and there are stock cards
- Steps:
  1. Tap one of the stock cards (e.g. a row or card with a stock name and price).
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: A stock detail screen opens (with Buy/Sell, price, etc.). You are not still on the list.
- Priority: P1

---

E2E-145 — You can scroll on the Market tab
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Swipe up to scroll down.
  2. See if more sections or cards appear.
- Desired result: The screen scrolls. You see more content (e.g. NIFTY 50, Gainers, Losers) or reach the end. The app does not freeze.
- Priority: P1

---

E2E-146 — Bottom bar is still visible when you scroll Market
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Scroll down a bit.
  2. Look at the bottom of the screen.
- Desired result: The bottom bar with the five tabs is still visible. You can tap any tab.
- Priority: P1

---

E2E-147 — Going to News and back to Market works
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap the News tab.
  2. Wait 1 second.
  3. Tap the Market/Trending tab again.
  4. Look at the screen.
- Desired result: The Market screen loads again. You see Market content. The app does not close.
- Priority: P1

---

E2E-148 — "Gainers" or "Top Gainers" section (if present)
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Scroll down if needed.
  2. Look for "Gainers" or "Top Gainers".
- Desired result: You see a Gainers section with stocks or an empty state. The label is clear.
- Priority: P1

---

E2E-149 — "Losers" or "Top Losers" section (if present)
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Scroll down if needed.
  2. Look for "Losers" or "Top Losers".
- Desired result: You see a Losers section. The label is clear.
- Priority: P1

---

E2E-150 — NIFTY 50 / NIFTY BANK (if present)
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Scroll and look for "NIFTY 50" or "NIFTY BANK" or "Indices".
  2. Tap one if you see it.
- Desired result: You see index names. If you tap, you may see index detail or a list. The app does not crash.
- Priority: P2

---

E2E-151 — "Read More" (if present) expands content
- What you need: App open
- Before you start: You are on the Market tab and see "Read More"
- Steps:
  1. Tap "Read More".
  2. Look at the screen.
- Desired result: More content is shown (e.g. disclaimer or extra text). Or a new screen opens. The app does not crash.
- Priority: P2

---

E2E-152 — Disclaimer (if present) is visible when you scroll to bottom
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Scroll to the very bottom of the Market screen.
  2. Look for disclaimer text.
- Desired result: You see disclaimer text or a link (if the app shows it). If not, that is acceptable.
- Priority: P2

---

E2E-153 — Market stock card shows sentiment (if the app shows it)
- What you need: App open
- Before you start: You are on the Market tab with stock cards
- Steps:
  1. Look at one stock card.
  2. Look for "Sentiment" or a sentiment label.
- Desired result: You see sentiment on the card (if the app displays it). If not, that is acceptable.
- Priority: P2

---

E2E-154 — Tapping Market tab twice does not break the app
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the Market tab two times quickly.
  2. Look at the screen.
- Desired result: You are on the Market screen. The app does not close or show an error.
- Priority: P2

---

E2E-155 — Sub-tabs (Stocks, Sectors, Watchlist) switch correctly
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap "Trending Stocks". Note the content.
  2. Tap "Trending Sectors".
  3. Tap "Watchlist".
  4. Tap "Trending Stocks" again.
- Desired result: Each tap shows the correct section. You can switch back and forth. The app does not crash.
- Priority: P1

---

E2E-156 — Market content loads within a few seconds
- What you need: App open
- Before you start: You have just tapped the Market tab
- Steps:
  1. Tap the Market tab.
  2. Wait up to 5 seconds.
  3. Look at the screen.
- Desired result: Within 5 seconds you see Market content (lists, cards, or "No data"). The screen is not stuck on a loading spinner for a long time.
- Priority: P2

---

E2E-157 — Market screen does not close or freeze
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Stay on Market.
  2. Wait 5 seconds.
  3. Tap a card or scroll.
- Desired result: The app stays open. You can interact. The app does not show "App has stopped".
- Priority: P1

---



## 10. News tab

E2E-158 — "News" tab is visible in the bottom bar
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Look at the bottom bar.
  2. Find the third tab (News).
- Desired result: You can see the News tab. It is tappable.
- Priority: P1

---

E2E-159 — Tapping News opens the News screen
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the "News" tab.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The News screen opens. You see news articles or a list (or "Latest" / "Trending" options).
- Priority: P1

---

E2E-160 — "News" or "Latest" heading is visible
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Look at the top of the content.
  2. Find the main heading.
- Desired result: You see "News" or "Latest" or similar. The screen is not blank.
- Priority: P1

---

E2E-161 — Filters button is visible on News
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Look for a Filters icon or "Filters" button.
  2. Note where it is.
- Desired result: You can see the Filters control. You can tap it.
- Priority: P1

---

E2E-162 — Tapping Filters on News opens filter options
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap Filters.
  2. Look at the screen.
- Desired result: A filter menu or sheet opens. You can select categories or dismiss it (e.g. tap Dismiss or Back).
- Priority: P1

---

E2E-163 — News articles or list is visible
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Look at the main area.
  2. See if there are article cards or headlines.
- Desired result: You see at least one article or a list of headlines (or a message like "No news"). The screen is not blank.
- Priority: P1

---

E2E-164 — Tapping a news article opens the article
- What you need: App open
- Before you start: You are on the News tab with articles
- Steps:
  1. Tap one news article or headline.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The full article opens (in the app or in a web view). You can read the content. You can go back to the list with the Back button.
- Priority: P1

---

E2E-165 — You can scroll the News list
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Swipe up to scroll down.
  2. See if more articles appear.
- Desired result: The list scrolls. You see more articles or reach the end. The app does not freeze.
- Priority: P1

---

E2E-166 — Bottom bar is still visible on News when you scroll
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Scroll down.
  2. Look at the bottom.
- Desired result: The bottom bar with the five tabs is still visible.
- Priority: P1

---

E2E-167 — "Latest" and "Trending" (or similar) on News
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Look for "Latest" and "Trending" (or similar) tabs or filters.
  2. Tap each one.
- Desired result: You can switch between Latest and Trending. The list updates. The app does not crash.
- Priority: P1

---

E2E-168 — Back from a news article returns to the News list
- What you need: App open
- Before you start: You have opened a news article
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You are back on the News list. You see the same list you had before.
- Priority: P1

---

E2E-169 — "Entities Impacted" or "Stocks" section (if present)
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Scroll or look for "Entities Impacted" or "Stocks" section.
  2. Tap a card if you see one.
- Desired result: You see the section. Tapping may open a stock or related content. The app does not crash.
- Priority: P2

---

E2E-170 — Dismissing the Filters sheet closes it
- What you need: App open
- Before you start: You have opened Filters on News
- Steps:
  1. Tap "Dismiss" or tap outside the filter sheet or press Back.
  2. Look at the screen.
- Desired result: The filter sheet closes. You are back on the News list.
- Priority: P2

---

E2E-171 — Going to Opinion and back to News works
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap the Opinions tab.
  2. Wait 1 second.
  3. Tap the News tab again.
  4. Look at the screen.
- Desired result: The News screen loads again. You see News content. The app does not close.
- Priority: P1

---

E2E-172 — Tapping News tab twice does not break the app
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the News tab two times quickly.
  2. Look at the screen.
- Desired result: You are on the News screen. The app does not close or show an error.
- Priority: P2

---



## 11. Opinions tab

E2E-173 — "Opinions" tab is visible in the bottom bar
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Look at the bottom bar.
  2. Find the fourth tab (Opinions).
- Desired result: You can see the Opinions tab. It is tappable.
- Priority: P1

---

E2E-174 — Tapping Opinions opens the Opinions screen
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the "Opinions" tab.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The Opinions screen opens. You see opinion articles or a list (or an empty state).
- Priority: P1

---

E2E-175 — "Opinions" heading is visible
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Look at the top of the content.
- Desired result: You see "Opinions" or similar. The screen is not blank.
- Priority: P1

---

E2E-176 — Opinion list or cards are visible (or empty state)
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Look at the main area.
- Desired result: You see opinion items (cards or list) or a message like "No opinions". The screen is not blank.
- Priority: P1

---

E2E-177 — Tapping an opinion item opens the full opinion
- What you need: App open
- Before you start: You are on the Opinions tab with at least one item
- Steps:
  1. Tap one opinion item.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The full opinion or detail opens. You can read it. You can go back with the Back button.
- Priority: P1

---

E2E-178 — You can scroll the Opinions list
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Swipe up to scroll.
  2. See if more items appear.
- Desired result: The list scrolls. You see more opinions or reach the end. The app does not freeze.
- Priority: P1

---

E2E-179 — Bottom bar is still visible on Opinions
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Scroll down.
  2. Look at the bottom.
- Desired result: The bottom bar with the five tabs is still visible.
- Priority: P1

---

E2E-180 — Going to Advisors and back to Opinions works
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Tap the Advisors tab.
  2. Wait 1 second.
  3. Tap the Opinions tab again.
  4. Look at the screen.
- Desired result: The Opinions screen loads again. You see Opinions content. The app does not close.
- Priority: P1

---

E2E-181 — Empty state message when there are no opinions
- What you need: App open
- Before you start: You are on the Opinions tab and there are no items
- Steps:
  1. Look at the screen.
- Desired result: You see a clear message like "No opinions" or "No content yet". The screen is not blank.
- Priority: P2

---



## 12. Advisors tab

E2E-182 — "Advisors" tab is visible in the bottom bar
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Look at the bottom bar.
  2. Find the fifth tab (Advisors).
- Desired result: You can see the Advisors tab. It is tappable.
- Priority: P1

---

E2E-183 — Tapping Advisors opens the Advisors screen
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the "Advisors" tab.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The Advisors screen opens. You see a list of advisors or cards (or an empty state).
- Priority: P1

---

E2E-184 — "Advisors" heading is visible
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Look at the top of the content.
- Desired result: You see "Advisors" or similar. The screen is not blank.
- Priority: P1

---

E2E-185 — Advisor list or cards are visible (or empty state)
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Look at the main area.
- Desired result: You see advisor cards or a list (or "No advisors"). The screen is not blank.
- Priority: P1

---

E2E-186 — Tapping an advisor card opens advisor profile
- What you need: App open
- Before you start: You are on the Advisors tab with at least one advisor
- Steps:
  1. Tap one advisor card.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The advisor’s profile or detail screen opens. You see information about that advisor. You can go back with the Back button.
- Priority: P1

---

E2E-187 — You can scroll the Advisors list
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Swipe up to scroll.
  2. See if more advisors appear.
- Desired result: The list scrolls. You see more advisors or reach the end. The app does not freeze.
- Priority: P1

---

E2E-188 — Bottom bar is still visible on Advisors
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Scroll down.
  2. Look at the bottom.
- Desired result: The bottom bar with the five tabs is still visible.
- Priority: P1

---

E2E-189 — Going to Trades and back to Advisors works
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Tap the Trades tab.
  2. Wait 1 second.
  3. Tap the Advisors tab again.
  4. Look at the screen.
- Desired result: The Advisors screen loads again. You see Advisors content. The app does not close.
- Priority: P1

---

E2E-190 — Empty state when there are no advisors
- What you need: App open
- Before you start: You are on the Advisors tab and there are no items
- Steps:
  1. Look at the screen.
- Desired result: You see a clear message like "No advisors" or "No content yet". The screen is not blank.
- Priority: P2

---



## 13. Notifications


E2E-192 — Tapping Notifications opens the Notifications screen
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap the Notifications icon.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The Notifications screen opens. You see "Notifications" at the top and either a list of notifications or "No notifications".
- Priority: P1

---

E2E-193 — "Notifications" heading is visible
- What you need: App open
- Before you start: You have opened Notifications
- Steps:
  1. Look at the top of the screen.
- Desired result: You see "Notifications" or similar. The screen is not blank.
- Priority: P1

---

E2E-194 — Notifications list or "No notifications" is shown
- What you need: App open
- Before you start: You are on the Notifications screen
- Steps:
  1. Look at the main area.
- Desired result: You see either a list of notification items or a message like "No notifications" or "You're all caught up".
- Priority: P1

---

E2E-195 — "Mark all as read" works (if you have notifications)
- What you need: App open
- Before you start: You are on Notifications and there are unread items
- Steps:
  1. Find "Mark all as read" (if shown).
  2. Tap it.
  3. Look at the list.
- Desired result: The notifications are marked as read (e.g. style changes or a message appears). The app does not crash.
- Priority: P2

---

E2E-196 — Tapping a notification opens the related screen
- What you need: App open
- Before you start: You are on Notifications with at least one item
- Steps:
  1. Tap one notification.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The app opens the related content (e.g. a trade, news, or advisor). You are not stuck on the Notifications screen.
- Priority: P1

---

E2E-197 — Back from Notifications returns to the previous tab
- What you need: App open
- Before you start: You are on the Notifications screen
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the tab you were on before (e.g. Trades or News). You are not on a blank screen.
- Priority: P1

---

E2E-198 — "Get notified" or similar CTA (if present)
- What you need: App open
- Before you start: You are on the Notifications screen
- Steps:
  1. Look for "Get notified" or "Get instant Budget Picks alerts" or similar.
  2. Tap it if you see it.
- Desired result: You see the option. Tapping may open a settings or subscription screen. The app does not crash.
- Priority: P2 / P3

---

E2E-199 — Search icon is visible and tappable
- What you need: App open
- Before you start: You are on the dashboard (any tab)
- Steps:
  1. Look at the top of the screen.
  2. Find the Search icon (magnifying glass) or "Search" button.
  3. Tap it.
- Desired result: The Search icon is visible. When you tap it, the search screen opens or the search box is focused.
- Priority: P1

---

E2E-200 — Search box accepts text
- What you need: App open
- Before you start: You have opened Search
- Steps:
  1. Tap the search box (if not already focused).
  2. Type a stock name (e.g. RELIANCE or INFY).
  3. Look at the box.
- Desired result: The text you type appears in the search box. The keyboard is open. You can type more or delete.
- Priority: P1

---

E2E-201 — Search shows results (or "No results")
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type a stock name or keyword (e.g. RELIANCE).
  2. Tap Search or wait for results.
  3. Look at the screen.
- Desired result: You see a list of results (stocks or trades) or a message like "No results found". The screen updates. The app does not close.
- Priority: P1

---

E2E-202 — Tapping a search result opens the correct screen
- What you need: App open
- Before you start: You have search results on screen
- Steps:
  1. Tap one result (e.g. a stock name).
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The app opens the detail for that result (e.g. stock detail or trade). You are not still on the search screen.
- Priority: P1

---



## 14. Search

E2E-203 — Clearing the search box clears results
- What you need: App open
- Before you start: You have typed a search and see results
- Steps:
  1. Delete all text in the search box (clear it).
  2. Look at the screen.
- Desired result: The results are cleared or the screen shows a placeholder like "Search for stocks". You can type a new search.
- Priority: P1

---

E2E-204 — Back from Search returns to the previous tab
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the tab you were on before (e.g. Trades). You are not on a blank screen.
- Priority: P1

---

E2E-205 — Search with no results shows a clear message
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type something that will not match (e.g. XYZZZ123).
  2. Tap Search or wait.
  3. Look at the screen.
- Desired result: You see a message like "No results" or "No matches". The app does not show a blank screen or crash.
- Priority: P1

---

E2E-206 — Search from different tabs works
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap the Search icon.
  2. Type a stock name.
  3. See if results appear.
- Desired result: Search works. You get results or "No results". The app does not crash. You can go back to the tab.
- Priority: P2

---

E2E-207 — Keyboard can be closed on Search screen
- What you need: App open
- Before you start: You are on Search and the keyboard is open
- Steps:
  1. Tap outside the search box or press the phone’s Back button.
  2. Look at the screen.
- Desired result: The keyboard closes. The search screen is still visible. You can tap the search box again to type.
- Priority: P2

---

E2E-208 — You can open the Account (or Profile) screen
- What you need: App open, logged in
- Before you start: You are on the dashboard
- Steps:
  1. Find how to open Account or Profile (e.g. icon in header, or last tab, or menu).
  2. Tap it.
  3. Look at the screen.
- Desired result: The Account (or Profile/Settings) screen opens. You see options like Personal Information, Edit Profile, Logout.
- Priority: P1

---

E2E-209 — "Account" (or "Profile") heading is visible
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Look at the top of the screen.
- Desired result: You see "Account" or "Profile" as the main heading. The screen is not blank.
- Priority: P1

---

E2E-210 — "Personal Information" section is visible
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Look for "Personal Information" or similar.
  2. See what is under it.
- Desired result: You see a section for personal info (name, email, etc.). The labels are clear.
- Priority: P1

---

E2E-211 — "Edit Profile" is visible and tappable
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Find "Edit Profile" (or "Edit profile").
  2. Tap it.
  3. Look at the screen.
- Desired result: You see "Edit Profile". When you tap it, the edit profile screen opens (where you can change name, email, etc.).
- Priority: P1

---

E2E-212 — "Logout" is visible
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Scroll if needed.
  2. Find "Logout" (or "Sign out").
- Desired result: You see a Logout option. It is clear and tappable.
- Priority: P1

---

E2E-213 — Tapping Logout logs you out
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Tap "Logout".
  2. If a confirmation appears, tap "Yes" or "Logout".
  3. Wait 2 seconds.
  4. Look at the screen.
- Desired result: You are logged out. The app shows the login screen (phone number and Get OTP). You cannot see the dashboard until you log in again.
- Priority: P1

---



## 15. Account and settings

E2E-214 — Back from Account returns to the app
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the previous screen (e.g. dashboard or the tab you were on). You are still logged in.
- Priority: P1

---

E2E-215 — After logout you cannot open protected screens
- What you need: App open
- Before you start: You have just logged out
- Steps:
  1. Try to go back (e.g. press Back repeatedly or tap the app icon again).
  2. Look at the screen.
- Desired result: You stay on the login screen (or the app opens to the login screen). You do not see the dashboard or your data without logging in again.
- Priority: P1

---

E2E-216 — Logging in again after logout works
- What you need: App open
- Before you start: You have just logged out
- Steps:
  1. Enter your phone number.
  2. Tap Get OTP.
  3. Enter the OTP.
  4. Tap Submit.
  5. Look at the screen.
- Desired result: You are logged in again. You see the dashboard and can use all tabs. The app works normally.
- Priority: P1

---

E2E-217 — "Delete Account" (if present) is visible or in menu
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Scroll to the bottom.
  2. Look for "Delete Account" or similar.
- Desired result: You see Delete Account (if the app has it) or you do not see it. If you see it, it is clear that it is a serious action.
- Priority: P2

---

E2E-218 — Notifications / Privacy / Help (if present)
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Look for "Notifications", "Privacy", "Help & Support", or "About".
  2. Tap one if you see it.
- Desired result: You see these options. Tapping opens the right screen or menu. The app does not crash.
- Priority: P2

---

E2E-219 — Stock detail screen has a clear title
- What you need: App open
- Before you start: You have opened a stock (from Market, Trades, or Search)
- Steps:
  1. Look at the top of the stock detail screen.
- Desired result: You see a title like the stock name or "Details" or "Analysis". The screen is not blank.
- Priority: P1

---

E2E-220 — "Buy" button is visible on stock detail
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Look for a "Buy" button.
  2. Check that it is tappable.
- Desired result: You see a "Buy" button. It is clear and you can tap it.
- Priority: P1

---

E2E-221 — "Sell" button is visible on stock detail
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Look for a "Sell" button.
  2. Check that it is tappable.
- Desired result: You see a "Sell" button. It is clear and you can tap it.
- Priority: P1

---

E2E-222 — Tapping Buy opens buy flow (or message)
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Tap the "Buy" button.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: Either a buy screen or order flow opens, or a message like "Redirecting to broker" or "Login to trade" appears. The app does not close.
- Priority: P1

---

E2E-223 — Tapping Sell opens sell flow (or message)
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Tap the "Sell" button.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: Either a sell screen or order flow opens, or a message appears. The app does not close.
- Priority: P1

---

E2E-224 — Back from stock detail returns to the previous screen
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the list you came from (e.g. Market list or Search results). You are not on a blank screen.
- Priority: P1

---

E2E-225 — You can scroll on the stock detail screen
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Swipe up to scroll down.
  2. See if more information appears.
- Desired result: The screen scrolls. You can see more sections (chart, stats, etc.). The app does not freeze.
- Priority: P2

---

E2E-226 — Opening a stock from Market and from Search shows consistent detail
- What you need: App open
- Before you start: You know a stock name (e.g. RELIANCE)
- Steps:
  1. Open that stock from the Market tab. Note the screen.
  2. Go back.
  3. Search for the same stock and open it from Search.
  4. Compare.
- Desired result: Both times you see the same stock’s detail (same name, Buy/Sell). The app does not show wrong data.
- Priority: P2

---

E2E-227 — Full flow: Install → Open → Onboarding → Login → Dashboard
- What you need: Fresh install, test phone & OTP
- Before you start: App not installed
- Steps:
  1. Install the app.
  2. Open it.
  3. Choose English, tap Get Started, tap Proceed.
  4. Enter phone number, tap Get OTP.
  5. Enter OTP, tap Submit.
  6. Complete profile if shown (name, email, Submit).
  7. Tap Get Started if you see Account Created.
  8. Look at the screen.
- Desired result: You reach the dashboard with the five tabs. You can tap Trades, Market, News, Opinions, Advisors. The app did not close at any step.
- Priority: P1

---



## 16. Stock detail (Buy / Sell)

E2E-228 — Full flow: All five tabs open correctly
- What you need: App open, logged in
- Before you start: You are on the dashboard
- Steps:
  1. Tap Trades. Wait.
  2. Tap Trending/Market. Wait.
  3. Tap News. Wait.
  4. Tap Opinions. Wait.
  5. Tap Advisors. Wait.
- Desired result: Each tab opens and shows its content (or empty state). No tab shows a blank screen or crash.
- Priority: P1

---

E2E-229 — Full flow: Open one trade detail from Trades
- What you need: App open
- Before you start: You are on the Trades tab with at least one card
- Steps:
  1. Tap the first trade card (or "See Trade Details").
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The trade detail screen opens. You see Entry, Target, Stop Loss or similar. You can tap Back to return.
- Priority: P1

---

E2E-230 — Full flow: Open one stock from Market
- What you need: App open
- Before you start: You are on the Market tab with stock cards
- Steps:
  1. Tap one stock card.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The stock detail screen opens. You see Buy and Sell. You can tap Back to return.
- Priority: P1

---

E2E-231 — Full flow: Open one news article from News
- What you need: App open
- Before you start: You are on the News tab with articles
- Steps:
  1. Tap one article.
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The article opens. You can read it. You can tap Back to return to the list.
- Priority: P1

---

E2E-232 — Full flow: Search and open a result
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Search.
  2. Type a stock name (e.g. RELIANCE).
  3. Tap a result.
  4. Look at the screen.
- Desired result: The search result opens (stock or trade detail). You can go back to search or the tab.
- Priority: P1

---

E2E-233 — Full flow: Open Notifications and go back
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap the Notifications icon.
  2. Look at the screen.
  3. Tap Back.
- Desired result: Notifications screen opens. When you tap Back, you return to the tab you were on.
- Priority: P1

---

E2E-234 — Full flow: Account → Logout → Login again
- What you need: App open
- Before you start: You are logged in
- Steps:
  1. Open Account (or Profile).
  2. Tap Logout. Confirm if asked.
  3. You should see the login screen.
  4. Enter phone, Get OTP, enter OTP, Submit.
  5. Look at the screen.
- Desired result: After logout you see the login screen. After logging in again you see the dashboard. The app works normally.
- Priority: P1

---

E2E-235 — Dashboard stays open for 2 minutes without closing
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Stay on the dashboard. Do not tap anything.
  2. Wait 2 minutes.
  3. Tap a tab or scroll.
- Desired result: The app is still open. You can tap and scroll. The app did not close or freeze.
- Priority: P1

---

E2E-236 — Wrong OTP: error message and stay on OTP screen
- What you need: App open
- Before you start: You are on the OTP screen
- Steps:
  1. Enter a wrong 6-digit OTP (e.g. 000000).
  2. Tap Submit.
  3. Look at the screen.
- Desired result: You see an error message like "Invalid OTP" or "Wrong code". You stay on the OTP screen. You can try again with the correct OTP. The app does not close.
- Priority: P1

---

E2E-237 — No internet when tapping Get OTP
- What you need: Phone with internet off
- Before you start: You are on the login screen
- Steps:
  1. Turn off Wi‑Fi and mobile data (or use airplane mode).
  2. Enter a valid 10-digit phone number.
  3. Tap Get OTP.
  4. Wait 10 seconds.
  5. Look at the screen.
- Desired result: You see an error like "No internet" or "Check your connection". You stay on the login screen. When you turn internet back on, you can try again. The app does not close.
- Priority: P1

---

E2E-238 — No internet when tapping Submit OTP
- What you need: Phone with internet off
- Before you start: You are on the OTP screen with OTP entered
- Steps:
  1. Enter the correct OTP.
  2. Turn off Wi‑Fi and mobile data.
  3. Tap Submit.
  4. Wait 10 seconds.
  5. Look at the screen.
- Desired result: You see an error like "No internet" or "Could not verify". You stay on the OTP screen. The app does not close.
- Priority: P1

---



## 17. Full flow and critical path (smoke)

E2E-239 — Invalid email on profile: error message
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Enter a valid name.
  2. Enter an invalid email (e.g. "notanemail" or "test@").
  3. Tap Submit.
  4. Look at the screen.
- Desired result: You see an error like "Enter valid email". You stay on the profile screen. You can correct the email and try again. The app does not close.
- Priority: P1

---

E2E-240 — Empty name on profile: error message
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Leave the name box empty.
  2. Enter an email.
  3. Tap Submit.
  4. Look at the screen.
- Desired result: You see an error like "Please enter name". You stay on the profile screen. The app does not go to the next screen.
- Priority: P1

---

E2E-241 — Tapping a tab many times quickly does not break the app
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Trades, then Market, then News quickly (5–10 taps in a row).
  2. Wait 2 seconds.
  3. Look at the screen and tap a tab again.
- Desired result: The app is still working. You are on one of the tabs and can use the app normally. The app does not close or show "App has stopped".
- Priority: P2

---

E2E-242 — Scrolling on an empty Trades list does not crash
- What you need: App open
- Before you start: You are on Trades with no trades (filter or search so list is empty)
- Steps:
  1. When you see "No Trade Found" or empty list, swipe up to scroll.
  2. Look at the screen.
- Desired result: The app does not close. You may see the empty message still or the screen may not scroll (both are fine). No "App has stopped".
- Priority: P2

---

E2E-243 — App opens after you clear app data
- What you need: App installed, had been used before
- Before you start: You have cleared the app’s data (Settings → Apps → Saras → Clear data)
- Steps:
  1. Open the app.
  2. Wait for the first screen.
  3. Look at the screen.
- Desired result: The app opens. You see either the onboarding (language) screen or the login screen. You do not see the dashboard (because you are logged out). The app does not crash.
- Priority: P2

---

E2E-244 — Rotate phone on login screen: screen still usable
- What you need: App open
- Before you start: You are on the login screen (phone number box visible)
- Steps:
  1. Rotate the phone from portrait to landscape.
  2. Wait 2 seconds.
  3. Look at the screen. Try to tap the phone box and Get OTP.
  4. Rotate back to portrait.
- Desired result: The screen rotates. You can still see the phone number box and Get OTP button. You can type and tap. When you rotate back, the screen looks correct.
- Priority: P2

---



## 18. Error handling and edge cases (manual)

E2E-245 — Rotate phone on trade detail: screen still usable
- What you need: App open
- Before you start: You have opened a trade detail screen
- Steps:
  1. Rotate the phone to landscape.
  2. Wait 2 seconds.
  3. Look at the screen. Try scrolling.
  4. Rotate back to portrait.
- Desired result: The screen rotates. Content is still visible and you can scroll. When you rotate back, the screen looks correct. The app does not close.
- Priority: P2

---


E2E-247 — After logout you cannot open dashboard without logging in
- What you need: App open
- Before you start: You have just logged out
- Steps:
  1. Try to open the app again or press Back.
  2. Look at the screen.
- Desired result: You see the login screen. You cannot see the dashboard or your data until you log in again.
- Priority: P1

---

E2E-248 — Re-login after logout works and shows dashboard
- What you need: App open
- Before you start: You have just logged out
- Steps:
  1. Enter phone number.
  2. Tap Get OTP.
  3. Enter OTP.
  4. Tap Submit.
  5. Look at the screen.
- Desired result: You are logged in again. You see the dashboard and can use all tabs. The app works normally.
- Priority: P1

---

E2E-249 — Stock detail screen shows title or header
- What you need: App open
- Before you start: You have opened a stock from Market, Trades, or Search
- Steps:
  1. Look at the top of the stock detail screen.
- Desired result: You see a title (stock name, "Details", or "Analysis"). The screen is not blank.
- Priority: P1

---

E2E-250 — Buy button visible on stock detail
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Look for the "Buy" button.
- Desired result: You see a clear "Buy" button. You can tap it.
- Priority: P1

---

E2E-251 — Sell button visible on stock detail
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Look for the "Sell" button.
- Desired result: You see a clear "Sell" button. You can tap it.
- Priority: P1

---





## 19. Account and stock detail — extended

E2E-254 — Back from stock detail returns to the list you came from
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the Market list, Trades list, or Search results. You are not on a blank screen.
- Priority: P1

---

E2E-255 — You can scroll on stock detail to see all sections
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Swipe up to scroll down.
  2. See if more info (chart, stats) appears.
- Desired result: The screen scrolls. You can see all sections. The app does not freeze.
- Priority: P2

---

E2E-256 — Opening a stock from different places does not crash
- What you need: App open
- Before you start: You can open stocks from Market and Search
- Steps:
  1. Open a stock from Market.
  2. Go back.
  3. Open a stock from Search.
  4. Look at the screen each time.
- Desired result: Each time the stock detail opens correctly. The app does not close or show an error.
- Priority: P1

---

E2E-257 — All 5 tabs open when you tap in order: Trades → Market → News → Opinions → Advisors
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Trades. Wait.
  2. Tap Market. Wait.
  3. Tap News. Wait.
  4. Tap Opinions. Wait.
  5. Tap Advisors. Wait.
- Desired result: Each tab opens and shows its content. No tab shows a blank screen or crash.
- Priority: P1

---

E2E-258 — All 5 tabs open when you tap in reverse order: Advisors → Opinions → News → Market → Trades
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Tap Opinions. Wait.
  2. Tap News. Wait.
  3. Tap Market. Wait.
  4. Tap Trades. Wait.
- Desired result: Each tab opens and shows its content. The app does not close.
- Priority: P1

---

E2E-259 — Tapping tabs very quickly does not crash the app
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Trades, then Market, then News quickly (within 1–2 seconds).
  2. Wait 2 seconds.
  3. Look at the screen.
- Desired result: The app is on one of the tabs and works normally. The app does not close or show "App has stopped".
- Priority: P2

---

E2E-260 — When you leave Trades with a filter and come back, list is correct
- What you need: App open
- Before you start: You are on the Trades tab with "Open" filter selected
- Steps:
  1. Tap the News tab.
  2. Wait 1 second.
  3. Tap the Trades tab again.
  4. Look at the list.
- Desired result: You are back on Trades. The list shows Open trades or all trades. The app does not crash.
- Priority: P2

---

E2E-261 — Open trade detail, go back, go to Market, go back: navigation is correct
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Tap a trade card to open detail.
  2. Tap Back.
  3. Tap the Market tab.
  4. Tap Back (or Trades).
  5. Look at the screen.
- Desired result: You return to the correct screen each time. You are not stuck on a blank screen.
- Priority: P2

---

E2E-262 — Phone Back button on each tab: behaviour is consistent
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Press the phone’s Back button. Note what happens.
  2. Open the app again.
  3. Repeat on Market tab.
  4. Repeat on News tab.
- Desired result: Either the app goes back to the previous screen or exits. The behaviour is consistent. The app does not crash.
- Priority: P2

---

E2E-263 — Sending app to background and opening again keeps you on the same tab
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Press Home (app goes to background).
  2. Wait 5 seconds.
  3. Open the app from recent apps.
  4. Look at the screen.
- Desired result: You are still on the Trades tab. You do not see the login screen. The app did not restart.
- Priority: P1

---

E2E-264 — Rotating the phone on each tab keeps the screen usable
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Rotate the phone to landscape. Wait 2 sec.
  2. Rotate back to portrait.
  3. Repeat on Market, News, Opinions, Advisors.
- Desired result: On each tab, the screen rotates and stays usable. No important content is cut off. The app does not close.
- Priority: P2

---

E2E-265 — Invalid phone number shows an error
- What you need: App open
- Before you start: You are on the login screen
- Steps:
  1. Enter an invalid phone (e.g. 123 or 12345678901).
  2. Tap Get OTP.
  3. Look at the screen.
- Desired result: You see an error like "Enter valid phone number". You stay on the login screen. The app does not close.
- Priority: P1

---

E2E-266 — Wrong OTP shows error and does not log you in
- What you need: App open
- Before you start: You are on the OTP screen
- Steps:
  1. Enter a wrong 6-digit OTP.
  2. Tap Submit.
  3. Look at the screen.
- Desired result: You see an error like "Invalid OTP". You stay on the OTP screen. You are not logged in.
- Priority: P1

---



## 20. Tab order and navigation

E2E-267 — Expired OTP shows error or option to resend
- What you need: App open
- Before you start: You are on the OTP screen with an old/expired OTP
- Steps:
  1. Enter the expired OTP.
  2. Tap Submit.
  3. Look at the screen.
- Desired result: You see an error or a message to resend OTP. You stay on the OTP screen. The app does not close.
- Priority: P2

---

E2E-268 — Typing special characters in the phone box is handled
- What you need: App open
- Before you start: You are on the login screen
- Steps:
  1. Try to type letters or symbols (e.g. @ #) in the phone box.
  2. Look at what appears.
  3. Tap Get OTP if you can.
- Desired result: Either only numbers appear, or you see a validation error. The app does not crash.
- Priority: P2

---

E2E-269 — Typing a SQL-like string in the phone box does not crash the app
- What you need: App open
- Before you start: You are on the login screen
- Steps:
  1. Type something like '; DROP-- in the phone box (if the box allows text).
  2. Tap Get OTP.
  3. Look at the screen.
- Desired result: The app shows an error or ignores the input. The app does not close. You can enter a valid number and try again.
- Priority: P1

---

E2E-270 — Typing script-like text in the name box (profile) is handled
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. In the name box, type &lt;script&gt; or similar.
  2. Tap Submit.
  3. Look at the screen.
- Desired result: The app either rejects it or saves it as plain text (no code runs). The app does not crash.
- Priority: P2

---

E2E-271 — Very long name (e.g. 500 characters) is handled
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Paste or type a very long name (100+ characters).
  2. Tap Submit.
  3. Look at the screen.
- Desired result: The app either accepts (maybe with a limit) or shows "Name too long". The app does not close.
- Priority: P2

---

E2E-272 — Invalid email on profile shows validation error
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Enter a valid name.
  2. Enter invalid email (e.g. "abc" or "a@").
  3. Tap Submit.
  4. Look at the screen.
- Desired result: You see an error like "Enter valid email". You stay on the profile screen. The app does not close.
- Priority: P1

---



## 21. Error handling — login and input

E2E-273 — Leaving all required profile fields empty shows errors
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Leave name and email empty (if both required).
  2. Tap Submit.
  3. Look at the screen.
- Desired result: You see validation errors (e.g. "Please enter name", "Please enter email"). You stay on the profile screen.
- Priority: P1

---

E2E-274 — Very slow or no network during login shows a message
- What you need: App open, slow or no network
- Before you start: You are on the login screen
- Steps:
  1. Enter a valid phone number.
  2. Tap Get OTP.
  3. Wait 15–30 seconds.
  4. Look at the screen.
- Desired result: You see an error like "Request timed out" or "No internet". You stay on the login screen. The app does not close.
- Priority: P2

---

E2E-275 — Server error when getting OTP shows a message
- What you need: App open
- Before you start: You are on the login screen (server may be down or return error)
- Steps:
  1. Enter a valid phone number.
  2. Tap Get OTP.
  3. Wait.
  4. Look at the screen.
- Desired result: You see an error message like "Something went wrong" or "Try again later". You stay on the login screen. The app does not close.
- Priority: P2

---

E2E-276 — Server error when submitting OTP shows a message
- What you need: App open
- Before you start: You are on the OTP screen (server may return error)
- Steps:
  1. Enter the OTP.
  2. Tap Submit.
  3. Wait.
  4. Look at the screen.
- Desired result: You see an error message. You stay on the OTP screen. You can try again. The app does not close.
- Priority: P2

---

E2E-277 — Scrolling on an empty list does not crash
- What you need: App open
- Before you start: You are on Trades with no results (use filter or search so list is empty)
- Steps:
  1. When you see "No Trade Found", swipe up to scroll.
  2. Look at the screen.
- Desired result: The app does not close. You may see the empty message still. No "App has stopped".
- Priority: P2

---

E2E-278 — Double or triple tap on Submit does not cause double action
- What you need: App open
- Before you start: You are on the OTP screen with OTP entered
- Steps:
  1. Tap "Submit" two or three times quickly.
  2. Look at the screen.
- Desired result: The app processes login once. You do not see two profile screens or two dashboards. The app does not close.
- Priority: P2

---

E2E-279 — Opening the same trade card twice quickly opens correct detail
- What you need: App open
- Before you start: You are on the Trades tab with at least one card
- Steps:
  1. Tap the first card. Wait for detail.
  2. Tap Back.
  3. Tap the first card again quickly.
  4. Look at the screen.
- Desired result: The detail screen opens correctly for that trade. The app does not show wrong data or close.
- Priority: P2

---

E2E-280 — App responds when phone has low memory
- What you need: App open
- Before you start: Phone has many apps open or low free memory
- Steps:
  1. Open the app.
  2. Use a few tabs and open a detail.
  3. Look at the screen.
- Desired result: The app either works normally or shows a message like "Low memory". The app does not close without a message.
- Priority: P2

---



## 22. Error handling — UI and behaviour

E2E-281 — Turning off internet while a tab is loading shows error or cached content
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Turn off Wi‑Fi and mobile data.
  2. Tap the Market or News tab.
  3. Wait 10 seconds.
  4. Look at the screen.
- Desired result: You see either cached content, a "No internet" message, or an error. The app does not close.
- Priority: P2

---

E2E-282 — Clearing app data and opening app shows login or onboarding
- What you need: App open
- Before you start: You have cleared the app’s data (Settings → Apps → Saras → Clear data)
- Steps:
  1. Open the app.
  2. Wait for the first screen.
  3. Look at the screen.
- Desired result: You see the onboarding (language) screen or the login screen. You do not see the dashboard. The app does not crash.
- Priority: P2

---

E2E-283 — Opening the app with an invalid link (if your team tests deep links)
- What you need: —
- Before you start: Your team has an invalid app link
- Steps:
  1. Open the invalid link (e.g. from a note or browser).
  2. See what happens.
- Desired result: The app either opens to the normal first screen or shows an error. The app does not crash.
- Priority: P3

---

E2E-284 — Corrupted or missing app data: app opens to login or onboarding
- What you need: —
- Before you start: App data was cleared or reset
- Steps:
  1. Open the app.
  2. Look at the first screen.
- Desired result: You see the login screen or onboarding. The app does not show a blank screen or crash.
- Priority: P2

---

E2E-285 — App opens within 10 seconds (cold start)
- What you need: App installed
- Before you start: App is closed (swipe away from recent apps)
- Steps:
  1. Tap the app icon.
  2. Note the time.
  3. Wait until you see the first screen where you can tap something.
  4. Check if it was 10 seconds or less.
- Desired result: The first usable screen appears within 10 seconds. The app does not stay on a blank or loading screen for more than 10 seconds.
- Priority: P2

---

E2E-286 — Switching to another tab shows content within a few seconds
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap the Market tab.
  2. Note the time.
  3. Wait until you see Market content (or empty state).
  4. Check if it was about 3 seconds or less.
- Desired result: The tab content appears within a few seconds. The screen is not stuck on a loading spinner for a long time.
- Priority: P2

---

E2E-287 — Scrolling a long list on Trades is smooth
- What you need: App open
- Before you start: You are on the Trades tab with many items
- Steps:
  1. Swipe up quickly to scroll to the bottom of the list.
  2. Feel if the scroll is smooth or frozen.
- Desired result: The list scrolls smoothly. The app does not freeze or show "App not responding".
- Priority: P2

---



## 23. Performance and stability

E2E-288 — Switching tabs 10 times does not make the app slow or close
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Trades, then Market, then News, then Opinions, then Advisors.
  2. Repeat once (10 tab taps total).
  3. Tap each tab again and use the app.
- Desired result: The app still responds normally. You can open details and scroll. The app does not close or become very slow.
- Priority: P3

---

E2E-289 — App stays open and responsive after 5 minutes on the dashboard
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Do not tap anything.
  2. Wait 5 minutes.
  3. Tap a tab and scroll.
- Desired result: The app is still open. You can tap and scroll. The app did not close or freeze.
- Priority: P2

---

E2E-290 — Taking a screenshot (phone button) while the app is open works
- What you need: App open
- Before you start: You are on any screen
- Steps:
  1. Press the phone’s screenshot buttons (e.g. Power + Volume Down).
  2. Check if a screenshot was saved.
- Desired result: A screenshot is saved. The app stays on the same screen. The app does not close.
- Priority: P3

---

E2E-291 — Denying a permission (e.g. notifications) does not crash the app
- What you need: App open
- Before you start: The app may ask for a permission (e.g. notifications)
- Steps:
  1. When the app asks for permission, tap "Deny" or "Don’t allow".
  2. Look at the screen.
- Desired result: The app continues. You may see a message that the feature needs permission. The app does not close.
- Priority: P2

---

E2E-292 — After denying permission, granting it later in Settings works
- What you need: App open
- Before you start: You had denied a permission earlier
- Steps:
  1. Open phone Settings → Apps → Saras → Permissions.
  2. Turn on the permission (e.g. Notifications).
  3. Open the app again.
  4. Use the feature that needed the permission.
- Desired result: The app can use the feature now, or it asks again. The app does not close.
- Priority: P2

---

E2E-293 — OTP is not shown in full on screen (e.g. masked or dots)
- What you need: App open
- Before you start: You are on the OTP screen
- Steps:
  1. Enter the OTP.
  2. Look at how it is shown (numbers vs dots).
- Desired result: The OTP is either shown as dots or only partially visible, so someone looking over your shoulder cannot easily read it.
- Priority: P2

---

E2E-294 — Logout clears your session; you must log in again to see data
- What you need: App open
- Before you start: You are logged in
- Steps:
  1. Open Account.
  2. Tap Logout. Confirm.
  3. Try to open the app or go back.
  4. Look at the screen.
- Desired result: You see the login screen. You cannot see the dashboard or your trades without logging in again.
- Priority: P1

---



## 24. Security and data

E2E-295 — After logout, old session cannot be used to see your data
- What you need: App open
- Before you start: You have logged out
- Steps:
  1. Do not log in again.
  2. Open the app from the icon or recent apps.
  3. Look at the screen.
- Desired result: You see the login screen. You do not see your previous data or dashboard.
- Priority: P1

---

E2E-296 — App does not show internal file paths or technical errors to the user
- What you need: App open
- Before you start: You are using the app normally
- Steps:
  1. Use login, tabs, and a few details.
  2. Look at all screens for any text like /data/ or long error codes.
- Desired result: You do not see internal paths (e.g. /data/...) or raw error codes on the screen. Messages are user-friendly.
- Priority: P3

---

E2E-297 — Sensitive data is not visible in recent-apps preview (if testable)
- What you need: App open
- Before you start: You are on the Account or login screen
- Steps:
  1. Press the recent-apps button.
  2. Look at the app’s preview window.
- Desired result: The preview does not clearly show your phone number, OTP, or password. Or the app blurs the screen.
- Priority: P2

---

E2E-298 — App uses secure connection (HTTPS) for login (if you can check)
- What you need: —
- Before you start: Your team can check network (e.g. proxy or server logs)
- Steps:
  1. Log in (phone + OTP).
  2. Check with your team if the login request used HTTPS.
- Desired result: Login and sensitive data are sent over HTTPS, not plain HTTP.
- Priority: P2

---

E2E-299 — If the app crashes, crash report does not contain OTP or password
- What you need: —
- Before you start: (Only if your team can trigger and inspect crash reports)
- Steps:
  1. Follow your team’s steps to capture a crash report.
  2. Check the report for OTP or password text.
- Desired result: The crash report does not contain your OTP or password in plain text.
- Priority: P2

---

E2E-300 — App does not show other users’ data after login
- What you need: App open
- Before you start: You are logged in with your account
- Steps:
  1. Open Trades, Market, News, Account.
  2. Look at the data shown (trades, profile).
- Desired result: You see only your data (or general market/news data). You do not see another user’s name, phone, or private trades.
- Priority: P1

---

E2E-301 — First trade card shows stock name, BUY/SELL, price (LTP)
- What you need: App open
- Before you start: You are on Trades with at least one card
- Steps:
  1. Look at the first trade card.
  2. Check for stock name, BUY or SELL, and price.
- Desired result: You see stock name, BUY or SELL, and a price (LTP). The card is readable.
- Priority: P2

---



## 25. Trades tab — extended

E2E-302 — Tapping the fifth trade card (if there are 5+) opens its detail
- What you need: App open
- Before you start: You are on Trades with 5 or more cards
- Steps:
  1. Scroll down to the fifth card.
  2. Tap it.
  3. Look at the detail screen.
- Desired result: The detail screen opens for that trade. You see Entry, Target, Stop Loss or similar.
- Priority: P2

---

E2E-303 — Filter sequence All → Open → Closed updates the list each time
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Tap "All". Look at the list.
  2. Tap "Open". Look at the list.
  3. Tap "Closed". Look at the list.
- Desired result: The list changes each time you change the filter. The app does not crash.
- Priority: P2

---

E2E-304 — Search then clear then apply Open filter: no crash
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Type a stock name in search (e.g. RELIANCE).
  2. Clear the search.
  3. Tap the "Open" filter.
  4. Look at the screen.
- Desired result: The list updates. The app does not close. You see Open trades or "No Trade Found".
- Priority: P2

---

E2E-305 — "Set alert" on trade detail opens alert flow or message
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Find "Set alert".
  2. Tap it.
  3. Look at the screen.
- Desired result: An alert setup screen or confirmation appears. The app does not close.
- Priority: P2

---

E2E-306 — "Share" on trade detail opens share options
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Find "Share".
  2. Tap it.
  3. Look at the screen.
- Desired result: The phone’s share menu opens (e.g. WhatsApp, Gmail). You can cancel or share. The app does not close.
- Priority: P2

---

E2E-307 — Trade card with long advisor name shows text correctly
- What you need: App open
- Before you start: You are on Trades with a card that has a long name
- Steps:
  1. Look at the card.
  2. See if the name is cut off or wrapped.
- Desired result: The name is either fully visible, truncated with "...", or wrapped. The layout is not broken.
- Priority: P3

---

E2E-308 — Trade Alerts sub-tab shows list or empty state
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Tap "Trade Alerts".
  2. Look at the screen.
- Desired result: You see a list of alerts or a message like "No alerts". The screen is not blank.
- Priority: P2

---

E2E-309 — Recommendations is the default sub-tab when you open Trades
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the Trades tab.
  2. Look at the screen without tapping anything else.
- Desired result: The first sub-tab (Recommendations) is selected. You see the recommendations list or empty state.
- Priority: P2

---

E2E-310 — Scrolling to the bottom of a long Trades list works
- What you need: App open
- Before you start: You are on Trades with many items
- Steps:
  1. Swipe up until you reach the end of the list.
  2. Look at the screen.
- Desired result: You reach the end (no more items or "Load more"). The app does not freeze.
- Priority: P2

---

E2E-311 — Pull-down to refresh on Trades (if the app has it)
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Pull down from the top of the list.
  2. Release.
  3. Look at the screen.
- Desired result: Either the list refreshes (loading then updated list) or nothing happens. The app does not crash.
- Priority: P2

---

E2E-312 — Applying Open filter then search then clear: list resets correctly
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Tap "Open".
  2. Type in search.
  3. Clear search.
  4. Tap "All".
  5. Look at the list.
- Desired result: The list shows correctly at each step. The app does not crash.
- Priority: P2

---

E2E-313 — Phone Back button on trade detail returns to Trades list
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Press the phone’s Back button.
  2. Look at the screen.
- Desired result: You return to the Trades list. You are not on a blank screen.
- Priority: P1

---

E2E-314 — Trade cards are easy to tap (not too small)
- What you need: App open
- Before you start: You are on the Trades tab with cards
- Steps:
  1. Tap different cards (first, second, third).
  2. See if each tap opens the detail.
- Desired result: Each card opens when you tap it. You do not need to tap multiple times.
- Priority: P3

---

E2E-315 — Trade detail shows Reward and Risk (if the app shows them)
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Scroll the detail screen.
  2. Look for "Reward" and "Risk" or similar.
- Desired result: You see Reward and Risk sections (if the app displays them). The text is readable.
- Priority: P2

---

E2E-316 — Trending Stocks is the default when you open Market
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the Market tab.
  2. Look at the screen.
- Desired result: The first sub-tab (Trending Stocks) is selected. You see stocks or empty state.
- Priority: P2

---

E2E-317 — Tapping the first market stock card opens its detail
- What you need: App open
- Before you start: You are on the Market tab with stock cards
- Steps:
  1. Tap the first stock card.
  2. Look at the screen.
- Desired result: The stock detail screen opens. You see Buy and Sell.
- Priority: P1

---



## 26. Market tab — extended

E2E-318 — Watchlist shows list or empty state
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap "Watchlist".
  2. Look at the screen.
- Desired result: You see your watchlist or a message like "No stocks in watchlist" or "Add stocks".
- Priority: P2

---

E2E-319 — Tapping NIFTY 50 (if shown) opens index detail or list
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Scroll to find "NIFTY 50".
  2. Tap it.
  3. Look at the screen.
- Desired result: A detail or list for NIFTY 50 opens. The app does not crash.
- Priority: P2

---

E2E-320 — Top Gainers list can be scrolled
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Find "Gainers" or "Top Gainers".
  2. Swipe up to scroll.
  3. Look at the screen.
- Desired result: The list scrolls. You see more items or the end. The app does not freeze.
- Priority: P2

---

E2E-321 — Top Losers list can be scrolled
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Find "Losers" or "Top Losers".
  2. Swipe up to scroll.
  3. Look at the screen.
- Desired result: The list scrolls. The app does not freeze.
- Priority: P2

---

E2E-322 — Switching Market sub-tabs (Stocks, Sectors, Watchlist) works
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap Trending Stocks.
  2. Tap Trending Sectors.
  3. Tap Watchlist.
  4. Tap Trending Stocks again.
- Desired result: Each sub-tab shows its content. The app does not crash.
- Priority: P3

---


E2E-324 — "Read More" on Market expands content or opens screen
- What you need: App open
- Before you start: You are on the Market tab and see "Read More"
- Steps:
  1. Tap "Read More".
  2. Look at the screen.
- Desired result: More content is shown or a new screen opens. The app does not crash.
- Priority: P3

---


E2E-326 — Tapping a sector in Trending Sectors opens sector detail
- What you need: App open
- Before you start: You are on the Market tab, Trending Sectors
- Steps:
  1. Tap one sector card.
  2. Look at the screen.
- Desired result: Sector detail or list opens. The app does not crash.
- Priority: P2

---

E2E-327 — Indices section shows NIFTY or similar
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Scroll to find "Indices" or index names.
  2. Look at the list.
- Desired result: You see index names (e.g. NIFTY 50, BANK NIFTY). The list is readable.
- Priority: P2

---

E2E-328 — After 2 minutes on Market tab, app still responds
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Stay on Market.
  2. Wait 2 minutes.
  3. Tap a card or scroll.
- Desired result: The app still responds. You can tap and scroll. The app did not close.
- Priority: P2

---

E2E-329 — Bottom bar visible after scrolling to bottom of Market
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Scroll to the very bottom.
  2. Look at the bottom of the screen.
- Desired result: The bottom bar with the five tabs is still visible.
- Priority: P1

---

E2E-330 — Tapping 2nd and 3rd market cards opens correct details
- What you need: App open
- Before you start: You are on the Market tab with at least 3 cards
- Steps:
  1. Tap the 2nd card. Note the stock.
  2. Tap Back.
  3. Tap the 3rd card.
  4. Look at the screen.
- Desired result: Each time the correct stock’s detail opens. The app does not show wrong data.
- Priority: P2

---

E2E-331 — Latest news list loads and is visible
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Make sure "Latest" is selected.
  2. Look at the list.
- Desired result: You see a list of articles (or empty state). The screen is not blank.
- Priority: P1

---

E2E-332 — Trending news list loads when you tap Trending
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap "Trending" (or similar).
  2. Look at the list.
- Desired result: You see trending articles. The list updates. The app does not crash.
- Priority: P1

---

E2E-333 — News filter by category (if present) filters the list
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap Filters.
  2. Select a category.
  3. Look at the list.
- Desired result: The list shows only articles in that category (or updates). The app does not crash.
- Priority: P2

---



## 27. News tab — extended

E2E-334 — News article opens in the app or in a browser view
- What you need: App open
- Before you start: You are on the News tab with articles
- Steps:
  1. Tap one article.
  2. Look at the screen.
- Desired result: The full article is shown (in the app or web view). You can read it.
- Priority: P1

---


E2E-336 — "Entities Impacted" or stock cards (if present) are tappable
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Find "Entities Impacted" or a stock card.
  2. Tap one.
  3. Look at the screen.
- Desired result: A detail or stock screen opens. The app does not crash.
- Priority: P2

---

E2E-337 — Stocks section on News shows related stocks
- What you need: App open
- Before you start: You are on the News tab or inside an article
- Steps:
  1. Find the "Stocks" section.
  2. Look at the list.
- Desired result: You see stock names or links. The section is readable.
- Priority: P2

---

E2E-338 — Scrolling to bottom of News list loads more or shows end
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Swipe up to scroll to the bottom.
  2. Look at the screen.
- Desired result: You see more articles or reach the end. The app does not freeze.
- Priority: P2

---


E2E-340 — News article image loads or shows placeholder
- What you need: App open
- Before you start: You have opened a news article
- Steps:
  1. Look at the article.
  2. Find the image (if any).
- Desired result: The image is visible or a placeholder is shown. The layout is not broken.
- Priority: P3

---

E2E-341 — News list shows date or time for each article
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Look at the article cards in the list.
  2. Find date or time.
- Desired result: You see date or time on the articles (if the app shows them). The text is readable.
- Priority: P3

---

E2E-342 — News article shows source (e.g. CNBCTV18)
- What you need: App open
- Before you start: You have opened a news article
- Steps:
  1. Look at the article.
  2. Find the source name.
- Desired result: You see the source (e.g. CNBCTV18). The text is readable.
- Priority: P3

---

E2E-343 — Opening two articles one after the other works
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap the first article.
  2. Tap Back.
  3. Tap the second article.
  4. Tap Back.
- Desired result: Each article opens correctly. The app does not crash. You return to the list each time.
- Priority: P2

---

E2E-344 — News empty state when there is no data
- What you need: App open
- Before you start: (If you can get a no-data state)
- Steps:
  1. Open the News tab when there is no news.
  2. Look at the screen.
- Desired result: You see a message like "No news" or "No articles". The screen is not blank.
- Priority: P2

---

E2E-345 — News tab refresh (if the app has it) updates the list
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Find and tap Refresh (if present).
  2. Wait a few seconds.
  3. Look at the list.
- Desired result: The list refreshes or a loading state is shown. The app does not crash.
- Priority: P2

---



## 28. Opinion tab — extended

E2E-346 — Opinion item shows author or date
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Look at one opinion item in the list.
  2. Find author or date.
- Desired result: You see author name or date (if the app shows them). The text is readable.
- Priority: P2

---


E2E-348 — Opinion list can be scrolled
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Swipe up to scroll.
  2. Look at the screen.
- Desired result: The list scrolls. You see more items or the end. The app does not freeze.
- Priority: P1

---

E2E-349 — Opinion content is readable (font and size)
- What you need: App open
- Before you start: You have opened an opinion detail
- Steps:
  1. Read the text on the screen.
  2. Check if the font size is comfortable.
- Desired result: The text is readable. Nothing is cut off or too small.
- Priority: P3

---

E2E-350 — Back from opinion detail returns to Opinion list
- What you need: App open
- Before you start: You are on an opinion detail screen
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the Opinions list. You are not on a blank screen.
- Priority: P1

---

E2E-351 — Opinion with long title is truncated or wrapped
- What you need: App open
- Before you start: You are on the Opinions tab with a long title
- Steps:
  1. Find an item with a long title.
  2. Look at how it is shown.
- Desired result: The title is either truncated with "..." or wrapped. The layout is not broken.
- Priority: P3

---

E2E-352 — Going from News to Opinion shows Opinion content
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap the Opinions tab.
  2. Look at the screen.
- Desired result: The Opinions screen opens. You see opinion content or empty state.
- Priority: P2

---

E2E-353 — Opinion list has clear labels
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Look at the list items.
  2. Check labels and text.
- Desired result: Each item has clear text (title, author, or date). A new user can understand the list.
- Priority: P3

---

E2E-354 — Opinion empty state when there are no opinions
- What you need: App open
- Before you start: You are on the Opinions tab with no data
- Steps:
  1. Look at the screen.
- Desired result: You see a message like "No opinions" or "No content yet". The screen is not blank.
- Priority: P2

---

E2E-355 — After going to Advisors and back to Opinion, list is correct
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Tap the Advisors tab.
  2. Tap the Opinions tab again.
  3. Look at the list.
- Desired result: The Opinions list is shown. The app does not crash. Content is correct.
- Priority: P3

---



## 29. Advisors tab — extended (E2E-356 to E2E-365)

E2E-356 — Advisor card shows name and key info
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Look at one advisor card.
  2. Find name and any stats.
- Desired result: You see the advisor name and key info. The card is readable.
- Priority: P1

---

E2E-357 — Tapping an advisor opens their profile
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Tap one advisor card.
  2. Look at the screen.
- Desired result: The advisor’s profile or detail screen opens. You see info about that advisor.
- Priority: P1

---

E2E-358 — Back from advisor profile returns to Advisors list
- What you need: App open
- Before you start: You are on an advisor profile screen
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the Advisors list. You are not on a blank screen.
- Priority: P1

---

E2E-359 — Advisors list can be scrolled
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Swipe up to scroll.
  2. Look at the screen.
- Desired result: The list scrolls. You see more advisors or the end. The app does not freeze.
- Priority: P1

---

E2E-360 — Advisor card shows streak or stats (if the app shows them)
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Look at an advisor card.
  2. Find streak or stats.
- Desired result: You see streak or stats (if the app shows them). The layout is correct.
- Priority: P3

---

E2E-361 — Follow or Subscribe on advisor profile (if present) works
- What you need: App open
- Before you start: You are on an advisor profile
- Steps:
  1. Find "Follow" or "Subscribe".
  2. Tap it.
  3. Look at the screen.
- Desired result: An action or confirmation appears. The app does not crash.
- Priority: P2

---

E2E-362 — Advisor profile shows their trades (if present)
- What you need: App open
- Before you start: You are on an advisor profile
- Steps:
  1. Scroll or find "Trades" or list.
  2. Look at the content.
- Desired result: You see trades by that advisor (if the app shows them). The list is readable.
- Priority: P2

---

E2E-363 — Tapping 1st, 2nd, 3rd advisor opens correct profile each time
- What you need: App open
- Before you start: You are on the Advisors tab with at least 3 advisors
- Steps:
  1. Tap the 1st advisor. Note the name.
  2. Back.
  3. Tap the 2nd.
  4. Back.
  5. Tap the 3rd.
- Desired result: Each time the correct advisor’s profile opens. The app does not show wrong data.
- Priority: P2

---

E2E-364 — Advisors empty state when there are no advisors
- What you need: App open
- Before you start: You are on the Advisors tab with no data
- Steps:
  1. Look at the screen.
- Desired result: You see a message like "No advisors" or "No content yet". The screen is not blank.
- Priority: P2

---

E2E-365 — Advisors list has clear labels
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Look at the list.
  2. Check labels.
- Desired result: Each card has clear text (name, info). A new user can understand the list.
- Priority: P3

---



## 30. Notifications & Search extended (E2E-366 to E2E-380)

E2E-366 — Notification item shows title and body or preview
- What you need: App open
- Before you start: You are on Notifications with at least one item
- Steps:
  1. Look at one notification.
  2. Find title and body or preview.
- Desired result: You see the title and some text (body or preview). The text is readable.
- Priority: P2

---


E2E-368 — Mark all as read updates the list or badge
- What you need: App open
- Before you start: You are on Notifications with unread items
- Steps:
  1. Tap "Mark all as read" (if present).
  2. Look at the list or the bell icon.
- Desired result: Items look read or the badge updates. The app does not crash.
- Priority: P2

---

E2E-369 — Get notified (if present) opens subscription or settings
- What you need: App open
- Before you start: You are on the Notifications screen
- Steps:
  1. Find "Get notified" or similar.
  2. Tap it.
  3. Look at the screen.
- Desired result: A subscription or settings screen opens. The app does not crash.
- Priority: P2

---

E2E-370 — Notifications list can be scrolled when there are many
- What you need: App open
- Before you start: You are on Notifications with many items
- Steps:
  1. Swipe up to scroll.
  2. Look at the screen.
- Desired result: The list scrolls. You can reach all items. The app does not freeze.
- Priority: P2

---

E2E-371 — Notification badge on icon (if the app has it)
- What you need: App open
- Before you start: You have unread notifications
- Steps:
  1. Go to the dashboard.
  2. Look at the Notifications (bell) icon.
- Desired result: You see a badge or count (if the app shows it). If not, that is acceptable.
- Priority: P2

---

E2E-372 — Notifications screen has a clear header
- What you need: App open
- Before you start: You are on the Notifications screen
- Steps:
  1. Look at the top of the screen.
- Desired result: You see "Notifications" or similar as the header. The screen is not blank.
- Priority: P3

---

E2E-373 — Search with partial text (e.g. REL) shows matching results
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type "REL" (or similar partial name).
  2. Wait for results.
  3. Look at the list.
- Desired result: You see results that contain "REL" (e.g. RELIANCE). The app does not crash.
- Priority: P2

---

E2E-374 — Search with no matching text shows "No results" message
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type "XYZZZ123" (no real stock).
  2. Wait.
  3. Look at the screen.
- Desired result: You see a message like "No results" or "No matches". The app does not crash.
- Priority: P1

---

E2E-375 — Search result count or list is shown (if the app shows count)
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type "NIFTY".
  2. Look at the results.
- Desired result: You see a list of results (or a count). The list is readable.
- Priority: P3

---

E2E-376 — Search from Advisors tab works
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Tap the Search icon.
  2. Type a stock name.
  3. Look at the results.
- Desired result: Search works. You see results or "No results". The app does not crash.
- Priority: P2

---

E2E-377 — Search history or suggestions (if present)
- What you need: App open
- Before you start: You have searched before
- Steps:
  1. Tap Search.
  2. Look for recent or suggestions.
- Desired result: You see recent searches or suggestions (if the app has them). If not, that is acceptable.
- Priority: P3

---

E2E-378 — Tapping Search on the keyboard shows results
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type a query.
  2. Tap the Search or Enter key on the keyboard.
  3. Look at the screen.
- Desired result: Results are shown. The app does not crash.
- Priority: P2

---

E2E-379 — Cancel or close Search returns you to the previous tab
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Tap Cancel or Close (if present) or Back.
  2. Look at the screen.
- Desired result: You return to the tab you were on. You are not on a blank screen.
- Priority: P2

---

E2E-380 — Search with special characters (e.g. @) is handled
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type "RELIANCE@" or a keyword with symbols.
  2. Tap Search or wait.
  3. Look at the screen.
- Desired result: The app shows results or "No results". The app does not crash.
- Priority: P2

---



## 31. Account, profile & stock detail extended (E2E-381 to E2E-400)

E2E-381 — Edit Profile: changing name and saving updates Account
- What you need: App open
- Before you start: You are on Edit Profile
- Steps:
  1. Change the name.
  2. Tap Save.
  3. Go back to Account.
  4. Look at the name.
- Desired result: The new name is shown on Account. The change was saved.
- Priority: P1

---

E2E-382 — Edit Profile: Cancel or Back does not save changes
- What you need: App open
- Before you start: You are on Edit Profile
- Steps:
  1. Change the name or email.
  2. Tap Cancel or Back without saving.
  3. Open Edit Profile again.
  4. Look at the fields.
- Desired result: The previous values are still there. Changes were not saved.
- Priority: P2

---

E2E-383 — Edit Profile: invalid email shows validation error
- What you need: App open
- Before you start: You are on Edit Profile
- Steps:
  1. Enter an invalid email.
  2. Tap Save.
  3. Look at the screen.
- Desired result: You see an error like "Enter valid email". You stay on Edit Profile.
- Priority: P1

---

E2E-384 — Logout shows confirmation (if the app has it)
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Tap Logout.
  2. Look at the screen.
- Desired result: You see a confirmation ("Are you sure?" or similar) or you are logged out directly. The app does not crash.
- Priority: P1

---

E2E-385 — Delete Account (if present) shows confirmation or flow
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Find "Delete Account".
  2. Tap it.
  3. Look at the screen.
- Desired result: You see a confirmation or a delete flow. The app does not delete without confirmation.
- Priority: P2

---

E2E-386 — Notifications settings toggle (if present) saves state
- What you need: App open
- Before you start: You are on Account → Notifications settings
- Steps:
  1. Toggle a setting (e.g. push on/off).
  2. Go back.
  3. Open Notifications settings again.
- Desired result: The toggle state is as you set it. The setting was saved.
- Priority: P2

---

E2E-387 — Privacy settings (if present) opens
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Find "Privacy".
  2. Tap it.
  3. Look at the screen.
- Desired result: The Privacy screen or options open. The app does not crash.
- Priority: P2

---

E2E-388 — Help & Support (if present) opens content or link
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Find "Help" or "Support".
  2. Tap it.
  3. Look at the screen.
- Desired result: Help content or a link opens. The app does not crash.
- Priority: P2

---

E2E-389 — About (if present) shows app version
- What you need: App open
- Before you start: You are on the Account screen
- Steps:
  1. Find "About".
  2. Tap it.
  3. Look for version number.
- Desired result: You see the app version (e.g. 1.0.0). The screen is readable.
- Priority: P2

---

E2E-390 — Profile picture change (if present) updates the photo
- What you need: App open
- Before you start: You are on Edit Profile with photo option
- Steps:
  1. Tap change photo or add photo.
  2. Select a photo from the gallery.
  3. Look at the profile.
- Desired result: The new photo is shown. The app does not crash.
- Priority: P3

---

E2E-391 — Opening a stock from Trades shows stock detail with Buy/Sell
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Open a trade that has a stock.
  2. Or open a stock from a trade card if available.
  3. Look at the screen.
- Desired result: You see stock detail with Buy and Sell. The app does not crash.
- Priority: P1

---

E2E-392 — Opening a stock from Market shows stock detail with Buy/Sell
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap a stock card.
  2. Look at the screen.
- Desired result: You see stock detail with Buy and Sell. The app does not crash.
- Priority: P1

---

E2E-393 — Opening a stock from Search shows stock detail
- What you need: App open
- Before you start: You are on the Search screen with results
- Steps:
  1. Tap a search result (stock).
  2. Look at the screen.
- Desired result: The stock detail screen opens. You see Buy and Sell.
- Priority: P1

---

E2E-394 — Tapping Buy then Cancel returns to stock detail
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Tap Buy.
  2. On the next screen, tap Cancel or Back.
  3. Look at the screen.
- Desired result: You return to the stock detail screen. You are not logged out.
- Priority: P2

---

E2E-395 — Tapping Sell then Cancel returns to stock detail
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Tap Sell.
  2. On the next screen, tap Cancel or Back.
  3. Look at the screen.
- Desired result: You return to the stock detail screen. The app does not crash.
- Priority: P2

---

E2E-396 — Stock detail chart (if present) is visible
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Scroll if needed.
  2. Find the chart.
- Desired result: You see a chart (if the app shows it). The chart is visible and not broken.
- Priority: P2

---

E2E-397 — Stock detail shows key stats (LTP, change, volume if shown)
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Look at the top or middle of the screen.
  2. Find price (LTP), change, or volume.
- Desired result: You see key stats. The numbers are readable.
- Priority: P2

---

E2E-398 — Same stock opened from Trades and Market shows same detail
- What you need: App open
- Before you start: You know one stock name that appears in both Trades and Market
- Steps:
  1. Open that stock from Trades (or a trade for that stock).
  2. Note the name and price.
  3. Go back.
  4. Open the same stock from Market.
  5. Compare.
- Desired result: The stock name and main details are the same. The app does not show different data for the same stock.
- Priority: P2

---

E2E-399 — Scrolling stock detail to bottom shows all sections
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Swipe up to scroll to the very bottom.
  2. Look at the screen.
- Desired result: You can see all sections (chart, stats, etc.). The app does not freeze.
- Priority: P2

---

E2E-400 — Back from Buy or Sell flow returns to detail or list
- What you need: App open
- Before you start: You are in the Buy or Sell flow
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the stock detail or the list. You are not on a blank screen.
- Priority: P1

---



## 32. Accessibility & regression (E2E-401 to E2E-418)

E2E-401 — Main buttons have clear labels or text
- What you need: App open
- Before you start: You are on login or dashboard
- Steps:
  1. Look at each main button (Get OTP, Submit, tabs).
  2. Check that each has a label.
- Desired result: Every main button has visible text or a clear label. A new user can understand what to tap.
- Priority: P2

---

E2E-402 — Login and profile fields have labels or placeholders
- What you need: App open
- Before you start: You are on the login or profile screen
- Steps:
  1. Look at each input box.
  2. Find the label or placeholder.
- Desired result: Each field has a label (e.g. "Phone number") or placeholder (e.g. "Enter OTP").
- Priority: P2

---

E2E-403 — Buttons are easy to tap (not too small)
- What you need: App open
- Before you start: You are on the login or dashboard
- Steps:
  1. Try tapping Get OTP, Submit, and a tab.
  2. See if one tap is enough.
- Desired result: Each button responds to one tap. You do not need to tap many times. Buttons are not too small.
- Priority: P3

---

E2E-404 — Text on buttons is readable (contrast)
- What you need: App open
- Before you start: You are on any screen
- Steps:
  1. Look at the text on buttons.
  2. Check if you can read it easily.
- Desired result: The text is readable against the button background. There is enough contrast.
- Priority: P3

---

E2E-405 — Smoke: Install app, open, complete onboarding, login, see dashboard
- What you need: Fresh install, test phone & OTP
- Before you start: App not installed
- Steps:
  1. Install the app.
  2. Open it.
  3. Choose English, Get Started, Proceed.
  4. Enter phone, Get OTP, enter OTP, Submit.
  5. Complete profile if shown.
  6. Tap Get Started if Account Created.
  7. Look at the screen.
- Desired result: You reach the dashboard with five tabs. The app did not close at any step.
- Priority: P1

---

E2E-406 — Smoke: All 5 tabs load when tapped
- What you need: App open, logged in
- Before you start: You are on the dashboard
- Steps:
  1. Tap Trades.
  2. Tap Market.
  3. Tap News.
  4. Tap Opinions.
  5. Tap Advisors.
- Desired result: Each tab opens and shows content (or empty state). No tab is blank or crashes.
- Priority: P1

---

E2E-407 — Smoke: Open one trade detail from Trades
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Tap the first trade card.
  2. Look at the screen.
- Desired result: The trade detail screen opens. You see Entry, Target, Stop Loss or similar.
- Priority: P1

---

E2E-408 — Smoke: Open one market stock from Market
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap the first stock card.
  2. Look at the screen.
- Desired result: The stock detail screen opens. You see Buy and Sell.
- Priority: P1

---

E2E-409 — Smoke: Open one news article from News
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap one article.
  2. Look at the screen.
- Desired result: The article opens. You can read it. You can go back.
- Priority: P1

---

E2E-410 — Smoke: Search and tap a result
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Search.
  2. Type "RELIANCE".
  3. Tap one result.
  4. Look at the screen.
- Desired result: The result opens (stock or trade detail). The app does not crash.
- Priority: P1

---

E2E-411 — Smoke: Notifications screen opens
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap the Notifications icon.
  2. Look at the screen.
- Desired result: The Notifications screen opens. You see the list or "No notifications".
- Priority: P1

---

E2E-412 — Smoke: Account and Logout
- What you need: App open
- Before you start: You are logged in
- Steps:
  1. Open Account.
  2. Tap Logout. Confirm if asked.
  3. Look at the screen.
- Desired result: You see the login screen. You are logged out.
- Priority: P1

---

E2E-413 — Smoke: Re-login after logout
- What you need: App open
- Before you start: You have just logged out
- Steps:
  1. Enter phone.
  2. Get OTP.
  3. Enter OTP.
  4. Submit.
  5. Look at the screen.
- Desired result: You are logged in again. You see the dashboard. The app works normally.
- Priority: P1

---

E2E-414 — Smoke: No crash when staying on dashboard for 2 minutes
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Do not tap anything.
  2. Wait 2 minutes.
  3. Tap a tab.
- Desired result: The app is still open. You can tap and scroll. The app did not close.
- Priority: P1

---

E2E-415 — First launch after app update shows login or onboarding
- What you need: App open
- Before you start: You have just updated the app
- Steps:
  1. Open the app.
  2. Look at the first screen.
- Desired result: You see onboarding or login. The app does not crash. Your data may be cleared after update.
- Priority: P2

---

E2E-416 — Login with the same phone on a new device works
- What you need: App open
- Before you start: You are on a different phone, same number
- Steps:
  1. Enter your phone number.
  2. Tap Get OTP.
  3. Enter the OTP you receive.
  4. Tap Submit.
  5. Look at the screen.
- Desired result: OTP is sent. Login works. You see the dashboard or profile.
- Priority: P2

---

E2E-417 — Returning user skips profile and sees dashboard
- What you need: App open
- Before you start: You have already completed profile before
- Steps:
  1. Log in with phone and OTP.
  2. Tap Submit.
  3. Look at the screen.
- Desired result: You go straight to the dashboard. You do not see the profile setup screen.
- Priority: P1

---

E2E-418 — Trades list shows empty state when you have no trades
- What you need: App open
- Before you start: You are a new user or have no trades
- Steps:
  1. Open the Trades tab.
  2. Look at the screen.
- Desired result: You see "No Trade Found" or "No recommendations" or similar. The screen is not blank.
- Priority: P2

---



## 33. Edge cases & final checks (E2E-419 to E2E-445)

E2E-419 — Minimize app during OTP entry then return
- What you need: App open
- Before you start: You are on the OTP screen with OTP entered
- Steps:
  1. Press Home (minimize).
  2. Wait 10 seconds.
  3. Open the app from recent apps.
  4. Look at the screen.
- Desired result: You are still on the OTP screen. The OTP is still in the box (or you can re-enter). You can tap Submit.
- Priority: P2

---

E2E-420 — Opening another app and returning keeps you on the same tab
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Press Home.
  2. Open another app (e.g. Settings).
  3. Open the Saras app again from recent apps.
  4. Look at the screen.
- Desired result: You are still on the Trades tab. You are still logged in. The app did not restart.
- Priority: P1

---

E2E-421 — Share from trade detail opens share options
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Tap Share.
  2. Look at the screen.
- Desired result: The phone’s share menu opens. You can choose an app or cancel. The app does not close.
- Priority: P2

---

E2E-422 — Tapping a notification opens the correct in-app screen
- What you need: App open
- Before you start: You have a notification from the app
- Steps:
  1. Tap the notification (from the notification bar).
  2. Look at the screen.
- Desired result: The app opens to the related trade, news, or screen. You are not on a random screen.
- Priority: P1

---

E2E-423 — Trades tab loads within a few seconds
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the Trades tab.
  2. Note the time.
  3. Wait until you see content or empty state.
  4. Check if it was about 5 seconds or less.
- Desired result: Trades content (or "No Trade Found") appears within about 5 seconds.
- Priority: P2

---

E2E-424 — Market tab loads within a few seconds
- What you need: App open
- Before you start: You are on another tab
- Steps:
  1. Tap the Market tab.
  2. Wait up to 5 seconds.
  3. Look at the screen.
- Desired result: Market content appears within about 5 seconds.
- Priority: P2

---

E2E-425 — Search results appear within a few seconds
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type a stock name.
  2. Tap Search or wait.
  3. Note the time until results appear.
- Desired result: Results (or "No results") appear within about 3 seconds.
- Priority: P2

---

E2E-426 — Scrolling a long Trades list does not freeze the app
- What you need: App open
- Before you start: You are on the Trades tab with many items
- Steps:
  1. Swipe up quickly several times to scroll to the bottom.
  2. Feel if the app freezes.
- Desired result: The list scrolls. The app does not show "App not responding".
- Priority: P2

---

E2E-427 — App opens within 10 seconds after force close
- What you need: App open
- Before you start: You have force-closed the app (Settings → Apps → Saras → Force stop)
- Steps:
  1. Tap the app icon.
  2. Note the time.
  3. Wait until you see the first usable screen.
  4. Check if it was 10 seconds or less.
- Desired result: The first screen appears within 10 seconds. The app does not stay on a blank screen.
- Priority: P2

---


E2E-429 — Full flow: Onboarding → Login → Profile → Dashboard
- What you need: Fresh install, test credentials
- Before you start: App not installed or data cleared
- Steps:
  1. Install and open.
  2. Complete onboarding (English, Get Started, Proceed).
  3. Login (phone, OTP, Submit).
  4. Complete profile if shown.
  5. Tap Get Started if Account Created.
  6. Look at the screen.
- Desired result: You reach the dashboard. All steps work. The app did not close.
- Priority: P1

---

E2E-430 — Full flow: All tabs → one detail each → Back
- What you need: App open, logged in
- Before you start: You are on the dashboard
- Steps:
  1. Open Trades, tap one card, Back.
  2. Open Market, tap one card, Back.
  3. Open News, tap one article, Back.
  4. Open Opinions, tap one item, Back.
  5. Open Advisors, tap one advisor, Back.
- Desired result: Each tab and detail open correctly. You can go back each time. The app does not crash.
- Priority: P1

---

E2E-431 — Full flow: Search → result → Back
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Search.
  2. Type "RELIANCE".
  3. Tap one result.
  4. Tap Back.
  5. Look at the screen.
- Desired result: You return to search or the previous tab. The app does not crash.
- Priority: P1

---

E2E-432 — Full flow: Account → Edit Profile → Save → Back
- What you need: App open
- Before you start: You are logged in
- Steps:
  1. Open Account.
  2. Tap Edit Profile.
  3. Change the name.
  4. Tap Save.
  5. Tap Back.
  6. Open Account again.
  7. Look at the name.
- Desired result: The new name is shown. The change was saved.
- Priority: P1

---

E2E-433 — Full flow: Logout → Login again
- What you need: App open
- Before you start: You are logged in
- Steps:
  1. Open Account.
  2. Tap Logout. Confirm.
  3. Enter phone, Get OTP, OTP, Submit.
  4. Look at the screen.
- Desired result: After logout you see login. After login you see the dashboard. The app works normally.
- Priority: P1

---

E2E-434 — Trades filter: All → Open → Closed → back to All
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Tap All.
  2. Tap Open.
  3. Tap Closed.
  4. Tap All again.
  5. Look at the list each time.
- Desired result: The list updates each time. The app does not crash. When you tap All again, the list shows all (or correct state).
- Priority: P2

---

E2E-435 — Market: open all 3 sub-tabs (Stocks, Sectors, Watchlist)
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap Trending Stocks.
  2. Tap Trending Sectors.
  3. Tap Watchlist.
  4. Tap Trending Stocks again.
- Desired result: Each sub-tab opens and shows content or empty state. The app does not crash.
- Priority: P2

---

E2E-436 — Notifications → Mark all read → Back
- What you need: App open
- Before you start: You are on the Notifications screen with items
- Steps:
  1. Tap "Mark all as read" (if present).
  2. Tap Back.
  3. Look at the screen.
- Desired result: You return to the previous tab. The app does not crash.
- Priority: P2

---

E2E-437 — Trade detail → Set alert (if present) → set or cancel
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Tap "Set alert".
  2. Set an alert or tap Cancel.
  3. Look at the screen.
- Desired result: The alert flow or confirmation appears. You can set or cancel. You return to detail or list. The app does not crash.
- Priority: P2

---

E2E-438 — Stock detail → Buy → Cancel
- What you need: App open
- Before you start: You are on a stock detail screen
- Steps:
  1. Tap Buy.
  2. On the next screen, tap Cancel or Back.
  3. Look at the screen.
- Desired result: You return to the stock detail screen. The app does not crash.
- Priority: P2

---

E2E-439 — Share from trade detail → choose app or cancel
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Tap Share.
  2. Choose an app (e.g. WhatsApp) or tap outside to cancel.
  3. Look at the screen.
- Desired result: Share menu works. After sharing or cancel, you are back in the app. The app does not close.
- Priority: P2

---

E2E-440 — Double Back from trade detail
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Tap Back once.
  2. Tap Back again (if needed).
  3. Look at the screen.
- Desired result: You return to the Trades list or the tab you were on. You are not on a blank screen.
- Priority: P2

---

E2E-441 — Rotate on login screen: layout stays usable
- What you need: App open
- Before you start: You are on the login screen
- Steps:
  1. Rotate the phone to landscape.
  2. Wait 2 seconds.
  3. Try typing and tapping Get OTP.
  4. Rotate back to portrait.
- Desired result: The screen rotates. You can still type and tap. When you rotate back, the screen is correct.
- Priority: P2

---

E2E-442 — Rotate on trade detail: layout stays usable
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Rotate to landscape.
  2. Wait 2 seconds.
  3. Try scrolling.
  4. Rotate back.
- Desired result: The screen rotates. Content is visible and scrollable. When you rotate back, the screen is correct.
- Priority: P2

---

E2E-443 — Minimize on dashboard for 5 minutes then return
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Press Home.
  2. Wait 5 minutes.
  3. Open the app from recent apps.
  4. Tap a tab and scroll.
- Desired result: The app is still open. You may need to wait a moment. You can use the app. The app did not close.
- Priority: P2

---

E2E-444 — Open 10 trade details one after the other (Back each time)
- What you need: App open
- Before you start: You are on the Trades tab with at least 10 cards
- Steps:
  1. Tap card
  2. Back.
  3. Tap card
  4. Back.
  5. Repeat for up to 10 cards.
  6. Look at the screen each time.
- Desired result: Each detail opens correctly. The app does not crash. You can go back each time.
- Priority: P2

---

E2E-445 — Switch tabs 15 times
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Trades, Market, News, Opinions, Advisors.
  2. Repeat two more times (15 taps total).
  3. Tap each tab once more.
  4. Look at the screen.
- Desired result: The app is still working. You are on one of the tabs. The app does not close or become very slow.
- Priority: P2

---



## 34. Additional manual cases — 500+ total (E2E-446 to E2E-520)

E2E-446 — Empty search then valid search
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Leave search empty or type invalid text.
  2. See result.
  3. Type "RELIANCE".
  4. Tap Search or wait.
  5. Look at the screen.
- Desired result: The second search shows results for RELIANCE. The app does not crash.
- Priority: P2

---

E2E-447 — Profile submit with only required fields (optional empty)
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Enter only name and email (if both required).
  2. Leave optional fields (DOB, gender) empty if possible.
  3. Tap Submit.
  4. Look at the screen.
- Desired result: Profile is saved. You see Account Created or dashboard. Or you see clear validation for required fields.
- Priority: P2

---

E2E-448 — OTP paste from SMS (if your phone allows)
- What you need: App open
- Before you start: You are on the OTP screen; OTP received by SMS
- Steps:
  1. Copy the OTP from the SMS.
  2. Tap the OTP box.
  3. Long-press and Paste.
  4. Tap Submit.
  5. Look at the screen.
- Desired result: The pasted OTP is accepted. Login succeeds. The app does not crash.
- Priority: P2

---

E2E-449 — App icon badge for notifications (if the app uses it)
- What you need: App open
- Before you start: You have unread notifications
- Steps:
  1. Go to the home screen.
  2. Look at the app icon.
- Desired result: You see a badge or count on the icon (if the app shows it). If not, that is acceptable.
- Priority: P3

---

E2E-450 — Full critical path: Launch → Onboarding → Login → Profile → Dashboard → all tabs → Search → Account → Logout
- What you need: Fresh install, test credentials
- Before you start: App not installed or data cleared
- Steps:
  1. Install and open.
  2. Complete onboarding.
  3. Login.
  4. Complete profile if shown.
  5. Tap Get Started if Account Created.
  6. Tap each of the 5 tabs.
  7. Tap Search, search, go back.
  8. Open Account.
  9. Tap Logout. Confirm.
  10. Look at the screen.
- Desired result: You complete the full path without the app closing. At the end you see the login screen.
- Priority: P1

---

E2E-451 — Upgrade app from previous version: app opens and data or login state
- What you need: App open
- Before you start: You had an older version installed
- Steps:
  1. Install the new version over the old (upgrade).
  2. Open the app.
  3. Look at the first screen.
- Desired result: The app opens. You see either login or dashboard (if session was kept). The app does not crash.
- Priority: P1

---

E2E-452 — Fresh install after uninstall: onboarding or login
- What you need: App open
- Before you start: You had uninstalled the app
- Steps:
  1. Install the app again.
  2. Open it.
  3. Look at the first screen.
- Desired result: You see onboarding or login. You do not see old data. The app does not crash.
- Priority: P1

---


E2E-454 — App opens with no SIM and no Wi‑Fi
- What you need: Phone with no SIM, Wi‑Fi off
- Before you start: —
- Steps:
  1. Ensure no network.
  2. Open the app.
  3. Look at the first screen.
- Desired result: The app opens. Login or content load may show an error later. The app does not crash on launch.
- Priority: P2

---

E2E-455 — English strings are correct on main screens
- What you need: App open
- Before you start: You have chosen English
- Steps:
  1. Go through login, profile, dashboard, one tab.
  2. Read labels and buttons.
- Desired result: All text is in English and has no obvious spelling or grammar errors.
- Priority: P1

---

E2E-456 — Hindi option and Hindi text (if you selected Hindi earlier)
- What you need: App open
- Before you start: You had selected Hindi in onboarding
- Steps:
  1. Open onboarding or login.
  2. Look at the text.
- Desired result: You see Hindi text where the app supports it. Labels are clear.
- Priority: P1

---

E2E-457 — Number format (e.g. Indian style) on prices
- What you need: App open
- Before you start: You are on a screen with prices (e.g. Market, trade detail)
- Steps:
  1. Look at the numbers (prices, LTP).
  2. Check the format.
- Desired result: Numbers are formatted correctly (e.g. with commas or decimals). The format is consistent.
- Priority: P2

---

E2E-458 — Currency symbol (₹) where the app shows money
- What you need: App open
- Before you start: You are on a screen that shows money
- Steps:
  1. Look at prices or amounts.
  2. Find the currency symbol.
- Desired result: You see ₹ or INR (or the app’s currency). The symbol is correct.
- Priority: P2

---

E2E-459 — Error messages are in the correct language
- What you need: App open
- Before you start: You can trigger an error (e.g. wrong OTP, invalid email)
- Steps:
  1. Trigger an error.
  2. Read the error message.
- Desired result: The error message is in the same language as the app (English or Hindi). The message is clear.
- Priority: P2

---

E2E-460 — App does not crash when you deny a permission
- What you need: App open
- Before you start: The app may ask for a permission (e.g. Notifications)
- Steps:
  1. When the app asks, tap "Deny".
  2. Look at the screen.
- Desired result: The app continues. You may see a message that the feature needs permission. The app does not close.
- Priority: P2

---

E2E-461 — After denying, granting permission in Settings: app can use feature
- What you need: App open
- Before you start: You had denied a permission
- Steps:
  1. Open Settings → Apps → Saras → Permissions.
  2. Turn on the permission.
  3. Open the app.
  4. Use the feature that needed the permission.
- Desired result: The app can use the feature or asks again. The app does not crash.
- Priority: P2

---

E2E-462 — Cold start: app opens within 10 seconds
- What you need: App open
- Before you start: App is fully closed
- Steps:
  1. Tap the app icon.
  2. Note the time.
  3. Wait until you see the first screen where you can tap something.
  4. Check if it was 10 seconds or less.
- Desired result: The first usable screen appears within 10 seconds.
- Priority: P2

---

E2E-463 — Warm start: app resumes quickly from recent apps
- What you need: App open
- Before you start: App is in recent apps (was open before)
- Steps:
  1. Open the app from recent apps.
  2. Note the time until you can tap.
  3. Check if it was about 2 seconds or less.
- Desired result: The app is ready within about 2 seconds. You are on the same screen as before.
- Priority: P2

---

E2E-464 — No crash after 5 minutes idle on dashboard
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Do not tap anything.
  2. Wait 5 minutes.
  3. Tap a tab.
  4. Scroll.
- Desired result: The app is still open and responsive. The app did not close.
- Priority: P2

---

E2E-465 — Session persists: background 1 minute then return
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Press Home.
  2. Wait 1 minute.
  3. Open the app from recent apps.
  4. Look at the screen.
- Desired result: You are still logged in. You are on the same tab or dashboard. The app did not restart.
- Priority: P1

---

E2E-466 — Logout clears session: cannot access dashboard without login
- What you need: App open
- Before you start: You have logged out
- Steps:
  1. Try to open the app from the icon or recent apps.
  2. Look at the screen.
- Desired result: You see the login screen. You cannot see the dashboard or your data.
- Priority: P1

---

E2E-467 — Re-login: full access after logging in again
- What you need: App open
- Before you start: You have logged out
- Steps:
  1. Enter phone.
  2. Get OTP.
  3. Enter OTP.
  4. Submit.
  5. Open each tab and Account.
  6. Look at the screen.
- Desired result: You have full access. All tabs and Account work. You see your data (or empty state).
- Priority: P1

---

E2E-468 — Trades default tab when you open the app (logged in)
- What you need: App open
- Before you start: You are logged in and the app was closed
- Steps:
  1. Open the app.
  2. Look at the screen without tapping.
- Desired result: The first tab (Trades) is selected. You see Trades content or empty state.
- Priority: P2

---

E2E-469 — Market default sub-tab is Trending Stocks
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap the Market tab.
  2. Look at the screen without tapping a sub-tab.
- Desired result: The first sub-tab (Trending Stocks) is selected. You see stocks or empty state.
- Priority: P2

---

E2E-470 — News default is Latest (or first option)
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap the News tab.
  2. Look at the screen.
- Desired result: You see "Latest" or the first news option selected. You see articles or empty state.
- Priority: P2

---

E2E-471 — Bottom bar always visible on all tabs
- What you need: App open
- Before you start: You are on each tab (Trades, Market, News, Opinions, Advisors)
- Steps:
  1. On each tab, scroll down.
  2. Look at the bottom of the screen.
- Desired result: On every tab, the bottom bar with the five tabs is still visible.
- Priority: P1

---

E2E-472 — Back from each main screen returns correctly
- What you need: App open
- Before you start: You are on Account, Notifications, Search, or a detail screen
- Steps:
  1. Tap the Back button.
  2. Look at the screen.
- Desired result: You return to the previous screen (tab or list). You are not on a blank screen.
- Priority: P1

---

E2E-473 — No duplicate content when you switch tabs quickly
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap Trades, then Market, then Trades, then News, then Trades.
  2. Look at the Trades content.
- Desired result: The Trades list is correct. You do not see duplicate cards or wrong data. The app does not crash.
- Priority: P2

---

E2E-474 — Search then Back: you return to the tab you were on
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap Search.
  2. Type something.
  3. Tap Back.
  4. Look at the screen.
- Desired result: You are back on the Market tab. You are not on a blank screen.
- Priority: P1

---

E2E-475 — Notifications then Back: you return to the tab you were on
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap the Notifications icon.
  2. Look at the list.
  3. Tap Back.
  4. Look at the screen.
- Desired result: You are back on the News tab. You are not on a blank screen.
- Priority: P1

---

E2E-476 — Account then Back: you return to the previous screen
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Open Account.
  2. Look at the screen.
  3. Tap Back.
  4. Look at the screen.
- Desired result: You are back on the dashboard (same tab). You are still logged in.
- Priority: P1

---

E2E-477 — Edit Profile then Back without saving: changes not saved
- What you need: App open
- Before you start: You are on Edit Profile
- Steps:
  1. Change the name.
  2. Tap Back (or Cancel) without tapping Save.
  3. Open Edit Profile again.
  4. Look at the name.
- Desired result: The name is unchanged. Your changes were not saved.
- Priority: P2

---

E2E-478 — Trade detail shows Advisor Information (if the app has it)
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Scroll the detail screen.
  2. Find "Advisor Information" or similar.
- Desired result: You see the advisor section. The text is readable.
- Priority: P2

---

E2E-479 — Trade detail shows Sentiment Analysis (if the app has it)
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Scroll the detail screen.
  2. Find "Sentiment Analysis" or similar.
- Desired result: You see the sentiment section. The text is readable.
- Priority: P2

---

E2E-480 — Trade detail shows Trade Timeline (if the app has it)
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Scroll the detail screen.
  2. Find "Trade Timeline" or similar.
- Desired result: You see the timeline section. The text is readable.
- Priority: P2

---

E2E-481 — Filter Open then Closed: list updates both times
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Tap "Open".
  2. Look at the list.
  3. Tap "Closed".
  4. Look at the list.
- Desired result: The list changes when you switch filters. The app does not crash.
- Priority: P1

---

E2E-482 — Search on Trades then clear: full list or previous filter
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Type a search term.
  2. See the filtered list.
  3. Clear the search.
  4. Look at the list.
- Desired result: The list shows all trades again (or the previous filter). The app does not crash.
- Priority: P1

---

E2E-483 — Open trade detail, scroll to bottom, Back
- What you need: App open
- Before you start: You are on the Trades tab
- Steps:
  1. Tap a trade card.
  2. Scroll the detail to the bottom.
  3. Tap Back.
  4. Look at the screen.
- Desired result: You return to the Trades list. The app does not crash.
- Priority: P2

---

E2E-484 — Open market stock, scroll to bottom, Back
- What you need: App open
- Before you start: You are on the Market tab
- Steps:
  1. Tap a stock card.
  2. Scroll the detail to the bottom.
  3. Tap Back.
  4. Look at the screen.
- Desired result: You return to the Market list. The app does not crash.
- Priority: P2

---

E2E-485 — Open news article, scroll, Back
- What you need: App open
- Before you start: You are on the News tab
- Steps:
  1. Tap an article.
  2. Scroll the article.
  3. Tap Back.
  4. Look at the screen.
- Desired result: You return to the News list. The app does not crash.
- Priority: P2

---

E2E-486 — Open opinion, scroll, Back
- What you need: App open
- Before you start: You are on the Opinions tab
- Steps:
  1. Tap an opinion.
  2. Scroll the content.
  3. Tap Back.
  4. Look at the screen.
- Desired result: You return to the Opinions list. The app does not crash.
- Priority: P2

---

E2E-487 — Open advisor profile, scroll, Back
- What you need: App open
- Before you start: You are on the Advisors tab
- Steps:
  1. Tap an advisor.
  2. Scroll the profile.
  3. Tap Back.
  4. Look at the screen.
- Desired result: You return to the Advisors list. The app does not crash.
- Priority: P2

---

E2E-488 — Phone number box accepts only numbers (or shows error for letters)
- What you need: App open
- Before you start: You are on the login screen
- Steps:
  1. Tap the phone box.
  2. Try to type letters.
  3. Look at what appears.
- Desired result: Either only numbers appear, or you see a validation error when you tap Get OTP. The app does not crash.
- Priority: P1

---

E2E-489 — OTP box accepts only digits (or shows error)
- What you need: App open
- Before you start: You are on the OTP screen
- Steps:
  1. Tap the OTP box.
  2. Try to type letters.
  3. Look at what appears.
- Desired result: Either only digits appear, or the app shows an error when you submit. The app does not crash.
- Priority: P1

---

E2E-490 — Profile name accepts letters and spaces
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Tap the name box.
  2. Type "Test User" or "Prashant Kumar".
  3. Look at the box.
- Desired result: The name appears correctly. You can type letters and spaces. The app does not crash.
- Priority: P1

---

E2E-491 — Profile email accepts @ and domain
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Tap the email box.
  2. Type "user@example.com".
  3. Look at the box.
- Desired result: The email appears correctly. You can type @ and a domain. The app does not crash.
- Priority: P1

---

E2E-492 — Keyboard dismisses when you tap outside the OTP box
- What you need: App open
- Before you start: You are on the OTP screen, keyboard open
- Steps:
  1. Tap outside the OTP box (on the screen).
  2. Look at the screen.
- Desired result: The keyboard closes. The OTP is still in the box. You can tap Submit.
- Priority: P2

---

E2E-493 — Keyboard dismisses when you tap outside the phone box
- What you need: App open
- Before you start: You are on the login screen, keyboard open
- Steps:
  1. Tap outside the phone box.
  2. Look at the screen.
- Desired result: The keyboard closes. The phone number is still in the box. You can tap Get OTP.
- Priority: P2

---

E2E-494 — Get OTP disabled or error when phone is empty
- What you need: App open
- Before you start: You are on the login screen
- Steps:
  1. Leave the phone box empty.
  2. Try to tap Get OTP.
  3. Look at the screen.
- Desired result: Either the button is disabled (greyed out) or you see an error like "Enter phone number". You do not go to the OTP screen.
- Priority: P1

---

E2E-495 — Submit disabled or error when OTP is empty
- What you need: App open
- Before you start: You are on the OTP screen
- Steps:
  1. Leave the OTP box empty.
  2. Try to tap Submit.
  3. Look at the screen.
- Desired result: Either the button is disabled or you see an error like "Enter OTP". You stay on the OTP screen.
- Priority: P1

---

E2E-496 — Profile Submit disabled or error when name is empty
- What you need: App open
- Before you start: You are on the profile setup screen
- Steps:
  1. Leave the name box empty.
  2. Enter email.
  3. Try to tap Submit.
  4. Look at the screen.
- Desired result: You see an error like "Please enter name" or the button is disabled. You stay on the profile screen.
- Priority: P1

---

E2E-497 — App icon visible on home screen after install
- What you need: App installed
- Before you start: —
- Steps:
  1. Go to the home screen or app list.
  2. Look for the Saras/Finosauras app.
- Desired result: You see the app icon. The icon and name are correct.
- Priority: P3

---

E2E-498 — App version visible in Settings → Apps → Saras
- What you need: App installed
- Before you start: —
- Steps:
  1. Open Settings → Apps.
  2. Find Saras (or Finosauras).
  3. Tap it.
  4. Look for Version.
- Desired result: You see a version number (e.g. 1.0.0). You can use this to report which version you tested.
- Priority: P3

---

E2E-499 — No crash when opening the app 3 times in a row
- What you need: App installed
- Before you start: —
- Steps:
  1. Open the app. Wait for first screen.
  2. Close the app (swipe away).
  3. Open again. Wait.
  4. Close again.
  5. Open a third time.
  6. Look at the screen.
- Desired result: Each time the app opens correctly. The app does not crash on the second or third open.
- Priority: P2

---

E2E-500 — All 5 tabs visible and tappable on dashboard
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Look at the bottom bar.
  2. Count the tabs.
  3. Tap each one.
- Desired result: You see 5 tabs (Trades, Market, News, Opinions, Advisors). Each tap opens the correct tab.
- Priority: P1



## 36. General mobile application test cases (comprehensive)

This section covers general mobile app testing areas recommended by industry checklists: network conditions, localization, upgrade and storage, security, accessibility, usability, deep links, compatibility, edge input, media, and performance. All cases are manual and use the same format as the rest of the document.

---

E2E-561 — App works on slow network (e.g. 3G or throttled)
- What you need: App installed, way to throttle network (Settings → Developer options → Network, or use another device as hotspot with limited speed)
- Before you start: You are logged in or on login screen
- Steps:
  1. Enable slow network (e.g. 3G or "Slow" in developer options if available).
  2. Open the app. Go to dashboard.
  3. Tap Trades, then Market. Wait for content to load.
  4. Open a trade detail. Go back.
  5. Look at the screen after each action.
- Desired result: The app loads content, possibly with a loading indicator. You may wait longer but the app does not crash or show a permanent error. Once loaded, you can use the app. Timeout messages are clear if the request fails.
- Priority: P1

---

E2E-562 — Switch from Wi‑Fi to mobile data while using the app
- What you need: App open, phone with both Wi‑Fi and mobile data
- Before you start: You are on the dashboard with Wi‑Fi on
- Steps:
  1. Open the app. Go to a tab that loads data (e.g. Trades or News).
  2. Turn off Wi‑Fi (keep mobile data on).
  3. Wait a few seconds. Scroll or tap another tab.
  4. Turn Wi‑Fi back on.
  5. Use the app again (open a detail, go back).
- Desired result: The app continues to work. Data may refresh when the network switches. The app does not crash or show a stuck loading state. You can continue using the app on mobile data and again on Wi‑Fi.
- Priority: P1

---

E2E-563 — Lose network while loading a screen, then reconnect
- What you need: App open, way to turn off Wi‑Fi and mobile data
- Before you start: You are on the dashboard
- Steps:
  1. Tap a tab that loads data (e.g. News). As it loads, turn on airplane mode (or turn off Wi‑Fi and mobile data).
  2. Wait 5 seconds. Look at the screen.
  3. Turn off airplane mode (or turn network back on).
  4. Wait 10 seconds. Pull to refresh or tap the tab again if needed.
  5. Look at the screen.
- Desired result: When network is lost, you see an error or "No connection" message (not a blank screen or crash). When you reconnect, you can refresh or reload and see data again. The app does not crash.
- Priority: P1

---

E2E-564 — App shows clear message when offline and user tries an action that needs network
- What you need: App open
- Before you start: Turn on airplane mode (or disable Wi‑Fi and mobile data)
- Steps:
  1. Open the app (if already open, go to dashboard).
  2. Try to do something that needs the internet (e.g. open Trades, search, or tap Get OTP on login).
  3. Look at the message or screen you see.
- Desired result: The app shows a clear message like "No internet", "Check your connection", or "Unable to load". It does not crash or show a blank screen. When you turn network back on, you can retry and it works.
- Priority: P1

---

E2E-565 — Request timeout: app shows error and allows retry
- What you need: App open, way to simulate very slow or failing network (e.g. unstable Wi‑Fi or a proxy that delays responses)
- Before you start: You are on a screen that loads data from the server
- Steps:
  1. Trigger a load (e.g. open Trades or Search and type a query). If possible, cause the request to time out (e.g. disconnect after a few seconds).
  2. Wait for the app to respond (error or timeout).
  3. Look at the screen. See if there is a Retry button or way to try again.
  4. Restore network and tap Retry (or repeat the action).
- Desired result: The app shows an error or timeout message. There is a way to retry (button or pull-to-refresh). After retry with good network, data loads. The app does not crash.
- Priority: P2

---

E2E-566 — Date and time format match device locale
- What you need: App open, device set to a specific locale (e.g. English India, or US)
- Before you start: You are on a screen that shows dates or times (e.g. news article date, trade time)
- Steps:
  1. Note your device date/time format (Settings → System → Date and time, or Language & region).
  2. Open the app. Go to News or Trades and find a date or time on the screen.
  3. Check if the format matches (e.g. DD/MM/YYYY vs MM/DD/YYYY, 12h vs 24h).
- Desired result: Dates and times in the app follow the device locale (or app setting). Format is consistent and readable. No wrong order (e.g. month and day swapped) that could confuse users.
- Priority: P2

---

E2E-567 — Number and currency format match locale (e.g. Indian numbering)
- What you need: App open, device set to Indian English or a locale with specific number format
- Before you start: You are on a screen that shows numbers or currency (prices, LTP, amounts)
- Steps:
  1. Open the app. Go to Market or a trade detail.
  2. Look at how numbers and currency are displayed (e.g. 1,00,000 vs 100,000; ₹ symbol).
- Desired result: Numbers use the expected format for the locale (e.g. Indian comma placement, ₹ for INR). The format is consistent across the app.
- Priority: P2

---

E2E-568 — Long translated text does not break layout (if app supports multiple languages)
- What you need: App open, language set to one that has longer strings (e.g. German or Hindi with long labels)
- Before you start: App is set to that language (from onboarding or settings)
- Steps:
  1. Open dashboard and each tab. Look at buttons, labels, and headings.
  2. Check that no text is cut off or overlapping.
- Desired result: All text is visible. Long labels wrap or truncate with "..." in a readable way. Buttons and tabs are still tappable. The app does not crash.
- Priority: P2

---

E2E-569 — RTL layout (if the app supports RTL language)
- What you need: App that supports an RTL language (e.g. Arabic), device or app set to that language
- Before you start: If your app does not support RTL, skip and note "N/A".
- Steps:
  1. Set the app or device to an RTL language.
  2. Open the app. Check dashboard, tabs, and one detail screen.
  3. Verify that layout is mirrored (navigation, icons, text alignment).
- Desired result: RTL layout is correct. Nothing is misaligned or overlapping. If the app does not support RTL, that is acceptable; note it.
- Priority: P3

---

E2E-570 — Upgrade from previous version: app opens and data is preserved
- What you need: An older version of the app installed with some data (e.g. logged in, or profile filled)
- Before you start: Install the older version, use the app (login, view tabs), then install the new version over it (upgrade)
- Steps:
  1. Install the new version over the old one (do not uninstall first).
  2. Open the app.
  3. Check if you are still logged in and if your data (e.g. profile, preferences) is still there.
  4. Use dashboard and one tab.
- Desired result: The app opens successfully. User data is preserved (logged in, or profile intact). The app does not crash. If the new version requires re-login for security, that should be stated clearly.
- Priority: P1

---

E2E-571 — Install over existing version (reinstall same version)
- What you need: App already installed (same version you will install again)
- Before you start: You are logged in
- Steps:
  1. Install the same APK again over the existing app (reinstall).
  2. Open the app.
  3. Look at the first screen (login or dashboard).
- Desired result: The app opens. You may stay logged in or see login; both are acceptable. The app does not crash. Data is not corrupted.
- Priority: P2

---

E2E-572 — Low device storage: app installs or updates (or shows clear message)
- What you need: Device with low free space (or fill storage to simulate)
- Before you start: You have an APK to install or an update available
- Steps:
  1. Check free space (Settings → Storage). If possible, reduce it to a few hundred MB.
  2. Try to install the app (or update).
  3. Look at the result.
- Desired result: Either the app installs/updates, or the system or app shows a clear message like "Not enough space". The device does not become unstable. If the app needs a minimum space, that should be documented.
- Priority: P2

---

E2E-573 — Clear app cache: app still works (data may remain)
- What you need: App installed and used
- Before you start: In Settings → Apps → Saras → Storage, "Clear cache" is available
- Steps:
  1. Tap "Clear cache" (do not clear data).
  2. Open the app.
  3. Log in if needed. Go to dashboard and one tab.
- Desired result: The app opens and works. You may need to wait for content to reload. Cached images or data may reload from the network. The app does not crash. Your login and account data are still there.
- Priority: P2

---

E2E-574 — Session timeout: user is asked to log in again (if app has session timeout)
- What you need: App that implements session timeout (e.g. after 24 hours or 7 days)
- Before you start: You are logged in. If your app does not enforce timeout, skip and note "N/A".
- Steps:
  1. Use the app. Note the last login time or wait for the configured timeout period if feasible.
  2. When the session expires (or simulate by changing device time if the app uses it), perform an action that needs the server (e.g. open Trades or refresh).
  3. Look at the screen.
- Desired result: The app detects expired session and shows login screen or a message like "Session expired. Please log in again." You can log in again and continue. No crash or blank screen.
- Priority: P2

---

E2E-575 — Logout clears local session; dashboard not accessible without login
- What you need: App open, logged in
- Before you start: You are on the dashboard
- Steps:
  1. Open Account or Profile. Tap Logout. Confirm if asked.
  2. You should see the login screen.
  3. Press Back or try to open the app from recent apps again.
  4. Look at the screen.
- Desired result: After logout, you see the login screen. You cannot see the dashboard or your data without logging in again. Pressing Back does not show the dashboard. Session is cleared.
- Priority: P1

---

E2E-576 — Sensitive data not visible in recent-apps preview (if possible to check)
- What you need: App open on a screen that might show sensitive data (e.g. trade detail with amounts, or profile)
- Before you start: You are on that screen
- Steps:
  1. Press the Recent apps button (or swipe up and hold).
  2. Look at the app preview (thumbnail) in the recents list.
- Desired result: The preview either blurs the content, shows a generic screen, or does not show full sensitive details (e.g. full OTP or account numbers). If the app does not customize this, the OS may show the screen as-is; note it for security review.
- Priority: P2

---

E2E-577 — Screen reader (TalkBack) can focus main elements (basic check)
- What you need: App installed, TalkBack (or similar) enabled in Accessibility settings
- Before you start: You are on the login screen or dashboard
- Steps:
  1. Enable TalkBack. Open the app.
  2. Swipe through the screen. Listen to what is announced (buttons, labels, headings).
  3. Try to reach "Get OTP" or a main tab and activate it.
- Desired result: Main buttons and labels are focusable and announced. You can navigate to key actions. If some elements are not announced, note them. The app does not crash. Full accessibility audit can be done separately.
- Priority: P2

---

E2E-578 — Touch targets are large enough (no tiny buttons)
- What you need: App open
- Before you start: You are on the dashboard and a few other screens
- Steps:
  1. Look at buttons, tabs, and links (e.g. Get OTP, tab icons, "See Trade Details").
  2. Try tapping them. Note if any are too small or hard to tap accurately.
- Desired result: Main interactive elements are easy to tap with a finger (recommended at least 44x44 dp). No critical action is too small. If you find a too-small target, note it for the team.
- Priority: P2

---

E2E-579 — Sufficient color contrast for text (basic check)
- What you need: App open, good lighting
- Before you start: You are on a screen with text (e.g. login, dashboard, trade detail)
- Steps:
  1. Read the text on the screen (labels, body text, buttons).
  2. Check if text is readable against the background (e.g. dark text on light background, or light on dark).
- Desired result: Text is readable. There are no obvious contrast failures (e.g. light gray text on white). If you notice poor contrast, note the screen and element for the team.
- Priority: P2

---

E2E-580 — Loading indicator or skeleton when content is loading
- What you need: App open
- Before you start: You have a way to see a loading state (e.g. slow network, or first open of a tab)
- Steps:
  1. Open the app. Go to a tab that loads data (e.g. Trades or News).
  2. Observe what you see while data is loading (spinner, skeleton, or placeholder).
- Desired result: The app shows a loading indicator, skeleton, or "Loading..." so the user knows something is happening. The screen is not blank with no feedback. After load, content appears.
- Priority: P2

---

E2E-581 — Empty state message when no data (e.g. no trades, no news)
- What you need: App open
- Before you start: You are on a tab that can be empty (e.g. Trades with no trades, or News with no articles)
- Steps:
  1. Go to that tab. If you have data, use a filter or search that returns no results.
  2. Look at the screen.
- Desired result: The app shows a clear empty state message (e.g. "No Trade Found", "No news", "No results") instead of a blank screen. The message is helpful and consistent with the app's tone.
- Priority: P2

---

E2E-582 — Error message is clear when something goes wrong
- What you need: App open
- Before you start: You can trigger an error (e.g. wrong OTP, invalid input, or no network)
- Steps:
  1. Trigger an error (e.g. enter wrong OTP and submit, or turn off network and load data).
  2. Read the message shown.
- Desired result: The error message is clear and actionable (e.g. "Invalid OTP", "Check your internet connection"). It is not technical jargon or a generic "Error". The user knows what to do next.
- Priority: P2

---

E2E-583 — Back button behaviour is consistent across screens
- What you need: App open
- Before you start: You are on different types of screens (dashboard tab, detail screen, Account, Notifications)
- Steps:
  1. On each screen, press the phone Back button (or gesture Back).
  2. Note where you land (previous screen, exit app, or nothing).
- Desired result: Back from a detail screen returns to the list. Back from Account or Notifications returns to the previous screen. Back on the dashboard may exit the app or show "Press back again to exit"; behaviour is consistent and predictable.
- Priority: P2

---

E2E-584 — Valid deep link or app link opens the correct screen
- What you need: A valid deep link or app link for the app (e.g. from your team or documentation)
- Before you start: App is installed; link is available (e.g. in Notes or a message)
- Steps:
  1. Tap the link (or paste in browser and tap if it opens the app).
  2. Look at the screen that opens.
- Desired result: The app opens and shows the screen or content related to the link (e.g. a specific trade, news article, or dashboard). You are not on a random or default screen.
- Priority: P2

---

E2E-585 — Invalid or broken deep link does not crash the app
- What you need: An invalid or malformed app link (e.g. wrong path or ID)
- Before you start: App is installed
- Steps:
  1. Tap the invalid link (or open it from browser/Notes).
  2. Look at what happens.
- Desired result: The app either opens to a safe default (e.g. dashboard or login) or shows a friendly message like "Content not found". The app does not crash.
- Priority: P2

---

E2E-586 — App runs on minimum supported Android version
- What you need: A device (or emulator) with the minimum Android version stated by the app (e.g. Android 8 or 9)
- Before you start: Check the app's minimum SDK in Play Store or documentation
- Steps:
  1. Install the app on that device.
  2. Open the app. Complete onboarding and login if possible.
  3. Use dashboard and at least one tab.
- Desired result: The app installs and runs. Core features work. No crash on launch or on basic navigation. If something does not work on the minimum version, note it.
- Priority: P1

---

E2E-587 — App runs on latest Android version available for the device
- What you need: A device updated to the latest Android version (e.g. Android 13 or 14)
- Before you start: App is installed
- Steps:
  1. Open the app. Use login (if needed), dashboard, and two tabs.
  2. Open a detail screen. Use Back. Try Search and Notifications.
- Desired result: The app works correctly. No crash or obvious layout issue. Behaviour is consistent with the rest of the document.
- Priority: P1

---

E2E-588 — Different manufacturer (e.g. Samsung, Xiaomi, OnePlus): app works
- What you need: A device from a different manufacturer than your usual test device (if available)
- Before you start: App is installed on that device
- Steps:
  1. Open the app. Complete login. Go to dashboard.
  2. Use all five tabs. Open a detail, go back. Try Notifications and Search.
- Desired result: The app works. No manufacturer-specific crash or bug. Navigation and gestures behave correctly. If you only have one device, note "Tested on single OEM".
- Priority: P2

---

E2E-589 — Emoji in text field (e.g. name or search): app handles it
- What you need: App open
- Before you start: You are on a screen with a text field (e.g. profile name, or search)
- Steps:
  1. Enter text that includes emoji (e.g. "Test 😀" or "🔥").
  2. Save or search. Look at the screen.
- Desired result: The app accepts the input or shows a clear validation message. It does not crash. Display may show the emoji or a placeholder; both are acceptable.
- Priority: P3

---

E2E-590 — Very long input in search: app does not crash
- What you need: App open
- Before you start: You are on the Search screen
- Steps:
  1. Type or paste a very long string (e.g. 500 characters) in the search box.
  2. Tap Search or wait for results.
  3. Look at the screen.
- Desired result: The app either truncates, shows results for the truncated part, or shows a message like "Search term too long". It does not crash or freeze.
- Priority: P2

---

E2E-591 — Special characters in profile name (e.g. quotes, apostrophe)
- What you need: App open
- Before you start: You are on the profile setup or Edit Profile screen
- Steps:
  1. Enter a name with special characters (e.g. O'Brien, "Test", or accents like José).
  2. Save. Open profile again and check display.
- Desired result: The name is saved and displayed correctly. No crash or encoding issue (e.g. strange symbols). The app handles special characters safely.
- Priority: P2

---

E2E-592 — Images in content load and display (e.g. news or advisor image)
- What you need: App open, network on
- Before you start: You are on a screen that shows images (e.g. news article, advisor profile)
- Steps:
  1. Open a news article or advisor profile that has an image.
  2. Wait for the image to load. Look at the layout.
- Desired result: The image loads and displays correctly. It does not break the layout (e.g. overflow or overlap). If the image fails to load, a placeholder or broken-image icon is acceptable. The app does not crash.
- Priority: P2

---

E2E-593 — Broken or missing image URL: app does not crash (if applicable)
- What you need: App that loads images from URLs (e.g. news or profile images)
- Before you start: This may require a test build with a broken image URL or a blocked image; if not possible, skip and note "N/A".
- Steps:
  1. Open a screen that would show an image (e.g. an article with a missing image).
  2. Look at the screen.
- Desired result: The app shows a placeholder, icon, or nothing for the image. The rest of the content is visible. The app does not crash.
- Priority: P3

---

E2E-594 — Cold start: app opens within acceptable time (e.g. 10 seconds)
- What you need: App fully closed (swipe away from recents)
- Before you start: No other heavy apps running
- Steps:
  1. Tap the app icon. Start a timer (or count).
  2. Stop when you see the first usable screen (login or dashboard where you can tap something).
  3. Note the time.
- Desired result: The first usable screen appears within 10 seconds (or within the time your team defines). If it takes longer, note the device and conditions.
- Priority: P2

---

E2E-595 — No ANR (App Not Responding) during normal use
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Use the app for 2–3 minutes: switch tabs, open details, scroll, search, go back.
  2. Do not leave the app idle for long.
- Desired result: The app remains responsive. You never see "App isn't responding" or a frozen screen. If the app is slow, it still eventually responds. If you see ANR, note the exact steps.
- Priority: P1

---

E2E-596 — Memory: app does not grow excessively after repeated use
- What you need: App open, ability to check memory (e.g. Settings → Apps → Saras → Memory, or Developer options)
- Before you start: Note the app's memory use after a fresh open
- Steps:
  1. Use the app for 10–15 minutes: open many screens, scroll lists, open and close details, switch tabs repeatedly.
  2. Check memory usage again.
- Desired result: Memory usage may increase slightly but should not grow without bound (e.g. doubling or more). The app does not become sluggish or get killed by the system. If you see very high growth, note it.
- Priority: P2

---

E2E-597 — Time zone change: app still works and shows correct time (if app shows times)
- What you need: App open
- Before you start: You are on a screen that shows time (e.g. notification time, trade time)
- Steps:
  1. Note a time shown in the app. Go to Settings and change the device time zone (e.g. to another country).
  2. Return to the app. Refresh or reopen the screen. Check the time shown.
  3. Restore the original time zone when done.
- Desired result: The app still works. Times update according to the new time zone (or stay in a consistent format). The app does not crash. After restoring time zone, the app still works.
- Priority: P2

---

E2E-598 — No sensitive data in crash report or error dialog (if visible)
- What you need: App that might show a crash dialog or error with details
- Before you start: If your app never shows such dialogs to users, skip and note "N/A".
- Steps:
  1. If you can trigger a non-critical error (e.g. invalid input or network error), check the message shown to the user.
  2. Ensure no phone number, OTP, token, or password is visible in the message.
- Desired result: User-facing error or crash messages do not contain sensitive data (e.g. OTP, full tokens, passwords). Technical details in logs are for developers only.
- Priority: P2

---

E2E-599 — App does not leak other apps' data (sandbox)
- What you need: App installed
- Before you start: You have other apps with data (e.g. photos, documents)
- Steps:
  1. Use the app (login, use tabs). Do not grant permission to access photos or files unless the app needs it.
  2. Check that the app only accesses what it should (e.g. if it has no file picker, it should not show other apps' files).
- Desired result: The app respects Android sandbox. It does not show or access data from other apps without explicit user action (e.g. Share from another app). This is a basic sanity check; full security audit is separate.
- Priority: P2

---

E2E-600 — Summary: general mobile test coverage
- What you need: App installed
- Before you start: You have run a representative set of cases from sections 1–35 and this section (36)
- Steps:
  1. Review E2E-561 to E2E-599. Mark which categories you tested (network, locale, upgrade, security, accessibility, usability, deep links, compatibility, input, media, performance).
  2. Note any failures and any "N/A" cases.
  3. Ensure all P1 cases in this section are passed or explicitly deferred.
- Desired result: You have a clear view of general mobile coverage. Critical areas (network, upgrade, logout, min/latest OS, ANR, cold start) are tested. Gaps are documented for the next release.
- Priority: P1

---

## 37. Final regression and sanity (E2E-501 to E2E-520)





E2E-505 — Market all 3 sub-tabs
- What you need: App open
- Before you start: You are on the TRENDING (Market) tab
- Steps:
  1. Tap the sub-tab for Stocks (or Trending Stocks). Wait for content to load.
  2. Tap the sub-tab for Sectors (or Trending Sectors). Wait for content.
  3. Tap the sub-tab for Watchlist. Look at the screen.
- Desired result: Each sub-tab loads and shows the correct content. The app does not crash.
- Priority: P2

---


E2E-507 — Trade detail → Set alert (if applicable)
- What you need: App open
- Before you start: You have opened a trade detail screen
- Steps:
  1. Look for "Set alert" (or similar) on the detail screen.
  2. Tap it. Set an alert or cancel the flow.
- Desired result: The set-alert flow opens (or a message is shown). You can set or cancel. The app does not crash.
- Priority: P2

---


E2E-509 — Share from trade detail
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Tap the Share button (or Share icon).
  2. Choose an app from the share sheet or tap Cancel.
- Desired result: The phone’s share menu opens. You can share or cancel. The app does not crash.
- Priority: P2

---

E2E-510 — Double back from detail
- What you need: App open
- Before you start: You are on a trade detail (or any detail) screen
- Steps:
  1. Tap the Back button once.
  2. Tap the Back button again (if still on a screen).
- Desired result: First Back returns you to the list. Second Back returns you to the tab or home. You do not see a blank screen. The app does not crash.
- Priority: P2

---

E2E-511 — Rotate on login screen
- What you need: App open
- Before you start: You are on the login screen (phone number or OTP)
- Steps:
  1. Rotate the phone from portrait to landscape.
  2. Wait 2 seconds. Rotate back to portrait.
- Desired result: The layout adjusts. Buttons and fields remain visible and usable. The app does not crash.
- Priority: P2

---

E2E-512 — Rotate on trade detail
- What you need: App open
- Before you start: You are on a trade detail screen
- Steps:
  1. Rotate the phone to landscape.
  2. Scroll if needed. Rotate back to portrait.
- Desired result: The screen rotates. Content is visible and scrollable. After rotating back, the screen looks correct. The app does not crash.
- Priority: P2

---

E2E-513 — Minimize on dashboard, return after 5 min
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Press the Home button (or swipe up) to minimize the app.
  2. Wait 5 minutes.
  3. Open the app from recent apps or the icon.
- Desired result: The app is still running (or reopens). You are on the same or a valid screen. The app may reconnect; it does not crash.
- Priority: P2

---

E2E-514 — No crash when opening 10 trade details in a row
- What you need: App open
- Before you start: You are on the Trades tab with at least 10 trade cards
- Steps:
  1. Tap the first trade card. Wait for the detail screen. Tap Back.
  2. Tap the second card. Wait. Tap Back.
  3. Repeat for up to 10 different trade details (open then Back each time).
- Desired result: Each detail opens correctly. Back returns to the list. The app does not crash after multiple opens.
- Priority: P2

---

E2E-515 — No crash when switching tabs 15 times
- What you need: App open
- Before you start: You are on the dashboard
- Steps:
  1. Tap each of the 5 bottom tabs in sequence (HOME, TRENDING, NEWS, OPINIONS, ADVISORS).
  2. Repeat two more times (15 tab taps total).
- Desired result: The app stays responsive. You end up on one of the tabs. The app does not crash or freeze.
- Priority: P2

---


E2E-517 — Profile submit with optional fields empty
- What you need: App open
- Before you start: You are on the profile setup or Edit Profile screen
- Steps:
  1. Fill only the required fields (e.g. name, email). Leave optional fields (e.g. DOB, gender) empty if possible.
  2. Tap Submit or Save.
- Desired result: Profile is saved and you see success or the next screen, or you see a clear validation message for required fields. The app does not crash.
- Priority: P2

---

E2E-518 — OTP paste from SMS (if supported)
- What you need: App open
- Before you start: You are on the OTP screen and have received the OTP by SMS
- Steps:
  1. Copy the OTP from the SMS.
  2. Tap the OTP field. Long-press and choose Paste (or paste from the keyboard).
  3. Tap Submit.
- Desired result: The pasted OTP is accepted. Login succeeds. The app does not crash.
- Priority: P2

---

E2E-519 — App icon badge (if used)
- What you need: App installed
- Before you start: You have unread notifications in the app (if the app supports badges)
- Steps:
  1. Go to the home screen or app launcher.
  2. Look at the app icon.
- Desired result: If the app shows a badge (number or dot) for unread count, you see it. If the app does not use badges, the icon looks normal. Both are acceptable.
- Priority: P3

---

E2E-520 — Final: Full critical path no crash
- What you need: Fresh install (or cleared data), test phone number and OTP
- Before you start: App is not installed or data is cleared
- Steps:
  1. Install and open the app.
  2. Complete onboarding (language, Get Started, Proceed).
  3. Enter phone number. Tap Get OTP. Enter OTP. Tap Submit.
  4. Complete profile setup if shown. Tap Get Started on Account Created if shown.
  5. On the dashboard, tap each of the 5 tabs (HOME, TRENDING, NEWS, OPINIONS, ADVISORS).
  6. Tap the search field. Search for something. Go back.
  7. Open Account (menu/logo). Look at the screen.
  8. Open the drawer. Tap Logout. Confirm.
- Desired result: You complete the full path without the app closing. At the end you see the login screen. No crash at any step.
- Priority: P1

---

## 38. Watchlist and bookmarks (E2E-601 to E2E-603)

E2E-601 — Add stock to watchlist
- What you need: App open, logged in
- Before you start: You are on the Market tab and can see stock cards (Trending Stocks or similar), or you are on a stock detail screen
- Steps:
  1. From the Market tab: tap a stock card to open stock detail (or go to Watchlist and look for an "Add" option). From stock detail: look for "Add to watchlist", "Watchlist", "+", or a star/heart icon.
  2. Tap the control that adds the stock to the watchlist.
  3. Go back to the Market tab and tap the "Watchlist" sub-tab.
  4. Look at the list.
- Desired result: The stock appears in your watchlist, or a message like "Added to watchlist" is shown. When you open Watchlist, you see the stock you added (or the list includes it). If the app does not support adding from the screen you are on, the control may be absent or show a different message; note it in your result.
- Priority: P2

---

E2E-602 — Remove stock from watchlist
- What you need: App open, at least one stock already in your watchlist
- Before you start: You are on the Market tab, Watchlist sub-tab, with at least one stock in the list
- Steps:
  1. Tap "Watchlist" to open your watchlist.
  2. Find a stock that you can remove (look for a remove icon, long-press, swipe, or "Remove" / "Delete" option).
  3. Remove the stock (tap the icon, confirm if asked, or use the gesture the app supports).
  4. Look at the watchlist again.
- Desired result: The stock is no longer in the watchlist. The list updates. The app does not crash. If the app uses a different pattern (e.g. "Remove all"), describe what you did and the result.
- Priority: P2

---

E2E-603 — Bookmark trade / Save to Trade Alerts
- What you need: App open, logged in
- Before you start: You are on the Trades tab with at least one trade card, or you have opened a trade detail screen
- Steps:
  1. Open a trade card (tap it to open the trade detail screen).
  2. Look for a "Bookmark", "Save", "Add to Trade Alerts", "Alert", or star/bookmark icon on the card or on the detail screen.
  3. Tap it to bookmark or save the trade.
  4. Go to the "Trade Alerts" sub-tab (or the place where saved/bookmarked trades are shown).
  5. Look at the list.
- Desired result: The trade appears in Trade Alerts (or the saved/bookmarked list), or a confirmation like "Added to alerts" is shown. You can see the trade in the alerts list. If the app only has "Set alert" (for price alerts) and no bookmark, note that; the test passes if the Set alert flow works and is the only option.
- Priority: P2

---

## Summary for manual testers

- **All E2E-001 to E2E-600** are written in the **same narrative format** in this file: Title, What you need, Before you start, Steps (numbered), Desired result, Priority. No tables — each case is a full block.
- **Sections 1–7:** App launch, onboarding, login, profile, dashboard, Trades (navigation and filters) — E2E-001 to E2E-123.
- **Sections 8–34:** Trades (cards/detail), Market, News, Opinions, Advisors, Notifications, Search, Account, Stock detail, full flow, error handling, performance, security, extended coverage, accessibility, edge/final checks, and additional cases — E2E-124 to E2E-500.
- **Mobile-specific (at top of document):** E2E-521 to E2E-560 (40 cases). Interruptions (call, SMS, alarm), notifications, pull-to-refresh, gesture Back, split screen, lock/unlock, font size, dark mode, battery saver, small/large screen, notch, share, copy, double-tap, home/recent gestures, force stop, clear data, rotation.
- **Section 36 — General mobile (industry-standard):** Network (slow, Wi‑Fi/mobile switch, offline, timeout), localization (date/time/currency format, long text, RTL), upgrade/reinstall/storage/cache, session timeout and logout, security (recents preview, sandbox, no sensitive data in errors), accessibility (TalkBack, touch targets, contrast), usability (loading, empty state, error messages, Back behaviour), deep links (valid and invalid), compatibility (min/latest Android, different OEM), edge input (emoji, long search, special chars), media (images load, broken image), performance (cold start, ANR, memory), time zone — E2E-561 to E2E-600 (40 cases).
- **Section 37 — Final regression and sanity:** E2E-501 to E2E-520 (20 cases): full flow search/back, Account → Edit Profile → Save, Logout → Login, Trades filters, Market sub-tabs, Notifications mark read, Set alert, Buy/Cancel, Share, double Back, rotation on login and trade detail, minimize 5 min, 10 details, 15 tab switches, empty/valid search, profile optional fields, OTP paste, app icon badge, full critical path no crash.
- **Section 38 — Watchlist and bookmarks:** E2E-601 to E2E-603 (3 cases): Add stock to watchlist, Remove stock from watchlist, Bookmark trade / Save to Trade Alerts.
- **Total:** **584 manual test cases** (19 duplicate-by-content cases removed: same title and same/similar steps; kept the lower E2E number in each pair). All in this document in the same narrative format (What you need, Before you start, Steps, Desired result, Priority). Includes **40 mobile-specific** (E2E-521–560), **40 general mobile** (E2E-561–600), **final regression** (E2E-501–520, some removed as duplicates), and **3 watchlist/bookmark** (E2E-601–603).


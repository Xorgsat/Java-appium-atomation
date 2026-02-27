package com.automation.helpers;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.automation.pages.OnboardingPage;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Collections;
import java.util.function.Supplier;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;

/**
 * Common Actions Helper
 * Reusable functions for interacting with UI elements
 * Converted from tests/helpers/actions.js
 */
public class Actions {

    /**
     * Parse a JS-style selector string into an Appium By locator.
     * Supports:
     * ~accessibilityId → AppiumBy.accessibilityId
     * //xpath → AppiumBy.xpath
     * (//xpath → AppiumBy.xpath
     * other → AppiumBy.accessibilityId (default)
     */
    public static org.openqa.selenium.By parseSelector(String selector) {
        if (selector.startsWith("~")) {
            return io.appium.java_client.AppiumBy.accessibilityId(selector.substring(1));
        } else if (selector.startsWith("//") || selector.startsWith("(//")) {
            return io.appium.java_client.AppiumBy.xpath(selector);
        } else {
            // Default to accessibility id
            return io.appium.java_client.AppiumBy.accessibilityId(selector);
        }
    }

    /**
     * Retry an action up to maxRetries times on StaleElementReferenceException.
     * Mobile UIs frequently cause stale references during animations/transitions.
     */
    public static <T> T retryOnStale(Supplier<T> action, int maxRetries) {
        for (int attempt = 0; attempt <= maxRetries; attempt++) {
            try {
                return action.get();
            } catch (StaleElementReferenceException e) {
                if (attempt == maxRetries)
                    throw e;
                System.out.println(
                        "⚠️ StaleElement (attempt " + (attempt + 1) + "/" + (maxRetries + 1) + "), retrying...");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        throw new RuntimeException("retryOnStale: unreachable");
    }

    /**
     * Wait for element and tap on it (with stale-element retry)
     * 
     * @param selector Element selector (accessibility id or xpath)
     * @param timeout  Wait timeout in ms (default: 10000)
     */
    public static void tap(String selector, int timeout) {
        retryOnStale(() -> {
            AndroidDriver driver = DriverManager.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(timeout));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(parseSelector(selector)));
            element.click();
            return null;
        }, 2);
    }

    public static void tap(String selector) {
        int timeout = 10000;
        if (effectiveWaitMs(10000) < 10000) timeout = 5000; // speed run: fail faster when element missing
        tap(selector, timeout);
    }

    /**
     * Wait for element and enter text, with retry logic and overlay dismissal.
     * 
     * @param selector Element selector
     * @param text     Text to enter
     * @param timeout  Wait timeout in ms
     */
    public static void enterText(String selector, String text, int timeout) throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        int maxAttempts = 3;
        boolean success = false;

        for (int attempt = 1; attempt <= maxAttempts && !success; attempt++) {
            try {
                final int attemptNum = attempt;
                Boolean result = retryOnStale(() -> {
                    WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofMillis(timeout));
                    WebElement element = driverWait.until(ExpectedConditions.visibilityOfElementLocated(parseSelector(selector)));

                    System.out.println("⌨️ Typing \"" + text + "\" (Attempt " + attemptNum + ")...");

                    dismissStylusOverlay();
                    safeSleep(400);

                    element.click();
                    safeSleep(1000);

                    if (dismissStylusOverlay()) {
                        safeSleep(800);
                        element.click();
                        safeSleep(500);
                    }

                    element.clear();

                    org.openqa.selenium.interactions.Actions keyActions = new org.openqa.selenium.interactions.Actions(driver);
                    for (char c : text.toCharArray()) {
                        keyActions.sendKeys(String.valueOf(c)).perform();
                        safeSleep(300);
                    }
                    safeSleep(1000);

                    String currentText = element.getText();
                    System.out.println("   📝 Field now contains: \"" + currentText + "\"");

                    if (currentText != null && currentText.contains(text)) {
                        return true;
                    }
                    System.out.println("⚠️ Text mismatch! Expected \"" + text + "\" in \"" + currentText + "\"");
                    return false;
                }, 2);
                success = Boolean.TRUE.equals(result);
            } catch (Exception e) {
                System.out.println("Typing error: " + e.getMessage());
            }
        }

        if (!success) {
            throw new RuntimeException("Failed to enter text \"" + text + "\" after " + maxAttempts + " attempts");
        }

        hideKeyboard();
    }

    public static void enterText(String selector, String text) throws InterruptedException {
        enterText(selector, text, 10000);
    }

    /**
     * Clear text field (wait, click, clear). Use for search box clear (E2E-203).
     */
    public static void clearText(String selector, int timeout) throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofMillis(timeout));
        WebElement element = driverWait.until(ExpectedConditions.visibilityOfElementLocated(parseSelector(selector)));
        element.click();
        Thread.sleep(300);
        element.clear();
        Thread.sleep(400);
    }

    /**
     * Enter phone number in a Flutter-friendly way that avoids the "Try out your stylus" IME popup.
     * Flutter's TextFormField onChanged only fires from real key events; this method uses ADB "input text"
     * so the app receives the number without opening the soft keyboard (and thus no stylus prompt).
     * Flow: dismiss overlay → focus field → dismiss again if overlay appeared on focus → type via ADB (preferred)
     * or sendKeys fallback. ADB typing does not trigger the IME stylus dialog.
     */
    public static void enterPhoneForFlutter(String selector, String phone, int timeout) throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofMillis(timeout));
        WebElement element = driverWait.until(ExpectedConditions.visibilityOfElementLocated(parseSelector(selector)));

        // Dismiss "Try out your stylus" before focusing the field (it may already be on screen)
        tryDismissOverlay();
        safeSleep(250);

        element.click();
        safeSleep(350);
        if (dismissStylusOverlay()) {
            safeSleep(400);
            element.click();
            safeSleep(250);
        }

        // Only digits (Flutter login has LengthLimitingTextInputFormatter(10) + digitsOnly)
        String digits = phone.replaceAll("\\D", "");
        if (digits.isEmpty()) {
            enterText(selector, phone, timeout);
            return;
        }

        // Prefer ADB: types at system level so IME/stylus dialog is not shown (fast, single command)
        boolean adbOk = false;
        String adbPath = resolveAdbPath();
        try {
            if (adbPath != null) {
                Object udid = driver.getCapabilities().getCapability("udid");
                ProcessBuilder pb = udid != null && !udid.toString().isEmpty()
                        ? new ProcessBuilder(adbPath, "-s", udid.toString(), "shell", "input", "text", digits)
                        : new ProcessBuilder(adbPath, "shell", "input", "text", digits);
                pb.redirectErrorStream(true);
                Process p = pb.start();
                int exit = p.waitFor();
                if (exit == 0) {
                    adbOk = true;
                    System.out.println("   📱 Entered phone via ADB (no IME — avoids stylus popup)");
                } else {
                    System.out.println("   ⚠️ ADB exit code: " + exit);
                }
            } else {
                System.out.println("   ⚠️ ADB not found. Set ANDROID_HOME so ADB can type (avoids stylus popup).");
            }
        } catch (Exception e) {
            System.out.println("   ⚠️ ADB input failed: " + e.getMessage());
        }

        if (!adbOk) {
            dismissStylusOverlay();
            safeSleep(300);
            element.click();
            safeSleep(200);
            element.clear();
            safeSleep(250);
            for (char c : digits.toCharArray()) {
                element.sendKeys(String.valueOf(c));
                safeSleep(200);
            }
            System.out.println("   📝 Entered phone via sendKeys (fallback). Set ANDROID_HOME for ADB to avoid stylus popup.");
        }

        safeSleep(adbOk ? 400 : 800);
        if (!adbOk) hideKeyboard();
    }

    public static void enterPhoneForFlutter(String selector, String phone) throws InterruptedException {
        enterPhoneForFlutter(selector, phone, 10000);
    }

    /**
     * Resolve adb executable path so we don't rely on PATH (needed for Flutter onChanged).
     * Tries ANDROID_HOME, then Windows default SDK locations.
     */
    private static String resolveAdbPath() {
        String osName = System.getProperty("os.name", "").toLowerCase();
        String exe = (osName.contains("win")) ? "adb.exe" : "adb";
        // 1. ANDROID_HOME
        String androidHome = System.getenv("ANDROID_HOME");
        if (androidHome != null && !androidHome.isEmpty()) {
            Path p = Paths.get(androidHome, "platform-tools", exe);
            if (Files.exists(p)) {
                return p.toAbsolutePath().toString();
            }
        }
        // 2. Windows: LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe
        if (osName.contains("win")) {
            String localAppData = System.getenv("LOCALAPPDATA");
            if (localAppData != null) {
                Path p = Paths.get(localAppData, "Android", "Sdk", "platform-tools", exe);
                if (Files.exists(p)) {
                    return p.toAbsolutePath().toString();
                }
            }
            // 3. USERPROFILE\AppData\Local\Android\Sdk
            String userProfile = System.getenv("USERPROFILE");
            if (userProfile != null) {
                Path p = Paths.get(userProfile, "AppData", "Local", "Android", "Sdk", "platform-tools", exe);
                if (Files.exists(p)) {
                    return p.toAbsolutePath().toString();
                }
            }
        }
        return null;
    }

    /**
     * OTP entry - matches JS: click, Backspace x10, then driver.keys(digits).
     * Uses Selenium Actions so keys go to focused element like WebdriverIO driver.keys().
     */
    public static boolean enterOtp(String selector, String otp, int timeout) throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofMillis(timeout));
        WebElement element = driverWait.until(ExpectedConditions.visibilityOfElementLocated(parseSelector(selector)));

        System.out.println("🔐 Entering OTP \"" + otp + "\"...");

        element.click();
        safeSleep(500);

        org.openqa.selenium.interactions.Actions keyActions = new org.openqa.selenium.interactions.Actions(driver);
        for (int i = 0; i < 10; i++) {
            keyActions.sendKeys(Keys.BACK_SPACE).perform();
            safeSleep(50);
        }
        safeSleep(300);

        System.out.println("   📝 Typing digits via Actions (like JS driver.keys)...");
        for (char c : otp.toCharArray()) {
            keyActions.sendKeys(String.valueOf(c)).perform();
            safeSleep(50);
        }
        safeSleep(1000);

        // Verify entry (Flutter may not report getText() for semantic fields)
        try {
            String currentText = element.getText();
            System.out.println("   📝 OTP field now contains: \"" + (currentText != null ? currentText : "") + "\"");

            if (currentText != null && !currentText.isEmpty()) {
                String digitsOnly = currentText.replaceAll("\\D", "");
                if (digitsOnly.equals(otp) || digitsOnly.contains(otp)) {
                    System.out.println("   ✅ OTP entered successfully");
                    return true;
                }
            }
            // Flutter fallback: getText() often empty even when typed; try direct sendKeys to element
            if (currentText == null || currentText.isEmpty()) {
                System.out.println("   📝 Flutter fallback: sending OTP via element.sendKeys()...");
                element.clear();
                safeSleep(200);
                element.sendKeys(otp);
                safeSleep(500);
            }
        } catch (Exception e) {
            System.out.println("   ⚠️ Could not verify text: " + e.getMessage());
        }

        System.out.println("   ✅ OTP entry complete");
        return true;
    }

    public static boolean enterOtp(String selector, String otp) throws InterruptedException {
        return enterOtp(selector, otp, 10000);
    }

    /**
     * Get text from an element (with stale-element retry)
     */
    public static String getText(String selector, int timeout) {
        return retryOnStale(() -> {
            AndroidDriver driver = DriverManager.getDriver();
            WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofMillis(timeout));
            WebElement element = driverWait
                    .until(ExpectedConditions.visibilityOfElementLocated(parseSelector(selector)));
            return element.getText();
        }, 2);
    }

    public static String getText(String selector) {
        return getText(selector, 10000);
    }

    /** Detect if the exception indicates UiAutomator2 instrumentation crash (session dead). */
    private static boolean isInstrumentationDeadException(Throwable e) {
        if (e == null) return false;
        String msg = e.getMessage() != null ? e.getMessage() : "";
        if (msg.contains("instrumentation") && (msg.contains("not running") || msg.contains("crashed"))
                || msg.contains("cannot be proxied to UiAutomator2") || msg.contains("Session/instrumentation dead"))
            return true;
        return isInstrumentationDeadException(e.getCause());
    }

    /**
     * Check if an element is displayed (returns false on timeout/not found).
     * On instrumentation crash: recovers session once and retries; then rethrows if still dead.
     */
    public static boolean isDisplayed(String selector, int timeout) {
        for (int attempt = 0; attempt <= 1; attempt++) {
            AndroidDriver driver;
            try {
                driver = DriverManager.getDriver();
            } catch (Exception e) {
                if (attempt == 0 && isInstrumentationDeadException(e)) {
                    tryRecoverInstrumentation();
                    continue;
                }
                throw e instanceof RuntimeException ? (RuntimeException) e : new RuntimeException(e.getMessage(), e);
            }
            try {
                WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofMillis(timeout));
                driverWait.until(ExpectedConditions.visibilityOfElementLocated(parseSelector(selector)));
                return true;
            } catch (Exception e) {
                if (attempt == 0 && isInstrumentationDeadException(e)) {
                    tryRecoverInstrumentation();
                    continue;
                }
                String msg = e.getMessage() != null ? e.getMessage() : "";
                if (msg.contains("instrumentation") && (msg.contains("not running") || msg.contains("crashed"))
                        || msg.contains("cannot be proxied to UiAutomator2")) {
                    throw new RuntimeException("Session/instrumentation dead - app or Appium may need restart: " + msg, e);
                }
                return false;
            }
        }
        return false;
    }

    private static void tryRecoverInstrumentation() {
        try {
            System.out.println("⚠️ Instrumentation dead — recovering session and retrying...");
            DriverManager.recoverFromInstrumentationCrash();
            safeSleep(2000);
        } catch (Exception ex) {
            throw new RuntimeException("Session/instrumentation dead and recovery failed: " + ex.getMessage(), ex);
        }
    }

    public static boolean isDisplayed(String selector) {
        return isDisplayed(selector, 5000);
    }

    /**
     * Dismiss "Try out your stylus" / Gboard handwriting overlay that blocks input fields.
     * Tries Cancel first, then Next (tutorial often closes with Next).
     * Call when on login or any screen where this overlay appears.
     * Returns true if the overlay was dismissed.
     */
    public static boolean dismissStylusOverlay() {
        AndroidDriver driver = null;
        try {
            driver = DriverManager.getDriver();
        } catch (Exception e) {
            return false;
        }
        if (driver == null) return false;
        // Short per-selector wait so we don't burn time when overlay is absent (was 1500ms × 10 = 15s)
        int waitMs = 500;
        String[][] buttonSelectors = {
            { "//*[@text='Cancel' or @content-desc='Cancel']", "Cancel" },
            { "//*[contains(@text,'Cancel') or contains(@content-desc,'Cancel')]", "Cancel" },
            { "//android.widget.Button[@text='Cancel']", "Cancel" },
            { "//android.view.View[@content-desc='Cancel' or contains(@content-desc,'Cancel')]", "Cancel" },
            { "~Cancel", "Cancel" },
            { "//*[@text='Next' or @content-desc='Next']", "Next" },
            { "//*[contains(@text,'Next') or contains(@content-desc,'Next')]", "Next" },
            { "//android.widget.Button[@text='Next']", "Next" },
            { "//android.view.View[@content-desc='Next' or contains(@content-desc,'Next')]", "Next" },
            { "~Next", "Next" }
        };
        for (String[] pair : buttonSelectors) {
            String sel = pair[0];
            String label = pair[1];
            try {
                org.openqa.selenium.By by = sel.startsWith("//") ? io.appium.java_client.AppiumBy.xpath(sel) : io.appium.java_client.AppiumBy.accessibilityId(sel.replace("~", ""));
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(waitMs));
                WebElement el = wait.until(ExpectedConditions.elementToBeClickable(by));
                if (el != null && el.isDisplayed()) {
                    el.click();
                    Thread.sleep(400);
                    System.out.println("🖊️ Stylus overlay dismissed (" + label + ").");
                    return true;
                }
            } catch (Exception ignored) {
                // try next selector
            }
        }
        return false;
    }

    /**
     * Try to dismiss a blocking overlay/dialog (Scrim, Cancel, Dismiss, OK, Close).
     * Also tries dismissStylusOverlay() first for "Try out your stylus" dialog.
     * Call when automation seems stuck — e.g. after opening a filter panel or before finding main content.
     * Returns true if something was tapped.
     */
    public static boolean tryDismissOverlay() {
        if (dismissStylusOverlay()) return true;
        AndroidDriver driver = null;
        try {
            driver = DriverManager.getDriver();
        } catch (Exception e) {
            return false;
        }
        if (driver == null) return false;
        String[] overlaySelectors = {
            "~Scrim",
            "//*[@content-desc='Cancel' or @text='Cancel']",
            "//*[contains(@text,'Cancel') or contains(@content-desc,'Cancel')]",
            "//*[@content-desc='Dismiss' or @text='Dismiss']",
            "//*[@content-desc='OK' or @text='OK']",
            "//*[@content-desc='Close' or @text='Close']",
            "~Cancel", "~Dismiss", "~OK", "~Close"
        };
        for (String sel : overlaySelectors) {
            try {
                org.openqa.selenium.By by = sel.startsWith("//") ? io.appium.java_client.AppiumBy.xpath(sel) : io.appium.java_client.AppiumBy.accessibilityId(sel.replace("~", ""));
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(400));
                WebElement el = wait.until(ExpectedConditions.elementToBeClickable(by));
                if (el != null) {
                    el.click();
                    Thread.sleep(300);
                    return true;
                }
            } catch (Exception ignored) {
                // try next
            }
        }
        return false;
    }

    /**
     * Close the Trades Filters modal if it is open (tap X/Close button).
     * Call when the modal is blocking (e.g. after TRADES_025) so the next test can run.
     * @return true if modal was open and close was tapped, false otherwise
     */
    public static boolean closeTradesFiltersModalIfOpen() throws InterruptedException {
        boolean modalOpen = isDisplayed(com.automation.pages.MainNavPage.filtersModalApply, 600)
                || isDisplayed(com.automation.pages.MainNavPage.filtersModalClearFilters, 600);
        if (!modalOpen) return false;
        // Try Close (X) first; when Advanced Filters is expanded the modal is long and X may be off-screen
        if (isDisplayed(com.automation.pages.MainNavPage.filtersModalClose, 800)) {
            tap(com.automation.pages.MainNavPage.filtersModalClose, 2000);
            Thread.sleep(600);
            return true;
        }
        if (isDisplayed("~Close", 500)) {
            tap("~Close", 2000);
            Thread.sleep(600);
            return true;
        }
        // Scroll modal so top (Close button) comes into view, then retry
        try {
            scrollDown();
            Thread.sleep(300);
        } catch (Exception ignored) { }
        if (isDisplayed(com.automation.pages.MainNavPage.filtersModalClose, 600)) {
            tap(com.automation.pages.MainNavPage.filtersModalClose, 2000);
            Thread.sleep(600);
            return true;
        }
        if (isDisplayed("~Close", 400)) {
            tap("~Close", 2000);
            Thread.sleep(600);
            return true;
        }
        // Fallback: back key often closes modals
        try {
            AndroidDriver d = DriverManager.getDriver();
            d.pressKey(new io.appium.java_client.android.nativekey.KeyEvent(io.appium.java_client.android.nativekey.AndroidKey.BACK));
            Thread.sleep(500);
        } catch (Exception ignored) { }
        tryDismissOverlay();
        Thread.sleep(400);
        return true;
    }

    /**
     * Ensure at least one Instrument Type filter is selected (app rule: one instrument type must always be on).
     * Taps the first visible option among Stock, Index Futures, Index Options, Stock Futures, Stock Options.
     * Call when the Filters modal is open, before Apply.
     */
    public static void ensureOneInstrumentTypeSelected() throws InterruptedException {
        String[] options = {
            com.automation.pages.MainNavPage.filterOptionStock,
            com.automation.pages.MainNavPage.filterOptionIndexFutures,
            com.automation.pages.MainNavPage.filterOptionIndexOptions,
            com.automation.pages.MainNavPage.filterOptionStockFutures,
            com.automation.pages.MainNavPage.filterOptionStockOptions
        };
        for (String selector : options) {
            if (isDisplayed(selector, 600)) {
                tap(selector, 1500);
                Thread.sleep(300);
                return;
            }
        }
    }

    /**
     * Tap the Apply button in the Trades Filters modal so selected filters take effect and the modal closes.
     * Ensures one instrument type is selected before Apply (app rule: one must always be on).
     * @return true if Apply was visible and tapped, false otherwise
     */
    public static boolean tapApplyFiltersModal() throws InterruptedException {
        if (!isDisplayed(com.automation.pages.MainNavPage.filtersModalApply, 1000))
            return false;
        ensureOneInstrumentTypeSelected();
        tap(com.automation.pages.MainNavPage.filtersModalApply, 2000);
        safeSleep(SETTLE_AFTER_TAP_MS);
        return true;
    }

    /**
     * Ensure Trades filter panel is closed so main content (cards, header) is visible.
     * Tries closing the modal via X button first when Apply/Clear filters is visible, then overlay dismiss, then Filters toggle.
     */
    public static void ensureTradesFiltersPanelClosed() throws InterruptedException {
        for (int attempt = 0; attempt < 3; attempt++) {
            closeTradesFiltersModalIfOpen();
            Thread.sleep(400);
            if (isDisplayed(com.automation.pages.MainNavPage.tradeRecommendationsHeader, 1000)
                    || isDisplayed(com.automation.pages.MainNavPage.tradeCards, 1000)
                    || isDisplayed(com.automation.pages.MainNavPage.anyMainTab, 1000)) {
                return;
            }
            boolean dismissed = tryDismissOverlay();
            if (dismissed) {
                Thread.sleep(400);
                continue;
            }
            boolean filtersVisible = isDisplayed(com.automation.pages.MainNavPage.filtersButton, 600)
                    || isDisplayed(com.automation.pages.MainNavPage.filtersButtonFallback, 600)
                    || isDisplayed(com.automation.pages.MainNavPage.filtersButtonAny, 600);
            if (filtersVisible) {
                if (isDisplayed(com.automation.pages.MainNavPage.filtersButton, 500))
                    tap(com.automation.pages.MainNavPage.filtersButton, 2000);
                else if (isDisplayed(com.automation.pages.MainNavPage.filtersButtonFallback, 500))
                    tap(com.automation.pages.MainNavPage.filtersButtonFallback, 2000);
                else
                    tap(com.automation.pages.MainNavPage.filtersButtonAny, 2000);
                Thread.sleep(600);
            }
            Thread.sleep(400);
        }
    }

    /**
     * Ensure News filter panel is closed so main content (articles, header) is visible.
     */
    public static void ensureNewsFilterPanelClosed() throws InterruptedException {
        for (int attempt = 0; attempt < 3; attempt++) {
            if (isDisplayed(com.automation.pages.MainNavPage.newsHeader, 1500)
                    || isDisplayed(com.automation.pages.MainNavPage.newsArticles, 1500)
                    || isDisplayed(com.automation.pages.MainNavPage.anyMainTab, 1500)) {
                return;
            }
            boolean dismissed = tryDismissOverlay();
            if (dismissed) {
                Thread.sleep(500);
                continue;
            }
            if (isDisplayed(com.automation.pages.MainNavPage.newsDismiss, 1000)) {
                tap(com.automation.pages.MainNavPage.newsDismiss, 2000);
                Thread.sleep(500);
            } else {
                goBack();
                Thread.sleep(500);
            }
        }
    }

    /**
     * Ensure trade detail (card) overlay is closed so list is visible.
     * Call when a test expects to be on the Trades list but a previous step may have left the detail open.
     */
    public static void ensureTradeDetailClosed() throws InterruptedException {
        for (int attempt = 0; attempt < 3; attempt++) {
            if (isDisplayed(com.automation.pages.MainNavPage.tradeRecommendationsHeader, 1500)
                    || isDisplayed(com.automation.pages.MainNavPage.tradeCards, 1500)
                    || isDisplayed(com.automation.pages.MainNavPage.anyMainTab, 1500)) {
                return;
            }
            if (isDisplayed(com.automation.pages.MainNavPage.scrimOverlay, 1000)) {
                tap(com.automation.pages.MainNavPage.scrimOverlay, 2000);
                Thread.sleep(600);
                continue;
            }
            tryDismissOverlay();
            Thread.sleep(400);
            goBack();
            Thread.sleep(500);
        }
    }

    /**
     * Tap the Trades Filters button if visible (tries primary and fallback selectors).
     * @return true if Filters was found and tapped, false otherwise
     */
    public static boolean tapTradesFiltersIfVisible() throws InterruptedException {
        int t = 2000;
        if (isDisplayed(com.automation.pages.MainNavPage.filtersButton, 500)) {
            tap(com.automation.pages.MainNavPage.filtersButton, t);
            return true;
        }
        if (isDisplayed(com.automation.pages.MainNavPage.filtersButtonFallback, 500)) {
            tap(com.automation.pages.MainNavPage.filtersButtonFallback, t);
            return true;
        }
        if (isDisplayed(com.automation.pages.MainNavPage.filtersButtonAny, 500)) {
            tap(com.automation.pages.MainNavPage.filtersButtonAny, t);
            return true;
        }
        return false;
    }

    /**
     * Dismiss "Enable Notifications" dialog if present (stock detail or Notification Settings).
     * Taps Later, Yes Enable, or Cancel so subsequent tests are not blocked.
     * @return true if dialog was found and dismissed, false otherwise
     */
    public static boolean dismissEnableNotificationsIfPresent() throws InterruptedException {
        if (!isDisplayed(com.automation.pages.MainNavPage.enableNotificationsTitle, 1500))
            return false;
        if (isDisplayed(com.automation.pages.MainNavPage.enableNotificationsLater, 500)) {
            tap(com.automation.pages.MainNavPage.enableNotificationsLater, 1500);
            Thread.sleep(500);
            return true;
        }
        if (isDisplayed(com.automation.pages.MainNavPage.enableNotificationsYesEnable, 500)) {
            tap(com.automation.pages.MainNavPage.enableNotificationsYesEnable, 1500);
            Thread.sleep(500);
            return true;
        }
        if (isDisplayed(com.automation.pages.MainNavPage.enableNotificationsCancel, 500)) {
            tap(com.automation.pages.MainNavPage.enableNotificationsCancel, 1500);
            Thread.sleep(500);
            return true;
        }
        return false;
    }

    /**
     * Wait for an element to appear and return it
     */
    public static WebElement waitForElement(String selector, int timeout) {
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofMillis(timeout));
        return driverWait.until(ExpectedConditions.visibilityOfElementLocated(parseSelector(selector)));
    }

    public static WebElement waitForElement(String selector) {
        return waitForElement(selector, 10000);
    }

    /** Default timeout (ms) when waiting for element to be visible before next step. */
    public static final int WAIT_VISIBLE_TIMEOUT_MS = 15_000;
    /** Short settle after tap (animation/transition). Use instead of long fixed sleeps to avoid flakiness. */
    public static final int SETTLE_AFTER_TAP_MS = 300;

    /**
     * Wait for element to be visible before proceeding. Use before every "next step" so we don't act until the element is there.
     * @return true when element is visible within timeout, false on timeout
     */
    public static boolean waitForVisible(String selector, int timeoutMs) {
        return isDisplayed(selector, timeoutMs);
    }

    /**
     * Wait until any of the given selectors is visible. Returns as soon as the first one appears (faster than fixed sleep).
     * Use after navigation or modal open so we proceed when the UI is ready without skipping.
     */
    public static boolean waitForVisibleAny(String[] selectors, int timeoutMs) throws InterruptedException {
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < deadline) {
            for (String sel : selectors) {
                if (isDisplayed(sel, 250)) return true;
            }
            Thread.sleep(150);
        }
        return false;
    }

    /** Wait for Trades list to be visible (after Apply or closing filters). Proceeds as soon as list appears, up to timeoutMs. */
    public static boolean waitForTradesListVisible(int timeoutMs) throws InterruptedException {
        return waitForVisibleAny(new String[] {
                com.automation.pages.MainNavPage.tradeRecommendationsHeader,
                com.automation.pages.MainNavPage.tradeCards,
                com.automation.pages.MainNavPage.anyMainTab
        }, timeoutMs);
    }

    /** Wait for Filters modal to be open. Proceeds as soon as Apply, Clear filters, or Advanced Filters is visible, up to timeoutMs. */
    public static boolean waitForFiltersModalOpen(int timeoutMs) throws InterruptedException {
        return waitForVisibleAny(new String[] {
                com.automation.pages.MainNavPage.filtersModalApply,
                com.automation.pages.MainNavPage.filtersModalClearFilters,
                com.automation.pages.MainNavPage.filtersModalAdvancedFilters
        }, timeoutMs);
    }

    /**
     * Close the Filters modal if open (same as closeTradesFiltersModalIfOpen).
     * Works for any section (Trades, Trending, News, Opinion, Advisor) — modal chrome is shared.
     */
    public static boolean closeFiltersModalIfOpen() throws InterruptedException {
        return closeTradesFiltersModalIfOpen();
    }

    /**
     * Ensure Filters modal is closed (Apply/Clear no longer visible). Use for Trending, News, Opinion, Advisor
     * before opening filters again. Does not assert section-specific content.
     */
    public static void ensureFiltersModalClosed() throws InterruptedException {
        for (int attempt = 0; attempt < 4; attempt++) {
            boolean modalOpen = isDisplayed(com.automation.pages.MainNavPage.filtersModalApply, 500)
                    || isDisplayed(com.automation.pages.MainNavPage.filtersModalClearFilters, 500);
            if (!modalOpen) return;
            closeFiltersModalIfOpen();
            safeSleep(SETTLE_AFTER_TAP_MS);
        }
    }

    /**
     * Tap the Apply button in the Filters modal without ensuring instrument type (for News, Trending, Opinion, Advisor).
     * @return true if Apply was visible and tapped, false otherwise
     */
    public static boolean tapApplyFiltersModalOnly() throws InterruptedException {
        if (!isDisplayed(com.automation.pages.MainNavPage.filtersModalApply, 1000))
            return false;
        tap(com.automation.pages.MainNavPage.filtersModalApply, 2000);
        safeSleep(SETTLE_AFTER_TAP_MS);
        return true;
    }

    /**
     * In the open Filters modal: tap Clear filters (to enable/show all options), then Apply, so the section shows all values.
     * Use after filter tests in Trades, Trending, News, or Opinions to leave the section in a "show all" state.
     * @return true if Apply was tapped (modal closed), false otherwise
     */
    public static boolean clearFiltersAndApply() throws InterruptedException {
        if (isDisplayed(com.automation.pages.MainNavPage.filtersModalClearFilters, 1500)) {
            tap(com.automation.pages.MainNavPage.filtersModalClearFilters, 2000);
            safeSleep(SETTLE_AFTER_TAP_MS);
        }
        boolean applied = tapApplyFiltersModalOnly();
        if (applied) safeSleep(800);
        return applied;
    }

    /**
     * Tap the Filters button if visible (same selectors as Trades). Use on any tab that has a Filters control.
     * @return true if Filters was found and tapped, false otherwise
     */
    public static boolean tapFiltersButtonIfVisible() throws InterruptedException {
        return tapTradesFiltersIfVisible();
    }

    /** True when the trade detail overlay/sheet is open (scrim or back button visible). Use to require detail content when on detail. */
    public static boolean isOnTradeDetailScreen() {
        return isDisplayed(com.automation.pages.MainNavPage.scrimOverlay, 600)
                || isDisplayed("//android.widget.Button[contains(@content-desc, \"Back\")]", 600)
                || isDisplayed("//*[@content-desc=\"Back\" or contains(@content-desc, \"Back\")]", 600);
    }

    /**
     * Require element to be visible before continuing. Fails the test (throws) if not visible within timeout.
     * Use at the start of a test or before a step so the test does not continue until the element is visible.
     */
    public static void requireVisible(String selector, int timeoutMs) {
        if (!waitForVisible(selector, timeoutMs)) {
            throw new AssertionError("Required element not visible within " + timeoutMs + "ms: " + selector);
        }
    }

    /** Require element visible with default timeout (15s). */
    public static void requireVisible(String selector) {
        requireVisible(selector, WAIT_VISIBLE_TIMEOUT_MS);
    }

    /**
     * Wait for element to be visible, then tap it. Does not tap until the element is visible (or timeout).
     * @return true if element became visible and was tapped, false if timeout before visible
     */
    public static boolean waitForVisibleThenTap(String selector, int timeoutMs) {
        if (!waitForVisible(selector, timeoutMs))
            return false;
        try {
            tap(selector, Math.min(timeoutMs, 10000));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean waitForVisibleThenTap(String selector) {
        return waitForVisibleThenTap(selector, WAIT_VISIBLE_TIMEOUT_MS);
    }

    /**
     * Wait until any of the given selectors is visible, then tap the first one that appears.
     * Tries each selector in order; returns true if any wait+tap succeeded. Use for Get OTP / multi-locator buttons.
     */
    public static boolean waitForVisibleThenTapAny(String[] selectors, int timeoutMs) {
        for (String sel : selectors) {
            if (waitForVisibleThenTap(sel, timeoutMs)) return true;
        }
        return false;
    }

    /**
     * Scroll the Filters modal until the given element is visible (e.g. Posted On / Personalise options below the fold).
     * Call after expanding Advanced Filters. Uses scrollUp() to bring lower content into view.
     * @param selector element to find (e.g. filterOptionPostedToday, filterOptionWatchlistedStocks)
     * @param maxScrolls max number of scrolls (default 4)
     * @return true if element became visible, false otherwise
     */
    public static boolean scrollFiltersModalUntilVisible(String selector, int maxScrolls) throws InterruptedException {
        for (int i = 0; i < maxScrolls; i++) {
            if (isDisplayed(selector, 600)) return true;
            scrollUp();
            Thread.sleep(300);
        }
        return isDisplayed(selector, 500);
    }

    public static boolean scrollFiltersModalUntilVisible(String selector) throws InterruptedException {
        return scrollFiltersModalUntilVisible(selector, 4);
    }

    /**
     * Scroll down on screen using W3C Actions (touch swipe)
     */
    public static void scrollDown() {
        AndroidDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(
                finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), centerX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    /**
     * Scroll up on screen using W3C Actions (touch swipe)
     */
    public static void scrollUp() {
        AndroidDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int startY = (int) (size.height * 0.2);
        int endY = (int) (size.height * 0.8);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(
                finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), centerX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    /**
     * Take a screenshot and save to ./screenshots/
     */
    public static String takeScreenshot(String filename) {
        return takeScreenshotInDir("", filename);
    }

    /**
     * Take a screenshot and save to ./screenshots/[subdir]/[filename].png.
     * Use subdir (e.g. test class simple name) to organize screenshots per test class
     * so they can be used to expand test cases (review UI state after each test).
     * Creates subdir if it does not exist.
     *
     * @param subdir  Optional subfolder (e.g. "TradesTest"); use "" for root.
     * @param filename Base filename without extension (e.g. "TRADES_001_PASS")
     * @return Absolute path of saved file, or null on failure (non-fatal).
     */
    public static String takeScreenshotInDir(String subdir, String filename) {
        try {
            AndroidDriver driver = DriverManager.getDriver();
            File screenshotDir = subdir == null || subdir.isEmpty()
                    ? new File("./screenshots")
                    : new File("./screenshots", subdir);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }
            String safeName = (filename == null ? "screenshot" : filename)
                    .replaceAll("[^a-zA-Z0-9_.-]", "_");
            if (safeName.length() > 120) {
                safeName = safeName.substring(0, 120);
            }
            File srcFile = driver.getScreenshotAs(OutputType.FILE);
            Path destPath = Paths.get(screenshotDir.getPath(), safeName + ".png");
            Files.copy(srcFile.toPath(), destPath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            String absolutePath = destPath.toAbsolutePath().toString();
            System.out.println("📸 Screenshot: " + (subdir.isEmpty() ? "" : subdir + "/") + safeName + ".png");
            return absolutePath;
        } catch (Exception e) {
            String msg = e.getMessage() != null ? e.getMessage() : e.toString();
            if (msg.contains("instrumentation process is not running")) {
                System.out.println("⚠️ Screenshot '" + filename + "' failed (non-fatal): UiAutomator2 instrumentation not running (emulator/Appium may need restart)");
            } else {
                System.out.println("⚠️ Screenshot '" + filename + "' failed (non-fatal): " + msg);
            }
            return null;
        }
    }

    /**
     * Speed-run mode: when system property speedRun=true or env RUN_FAST is set,
     * long waits are capped so the suite runs faster without changing test logic.
     */
    public static long effectiveWaitMs(long requestedMs) {
        if (requestedMs <= 0) return 0;
        boolean fast = "true".equalsIgnoreCase(System.getProperty("speedRun", ""))
                || "true".equalsIgnoreCase(System.getenv("RUN_FAST"));
        if (!fast) return requestedMs;
        if (requestedMs >= 30_000) return 5_000;   // e.g. 1 min -> 5 s
        if (requestedMs >= 10_000) return 3_000;
        if (requestedMs >= 5_000) return 2_000;
        if (requestedMs >= 3_000) return 1_500;
        if (requestedMs >= 2_000) return 1_000;
        if (requestedMs >= 1_000) return 500;
        return requestedMs;
    }

    /**
     * Sleep that tolerates brief interrupts (e.g. from TestNG timeout thread).
     * Sleeps in chunks; on InterruptedException retries remaining time so typing/login isn't aborted.
     */
    public static void safeSleep(long ms) {
        long remaining = ms;
        int chunkMs = 200;
        while (remaining > 0) {
            try {
                long sleep = Math.min(chunkMs, remaining);
                Thread.sleep(sleep);
                remaining -= sleep;
            } catch (InterruptedException e) {
                remaining -= chunkMs;
                if (remaining <= 0) break;
                Thread.currentThread().interrupt(); // restore flag for caller
            }
        }
    }

    /**
     * Wait for specified milliseconds (respects speedRun / RUN_FAST for shorter runs).
     * Named 'pause' to avoid shadowing Object.wait()
     */
    public static void pause(int ms) throws InterruptedException {
        long effective = effectiveWaitMs(ms);
        if (effective != ms && ms >= 5000) {
            System.out.println("   ⏱️ Speed run: " + ms + " ms -> " + effective + " ms");
        }
        Thread.sleep(effective);
    }

    /** @deprecated Use {@link #pause(int)} instead */
    @Deprecated
    public static void wait(int ms) throws InterruptedException {
        pause(ms);
    }

    /**
     * Go back (Android back button)
     */
    public static void goBack() {
        AndroidDriver driver = DriverManager.getDriver();
        driver.navigate().back();
    }

    /**
     * Hide keyboard if visible
     */
    public static void hideKeyboard() {
        try {
            AndroidDriver driver = DriverManager.getDriver();
            driver.hideKeyboard();
        } catch (Exception ignored) {
            // Keyboard wasn't visible
        }
    }

    /**
     * Complete full onboarding flow (Language Selection → Get Started → Proceed)
     * Includes short stabilization delay to avoid UiAutomator2 instrumentation crash on first find.
     */
    public static void completeOnboarding() throws InterruptedException {
        // Let the screen settle before first find (reduces instrumentation crash on Flutter)
        wait(1200);
        // Wait for onboarding screen: English or Get Started visible
        boolean isOnboarding = waitForVisible(OnboardingPage.englishButton, 10000)
                || waitForVisible(OnboardingPage.englishButtonFallback, 10000);

        if (!isOnboarding) {
            boolean isGetStarted = waitForVisible(OnboardingPage.getStartedButton, 10000)
                    || waitForVisible(OnboardingPage.getStartedButtonXPath, 2000)
                    || waitForVisible(OnboardingPage.getStartedButtonFallback, 10000);

            if (isGetStarted) {
                System.out.println("ℹ️ Found \"Get Started\" screen directly. Proceeding...");
            } else {
                System.out.println("ℹ️ Onboarding elements not found - assuming already onboarded/logged in");
                return;
            }
        }

        // 1. Wait for English button to be visible, then tap
        if (waitForVisibleThenTap(OnboardingPage.englishButton, 10000)) {
            System.out.println("✅ Tapped English button (AccessID).");
        } else if (waitForVisibleThenTap(OnboardingPage.englishButtonFallback, 10000)) {
            System.out.println("✅ Tapped English button (Fallback).");
        }

        wait(600);

        // 2. Wait for Get Started to be visible, then tap (accessibility id first, then xpath fallbacks)
        if (waitForVisibleThenTap(OnboardingPage.getStartedButton, 10000)) {
            System.out.println("✅ Tapped Get Started button (AccessID).");
        } else if (waitForVisibleThenTap(OnboardingPage.getStartedButtonXPath, 10000)) {
            System.out.println("✅ Tapped Get Started button (XPath).");
        } else if (waitForVisibleThenTap(OnboardingPage.getStartedButtonFallback, 10000)) {
            System.out.println("✅ Tapped Get Started button (Fallback).");
        } else {
            System.out.println("⚠️ \"Get Started\" button NOT found after language selection!");
        }

        wait(600);

        // 3. Wait for Proceed to be visible, then tap
        if (waitForVisibleThenTap(OnboardingPage.proceedButton, 10000)) {
            System.out.println("✅ Tapped Proceed button.");
        } else if (waitForVisibleThenTap(OnboardingPage.proceedButtonFallback, 10000)) {
            System.out.println("✅ Tapped Proceed button (Fallback).");
        }

        wait(1200);
        System.out.println("✅ Onboarding flow check complete");
    }

    /**
     * Step verification helper — logs step description and takes a screenshot.
     * Never throws; screenshot failure is non-fatal.
     */
    public static void step(String stepName, String description) {
        System.out.println("\n🔹 STEP: " + stepName + " - " + description);
        String safeName = (stepName + "_" + description)
                .replaceAll("[^a-zA-Z0-9]", "_")
                .toLowerCase();
        if (safeName.length() > 50) {
            safeName = safeName.substring(0, 50);
        }
        try {
            takeScreenshot(safeName);
        } catch (Exception e) {
            System.out.println("⚠️ Step screenshot failed (non-fatal): " + e.getMessage());
        }
    }
}

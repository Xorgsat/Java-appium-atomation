package com.automation.helpers;

import com.automation.config.Capabilities;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * Driver Helper - Manages AndroidDriver connection
 * Converted from tests/helpers/driver.js
 */
public class DriverManager {

    private static volatile AndroidDriver driver = null;

    // App package name — used for terminateApp / activateApp
    public static final String APP_PACKAGE = "com.finosauras.finosauras";

    private static final int INIT_RETRY_COUNT = 2;
    private static final int INIT_RETRY_DELAY_MS = 10_000;

    /**
     * Initialize the driver and launch the app.
     * Retries up to INIT_RETRY_COUNT times to handle "instrumentation not running" timing issues.
     */
    public static synchronized AndroidDriver initDriver() throws InterruptedException {
        if (driver != null) {
            System.out.println("⚠️ Driver already initialized. Reusing existing session.");
            return driver;
        }
        Exception lastException = null;
        for (int attempt = 1; attempt <= INIT_RETRY_COUNT; attempt++) {
            try {
                if (attempt > 1) {
                    System.out.println("🔄 Retrying driver init (attempt " + attempt + "/" + INIT_RETRY_COUNT + ") after " + (INIT_RETRY_DELAY_MS / 1000) + "s...");
                    Thread.sleep(INIT_RETRY_DELAY_MS);
                }
                System.out.println("📡 Creating Appium session... If this hangs: check Appium is running and device is connected.");
                driver = new AndroidDriver(Capabilities.getServerUrl(), Capabilities.getCapabilities());
                break;
            } catch (Exception e) {
                lastException = e;
                if (driver != null) {
                    try { driver.quit(); } catch (Exception ignored) { }
                    driver = null;
                }
                if (attempt == INIT_RETRY_COUNT) {
                    throw lastException instanceof RuntimeException ? (RuntimeException) lastException
                            : new RuntimeException(lastException.getMessage(), lastException);
                }
                System.out.println("⚠️ Driver init attempt " + attempt + " failed: " + e.getMessage());
            }
        }

        // Wait for splash screen to start and begin dismissing (many apps need 5–6s)
        Thread.sleep(5500);

        return driver;
    }

    /**
     * Get the current driver instance
     */
    public static synchronized AndroidDriver getDriver() {
        if (driver == null) {
            throw new RuntimeException("Driver not initialized. Call initDriver() first.");
        }
        return driver;
    }

    /**
     * Terminate (close) the app without destroying the Appium session.
     */
    public static void terminateApp() {
        if (driver != null) {
            try {
                System.out.println("📴 Terminating app (keeping Appium session alive)...");
                driver.terminateApp(APP_PACKAGE);
                System.out.println("✅ App terminated");
            } catch (Exception e) {
                System.out.println("⚠️ terminateApp failed: " + e.getMessage());
            }
        }
    }

    /**
     * Sends the app to background (Home key) without closing it.
     * Use with bringAppToForeground() to test resume/background behaviour without killing the app.
     */
    public static void sendAppToBackground() {
        if (driver != null) {
            try {
                driver.pressKey(new KeyEvent(AndroidKey.HOME));
                Thread.sleep(400);
            } catch (Exception e) {
                System.out.println("⚠️ sendAppToBackground failed: " + e.getMessage());
            }
        }
    }

    /**
     * Brings the app to foreground without terminating it.
     * Use after sendAppToBackground() to avoid closing the app during tests.
     */
    public static void bringAppToForeground() throws InterruptedException {
        if (driver != null) {
            try {
                driver.activateApp(APP_PACKAGE);
                Thread.sleep(1500);
            } catch (Exception e) {
                System.out.println("⚠️ bringAppToForeground failed: " + e.getMessage());
            }
        }
    }

    /**
     * Activates the app (brings to foreground). Does NOT terminate first — app stays in memory.
     * For a full cold restart use terminateApp() then bringAppToForeground() (avoid in tests if possible).
     */
    public static void activateApp() throws InterruptedException {
        if (driver != null) {
            bringAppToForeground();
        }
    }

    /**
     * Whether our app is currently in the foreground. Use to avoid pressing Back when we're already in the app (Back at root can exit the app).
     */
    public static boolean isAppInForeground() {
        if (driver == null) return false;
        try {
            String pkg = driver.getCurrentPackage();
            return APP_PACKAGE.equals(pkg);
        } catch (Exception e) {
            return false;
        }
    }

    /** Wait and retry getCurrentPackage up to 2 times (avoids quitting session too soon after launch). */
    private static String getCurrentPackageWithRetry(int waitMsBetweenTries) throws InterruptedException {
        Exception last = null;
        for (int i = 0; i < 2; i++) {
            if (i > 0) Thread.sleep(waitMsBetweenTries);
            try {
                return driver.getCurrentPackage();
            } catch (Exception e) {
                last = e;
            }
        }
        if (last != null && last instanceof RuntimeException) throw (RuntimeException) last;
        throw last != null ? new RuntimeException(last.getMessage(), last) : new RuntimeException("getCurrentPackage failed");
    }

    /**
     * Ensure the app is actually running in the foreground.
     * If driver was null, init then explicitly launch/activate the app so we don't wait for splash with app closed.
     * If not in foreground, try activateApp. If that fails, create a fresh session.
     */
    public static void ensureAppRunning() throws InterruptedException {
        if (driver == null) {
            initDriver();
            System.out.println("📱 Launching app (activateApp)...");
            activateApp();
            Thread.sleep(2000);
            return;
        }

        try {
            // Short settle so we don't check foreground the instant after PreFlight launch (avoids quit → exit → relaunch)
            Thread.sleep(1500);
            String currentApp = getCurrentPackageWithRetry(5000);
            System.out.println("📋 Current foreground app: " + currentApp);

            if (!APP_PACKAGE.equals(currentApp)) {
                System.out.println("⚠️ Saras app is NOT in foreground, activating...");
                activateApp();

                String afterActivate = getCurrentPackageWithRetry(3000);
                if (!APP_PACKAGE.equals(afterActivate)) {
                    System.out.println("❌ activateApp did not bring the app to foreground. Re-creating session...");
                    driver.quit();
                    driver = null;
                    initDriver();
                }
            } else {
                System.out.println("✅ Saras app is already in foreground");
            }
        } catch (Exception e) {
            System.out.println("⚠️ ensureAppRunning check failed: " + e.getMessage() + ". Re-creating session...");
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
            driver = null;
            runAdbRecoveryOnDevice();
            try {
                initDriver();
            } catch (Exception initEx) {
                System.out.println("⚠️ First initDriver() failed: " + initEx.getMessage() + ". Retrying once...");
                try {
                    Thread.sleep(3000);
                    initDriver();
                } catch (Exception retryEx) {
                    throw new RuntimeException("Session died and could not re-create driver: " + retryEx.getMessage(), retryEx);
                }
            }
        }
    }

    /**
     * Run ADB recovery on the device so a new Appium session can attach cleanly:
     * force-stop UiAutomator2 server processes and launch the app.
     * Uses ANDROID_HOME for adb path and ADB_DEVICE (default emulator-5554) for device.
     * Failures are logged but not thrown so recovery can still try initDriver().
     */
    private static void runAdbRecoveryOnDevice() {
        String adb = "adb";
        String androidHome = System.getenv("ANDROID_HOME");
        if (androidHome != null && !androidHome.isEmpty()) {
            String sep = System.getProperty("file.separator", "/");
            String adbName = (System.getProperty("os.name", "").toLowerCase().contains("win")) ? "adb.exe" : "adb";
            adb = androidHome.replaceAll("/$|\\\\$", "") + sep + "platform-tools" + sep + adbName;
        }
        String device = System.getenv("ADB_DEVICE");
        if (device == null || device.isEmpty()) {
            device = "emulator-5554";
        }
        String[] forceStopPackages = {
                "io.appium.uiautomator2.server",
                "io.appium.uiautomator2.server.test",
                "io.appium.settings"
        };
        System.out.println("🔧 [Recovery] Running ADB recovery on device " + device + " (force-stop UIA2, launch app)...");
        try {
            for (String pkg : forceStopPackages) {
                ProcessBuilder pb = new ProcessBuilder(adb, "-s", device, "shell", "am", "force-stop", pkg);
                pb.redirectErrorStream(true);
                Process p = pb.start();
                p.waitFor(5, TimeUnit.SECONDS);
            }
            ProcessBuilder launch = new ProcessBuilder(adb, "-s", device, "shell", "am", "start",
                    "-n", APP_PACKAGE + "/.MainActivity");
            launch.redirectErrorStream(true);
            Process p = launch.start();
            p.waitFor(5, TimeUnit.SECONDS);
            System.out.println("✅ [Recovery] ADB recovery completed.");
            Thread.sleep(1500);
        } catch (IOException e) {
            System.out.println("⚠️ [Recovery] ADB not available or device not found: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("⚠️ [Recovery] ADB recovery interrupted.");
        } catch (Exception e) {
            System.out.println("⚠️ [Recovery] ADB recovery failed (non-fatal): " + e.getMessage());
        }
    }

    /**
     * Called when we already know UiAutomator2 instrumentation has crashed (e.g. from a failed command).
     * Runs ADB recovery on the device (force-stop UIA2, launch app), then quits the dead session and
     * creates a new driver so subsequent tests/suites can run.
     * Call this before rethrowing the instrumentation-dead exception so the next test gets a live session.
     */
    public static void recoverFromInstrumentationCrash() {
        synchronized (DriverManager.class) {
            if (driver != null) {
                try {
                    driver.quit();
                } catch (Exception ignored) {
                    // Session already dead; quit may also fail
                }
                driver = null;
            }
            runAdbRecoveryOnDevice();
            try {
                initDriver();
                System.out.println("✅ Session recreated after UiAutomator2 crash; next tests will use new session.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Recovery interrupted: " + e.getMessage(), e);
            } catch (Exception e) {
                throw new RuntimeException("Could not recreate session after UiAutomator2 crash: " + e.getMessage(), e);
            }
        }
    }

    /**
     * Recover from a UiAutomator2 crash by recreating the session.
     * Returns true if recovery was needed, false if session was healthy.
     */
    public static boolean recoverSession() throws InterruptedException {
        if (driver == null) {
            initDriver();
            return true;
        }

        try {
            // Quick health check
            driver.manage().window().getSize();
            return false; // Session is healthy
        } catch (Exception e) {
            System.out.println("🔄 UiAutomator2 crashed, recovering session: " + e.getMessage());
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
            driver = null;
            runAdbRecoveryOnDevice();
            initDriver();
            return true;
        }
    }

    /**
     * Close the driver session entirely (final cleanup)
     */
    public static synchronized void closeDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("⚠️ Error during driver.quit(): " + e.getMessage());
            } finally {
                driver = null;
            }
        }
    }
}

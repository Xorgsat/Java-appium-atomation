package com.automation.config;

import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;

/**
 * Appium Capabilities Configuration
 * Modify these settings based on your device and app
 *
 * HEADLESS MODE: For CI/CD or headless testing, use an emulator with
 * -no-window flag or use Android's headless mode.
 */
public class Capabilities {

    private static final boolean IS_HEADLESS = "true".equalsIgnoreCase(System.getenv("HEADLESS"))
            || "true".equalsIgnoreCase(System.getProperty("headless"));

    /** When true, app is not reinstalled/reset each session — reduces "instrumentation process is not running" crashes. Use for MCP or when app keeps launching and closing. */
    private static final boolean NO_RESET = "true".equalsIgnoreCase(System.getenv("NO_RESET"))
            || "1".equals(System.getenv("NO_RESET"))
            || "true".equalsIgnoreCase(System.getProperty("noReset"))
            || "1".equals(System.getProperty("noReset"))
            || "true".equalsIgnoreCase(System.getenv("MCP_MODE"))
            || "1".equals(System.getProperty("MCP_MODE"));

    /**
     * Get Appium capabilities based on mode (headed/headless).
     */
    public static UiAutomator2Options getCapabilities() {
        UiAutomator2Options options = new UiAutomator2Options();

        // Common capabilities
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android Emulator");
        // APP_PATH env var > app.path system property > fallback default
        String appPath = System.getenv("APP_PATH");
        if (appPath == null) {
            appPath = System.getProperty("app.path", "C:/Users/Abcom/Downloads/app-prod-debug.apk");
        }
        options.setApp(appPath);

        // Performance settings
        options.setNewCommandTimeout(java.time.Duration.ofSeconds(300));
        options.setAutoGrantPermissions(true);
        options.setAdbExecTimeout(java.time.Duration.ofMillis(60000));

        // Flutter-specific settings
        options.setCapability("appium:disableWindowAnimation", false);
        options.setCapability("appium:snapshotMaxDepth", 62);

        // W3C Actions for better touch handling
        options.setCapability("appium:w3cAction", true);

        // Reset: NO_RESET=true or noReset=true or MCP_MODE=true keeps app state and reduces instrumentation crashes
        options.setNoReset(NO_RESET);

        // Skip settings that trigger POST /appium/settings immediately after session start;
        // they can fail with "instrumentation process is not running" if the device server
        // is not ready yet. Remove these two if you see that error; session creation is more reliable without them.
        // options.setCapability("appium:settings[ignoreUnimportantViews]", true);
        // options.setCapability("appium:settings[allowInvisibleElements]", true);

        // Headless-specific settings
        if (IS_HEADLESS) {
            options.setCapability("appium:isHeadless", true);
            options.setFullReset(false);
            options.setCapability("appium:skipServerInstallation", true);
            options.setCapability("appium:skipDeviceInitialization", true);
        }

        return options;
    }

    /**
     * Get the Appium server URL
     */
    public static URL getServerUrl() {
        String host = System.getenv("APPIUM_HOST") != null ? System.getenv("APPIUM_HOST") : "127.0.0.1";
        String port = System.getenv("APPIUM_PORT") != null ? System.getenv("APPIUM_PORT") : "4723";
        String basePath = System.getenv("APPIUM_BASE_PATH") != null ? System.getenv("APPIUM_BASE_PATH") : "/";

        try {
            return new URL("http://" + host + ":" + port + basePath);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL", e);
        }
    }

    public static boolean isHeadless() {
        return IS_HEADLESS;
    }

    /**
     * Print environment info
     */
    public static void printInfo() {
        System.out.println("📱 Mode: " + (IS_HEADLESS ? "HEADLESS" : "HEADED"));
        System.out.println("🔌 Appium: " + getServerUrl());
        if (NO_RESET) System.out.println("📌 No reset: app not reinstalled per session (reduces instrumentation crashes)");
    }
}

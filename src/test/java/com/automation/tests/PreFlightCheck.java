package com.automation.tests;

import com.automation.helpers.DriverManager;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

/**
 * Runs once per suite: verifies Appium and device are available.
 * If driver cannot be created, fails immediately with a clear message so the run
 * does not appear "stuck at the beginning" or run hundreds of tests as SKIP.
 * Listed first in suite XML so this runs before any tab/e2e tests.
 */
public class PreFlightCheck {

    @BeforeSuite(alwaysRun = true)
    public void verifyDriverCanStart() throws InterruptedException {
        System.out.println("[DEBUG] Pre-flight: checking Appium server and device...");
        try {
            DriverManager.initDriver();
            System.out.println("[DEBUG] Pre-flight: session created. Keeping session alive so app stays open for first test class.");
        } catch (Throwable t) {
            String msg = t.getMessage() != null ? t.getMessage() : t.getClass().getSimpleName();
            throw new RuntimeException(
                "Cannot start driver — tests cannot reach login or any step. " +
                "Ensure (1) Appium server is running and (2) Android emulator/device is booted and visible (adb devices). " +
                "Then re-run. Original error: " + msg,
                t
            );
        }
    }

    @Test(priority = 0, description = "Pre-flight placeholder so BeforeSuite runs")
    public void preFlightPlaceholder() {
        // No-op; @BeforeSuite does the real work.
    }
}

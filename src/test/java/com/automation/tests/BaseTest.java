package com.automation.tests;

import com.automation.helpers.DebugSteps;
import com.automation.helpers.DriverManager;
import com.automation.helpers.SharedSetup;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

/**
 * Base Test Class
 * Provides common setup/teardown for all test classes.
 * Extend this class instead of duplicating driver init logic.
 *
 * By default uses SharedSetup.setupWithAuth() which handles:
 * - Driver initialization
 * - Onboarding flow
 * - Login + OTP
 * - Profile setup
 * - Dashboard verification
 *
 * Override setupTest() for custom setup (e.g., tests that don't need auth).
 */
public class BaseTest {

    /**
     * Called before any test in the class.
     * Override this in subclasses for custom setup behavior.
     */
    @BeforeClass(alwaysRun = true)
    public void setupTest() throws InterruptedException {
        DebugSteps.logStep(0, "Setup: auth and dashboard verification");
        SharedSetup.setupWithAuth();
        DebugSteps.logStep(0, "Setup complete - ready for test");
    }

    /**
     * Called after all tests in the class have run.
     * Override this in subclasses for custom teardown behavior.
     */
    @AfterClass(alwaysRun = true)
    public void teardownTest() {
        DebugSteps.logStep(0, "Teardown: destroying session");
        SharedSetup.teardown();
    }

    /**
     * Convenience: get the driver from DriverManager.
     * Avoids repeating DriverManager.getDriver() in every test.
     */
    protected io.appium.java_client.android.AndroidDriver getDriver() {
        return DriverManager.getDriver();
    }
}

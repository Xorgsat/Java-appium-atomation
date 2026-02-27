package com.automation.tests;

import com.automation.helpers.DriverManager;
import com.automation.helpers.SharedSetup;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

/**
 * Base for tests that need the app launched without performing login.
 * Use for Onboarding, Login screen validation, and other pre-auth flows.
 * Maps to manual E2E cases that start from "first open" or "login screen".
 */
public class BaseTestNoAuth {

    @BeforeClass(alwaysRun = true)
    public void setupTest() throws InterruptedException {
        DriverManager.ensureAppRunning();
    }

    @AfterClass(alwaysRun = true)
    public void teardownTest() {
        SharedSetup.teardown();
    }

    protected io.appium.java_client.android.AndroidDriver getDriver() {
        return DriverManager.getDriver();
    }
}

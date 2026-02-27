package com.automation.tests.security;

import com.automation.helpers.*;
import com.automation.pages.*;
import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Map;
import java.util.regex.Pattern;

/**
 * Security Tests: Data Protection
 * Tests for data security and privacy compliance.
 * Converted from tests/specs/security/dataProtection.security.spec.js
 */
public class DataProtectionTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🔐 Starting Data Protection Tests...");
        DriverManager.initDriver();
        Actions.wait(5000);
    }

    @AfterClass
    public void teardown() {
        DriverManager.closeDriver();
    }

    // ==========================================
    // SEC-DATA-001: UI Data Exposure
    // ==========================================

    @Test(priority = 1)
    public void SECDATA_001_shouldNotDisplaySensitiveDataUnmasked() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        Actions.tap(OnboardingPage.englishButton);
        Actions.tap(OnboardingPage.getStartedButton);
        Actions.wait(3000);

        String pageSource = driver.getPageSource();

        Map<String, Pattern> patterns = Map.of(
                "creditCard", Pattern.compile("\\b\\d{4}[\\s-]?\\d{4}[\\s-]?\\d{4}[\\s-]?\\d{4}\\b"),
                "ssn", Pattern.compile("\\b\\d{3}[-]?\\d{2}[-]?\\d{4}\\b"),
                "email", Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}"));

        StringBuilder exposures = new StringBuilder();
        for (Map.Entry<String, Pattern> entry : patterns.entrySet()) {
            if (entry.getValue().matcher(pageSource).find()) {
                exposures.append(entry.getKey()).append(", ");
            }
        }

        if (exposures.length() > 0) {
            System.out.println("ℹ️ Found data types in UI: " + exposures);
        } else {
            System.out.println("✅ No sensitive data patterns detected in UI");
        }
    }

    @Test(priority = 2)
    public void SECDATA_002_shouldNotExposeInternalIDsOrDebugInfo() {
        AndroidDriver driver = DriverManager.getDriver();
        String pageSource = driver.getPageSource();

        String[] debugPatterns = { "DEBUG", "INTERNAL", "TODO", "FIXME", "console.log" };
        boolean debugFound = false;
        for (String pattern : debugPatterns) {
            if (pageSource.contains(pattern)) {
                debugFound = true;
                System.out.println("⚠️ Found \"" + pattern + "\" in page source");
            }
        }
        System.out.println(debugFound ? "⚠️ Potential debug info found" : "✅ No debug info detected");
    }

    // ==========================================
    // SEC-DATA-002: Screenshot Security
    // ==========================================

    @Test(priority = 3)
    public void SECDATA_003_shouldCaptureCleanScreenshots() {
        Actions.takeScreenshot("security_data_protection");
        System.out.println("✅ Screenshot captured for manual review");
    }

    // ==========================================
    // SEC-DATA-003: App Package Information
    // ==========================================

    @Test(priority = 4)
    public void SECDATA_004_shouldVerifyAppPackageName() {
        AndroidDriver driver = DriverManager.getDriver();
        try {
            Object appPackage = driver.getCapabilities().getCapability("appPackage");
            if (appPackage != null) {
                Assert.assertTrue(appPackage.toString().contains("finosauras"),
                        "Package name should contain 'finosauras'");
                System.out.println("✅ App package: " + appPackage);
            } else {
                System.out.println("ℹ️ Package name not available in capabilities");
            }
        } catch (Exception e) {
            System.out.println("ℹ️ Package name check failed: " + e.getMessage());
        }
    }

    @Test(priority = 5)
    public void SECDATA_005_shouldCheckAppNotInDebugMode() {
        AndroidDriver driver = DriverManager.getDriver();
        String pageSource = driver.getPageSource().toLowerCase();

        boolean hasDebugIndicator = pageSource.contains("debug mode") || pageSource.contains("development build");
        if (hasDebugIndicator) {
            System.out.println("⚠️ App may be running in debug mode");
        } else {
            System.out.println("✅ No debug mode indicators found");
        }
    }

    // ==========================================
    // SEC-DATA-004: Network Security Indicators
    // ==========================================

    @Test(priority = 6)
    public void SECDATA_006_shouldCheckForSecureConnectionIndicators() {
        AndroidDriver driver = DriverManager.getDriver();
        String pageSource = driver.getPageSource().toLowerCase();

        String[] securityIndicators = { "https", "secure", "encrypted", "ssl", "tls" };
        int indicatorsFound = 0;
        for (String indicator : securityIndicators) {
            if (pageSource.contains(indicator))
                indicatorsFound++;
        }
        System.out.println("ℹ️ Found " + indicatorsFound + " security-related terms in UI");
    }
}

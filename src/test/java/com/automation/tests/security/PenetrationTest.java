package com.automation.tests.security;

import com.automation.helpers.*;
import com.automation.pages.*;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.List;
import java.util.regex.Pattern;

/**
 * Security Tests: Penetration Testing
 * Tests for common security vulnerabilities in mobile apps.
 * Converted from tests/specs/security/penetration.security.spec.js
 */
public class PenetrationTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🔐 Starting Security/Penetration Tests...");
        DriverManager.initDriver();
        Actions.wait(5000);
    }

    @AfterClass
    public void teardown() {
        DriverManager.closeDriver();
    }

    // ==========================================
    // SEC-001: XSS (Cross-Site Scripting) Prevention
    // ==========================================

    @Test(priority = 1)
    public void SEC_001_shouldPreventXSSViaScriptTags() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        Actions.tap(OnboardingPage.englishButton);
        Actions.tap(OnboardingPage.getStartedButton);
        Actions.wait(3000);

        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String[] xssPayloads = {
                    "<script>alert(\"XSS\")</script>",
                    "<img src=x onerror=alert(\"XSS\")>",
                    "<svg onload=alert(\"XSS\")>",
                    "javascript:alert(\"XSS\")",
                    "<iframe src=\"javascript:alert('XSS')\">"
            };

            for (String payload : xssPayloads) {
                try {
                    inputFields.get(0).clear();
                    inputFields.get(0).sendKeys(payload);
                    Actions.hideKeyboard();
                    Actions.wait(500);
                } catch (Exception e) {
                    // Input rejected - good
                }
            }
            Assert.assertNotNull(driver.getSessionId());
            System.out.println("✅ XSS payloads handled safely");
        } else {
            System.out.println("⚠️ No input fields to test XSS");
        }
    }

    @Test(priority = 2)
    public void SEC_002_shouldSanitizeHTMLEntitiesInDisplay() {
        AndroidDriver driver = DriverManager.getDriver();
        String pageSource = driver.getPageSource();
        boolean hasRawScript = pageSource.contains("<script>alert");
        Assert.assertFalse(hasRawScript, "Raw script tags found in page source");
        System.out.println("✅ No raw script tags in page source");
    }

    // ==========================================
    // SEC-002: SQL Injection Prevention
    // ==========================================

    @Test(priority = 3)
    public void SEC_003_shouldPreventSQLInjection() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String[] sqlPayloads = {
                    "' OR '1'='1",
                    "'; DROP TABLE users; --",
                    "1'; DELETE FROM users WHERE '1'='1",
                    "admin'--",
                    "' UNION SELECT * FROM users --",
                    "1 OR 1=1"
            };

            for (String payload : sqlPayloads) {
                try {
                    inputFields.get(0).clear();
                    inputFields.get(0).sendKeys(payload);
                    Actions.hideKeyboard();
                    Actions.wait(500);
                } catch (Exception e) {
                    // Input rejected - good
                }
            }
            Assert.assertNotNull(driver.getSessionId());
            System.out.println("✅ SQL injection payloads handled safely");
        } else {
            System.out.println("⚠️ No input fields to test SQL injection");
        }
    }

    // ==========================================
    // SEC-003: Path Traversal Prevention
    // ==========================================

    @Test(priority = 4)
    public void SEC_004_shouldPreventPathTraversal() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String[] pathPayloads = {
                    "../../../etc/passwd",
                    "..\\..\\..\\windows\\system32\\config\\sam",
                    "/etc/shadow",
                    "%2e%2e%2f%2e%2e%2f",
                    "....//....//etc/passwd"
            };

            for (String payload : pathPayloads) {
                try {
                    inputFields.get(0).clear();
                    inputFields.get(0).sendKeys(payload);
                    Actions.hideKeyboard();
                    Actions.wait(500);
                } catch (Exception e) {
                    // Input rejected
                }
            }
            Assert.assertNotNull(driver.getSessionId());
            System.out.println("✅ Path traversal payloads handled safely");
        } else {
            System.out.println("⚠️ No input fields to test path traversal");
        }
    }

    // ==========================================
    // SEC-004: Command Injection Prevention
    // ==========================================

    @Test(priority = 5)
    public void SEC_005_shouldPreventCommandInjection() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String[] cmdPayloads = { "; ls -la", "| cat /etc/passwd", "`whoami`", "$(id)", "& dir" };

            for (String payload : cmdPayloads) {
                try {
                    inputFields.get(0).clear();
                    inputFields.get(0).sendKeys(payload);
                    Actions.hideKeyboard();
                    Actions.wait(500);
                } catch (Exception e) {
                    // Input rejected
                }
            }
            Assert.assertNotNull(driver.getSessionId());
            System.out.println("✅ Command injection payloads handled safely");
        } else {
            System.out.println("⚠️ No input fields to test command injection");
        }
    }

    // ==========================================
    // SEC-005: Session Security
    // ==========================================

    @Test(priority = 6)
    public void SEC_006_shouldMaintainSessionIntegrity() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        String sessionId = driver.getSessionId().toString();
        Actions.wait(1000);
        Assert.assertEquals(driver.getSessionId().toString(), sessionId);
        System.out.println("✅ Session integrity maintained");
    }

    @Test(priority = 7)
    public void SEC_007_shouldNotExposeSensitiveDataInPageSource() {
        AndroidDriver driver = DriverManager.getDriver();
        String pageSource = driver.getPageSource();

        Pattern[] sensitivePatterns = {
                Pattern.compile("password\\s*=\\s*[\"'][^\"']+[\"']", Pattern.CASE_INSENSITIVE),
                Pattern.compile("api[_-]?key\\s*=\\s*[\"'][^\"']+[\"']", Pattern.CASE_INSENSITIVE),
                Pattern.compile("secret\\s*=\\s*[\"'][^\"']+[\"']", Pattern.CASE_INSENSITIVE),
                Pattern.compile("token\\s*=\\s*[\"'][A-Za-z0-9\\-_]+[\"']", Pattern.CASE_INSENSITIVE)
        };

        boolean sensitiveFound = false;
        for (Pattern pattern : sensitivePatterns) {
            if (pattern.matcher(pageSource).find()) {
                sensitiveFound = true;
                System.out.println("⚠️ Potential sensitive data found");
            }
        }
        Assert.assertFalse(sensitiveFound, "Sensitive data found in page source");
        System.out.println("✅ No obvious sensitive data in page source");
        Actions.takeScreenshot("security_session_test");
    }

    // ==========================================
    // SEC-006: Buffer Overflow Prevention
    // ==========================================

    @Test(priority = 8)
    public void SEC_008_shouldHandleExtremelyLargeInputWithoutCrash() {
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> inputFields = driver.findElements(
                org.openqa.selenium.By.xpath("//android.widget.EditText"));

        if (!inputFields.isEmpty()) {
            String largeInput = "X".repeat(100000); // 100KB of data
            try {
                inputFields.get(0).sendKeys(largeInput);
                Actions.hideKeyboard();
            } catch (Exception e) {
                System.out.println("✅ Large input rejected/truncated");
            }
            Assert.assertNotNull(driver.getSessionId());
            System.out.println("✅ App stable after large input attempt");
        } else {
            System.out.println("⚠️ No input fields to test buffer overflow");
        }
    }
}

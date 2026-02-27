package com.automation.tests;

import com.automation.helpers.Actions;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Listener for structured reporting and screenshot-on-failure.
 *
 * Wire in testng.xml:
 * <listeners>
 * <listener class-name="com.automation.tests.TestListener"/>
 * </listeners>
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("\n▶️  STARTING: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        long durationMs = result.getEndMillis() - result.getStartMillis();
        System.out.println("✅ PASSED: " + result.getMethod().getMethodName()
                + " (" + durationMs + "ms)");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        long durationMs = result.getEndMillis() - result.getStartMillis();
        System.out.println("❌ FAILED: " + result.getMethod().getMethodName()
                + " (" + durationMs + "ms)");
        System.out.println("   Reason: " + result.getThrowable().getMessage());

        // Auto-capture screenshot on failure
        try {
            String screenshotName = "FAIL_" + result.getMethod().getMethodName();
            Actions.takeScreenshot(screenshotName);
            System.out.println("📸 Screenshot saved: " + screenshotName);
        } catch (Exception e) {
            System.out.println("⚠️  Could not capture failure screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⏭️  SKIPPED: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            System.out.println("   Reason: " + result.getThrowable().getMessage());
        }
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🧪 SUITE START: " + context.getName());
        System.out.println("=".repeat(60));
    }

    @Override
    public void onFinish(ITestContext context) {
        int passed = context.getPassedTests().size();
        int failed = context.getFailedTests().size();
        int skipped = context.getSkippedTests().size();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 SUITE RESULTS: " + context.getName());
        System.out.println("   Passed:  " + passed);
        System.out.println("   Failed:  " + failed);
        System.out.println("   Skipped: " + skipped);
        System.out.println("   Total:   " + (passed + failed + skipped));
        System.out.println("=".repeat(60));
    }
}

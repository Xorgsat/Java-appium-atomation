package com.automation.listeners;

import com.automation.helpers.DebugSteps;
import com.automation.helpers.DriverManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Industry-standard debug listener for all suites (positive, negative, smoke, regression).
 * Logs test start/pass/fail/skip with timestamp and duration; on failure captures
 * full context (screenshot, page source snippet, exception + stack) via DebugSteps.
 * Add to all testng suite files alongside existing listeners.
 */
public class DebugListener implements ITestListener {

    /** Only attempt session recovery once per run to avoid recreating driver on every skipped test. */
    private static boolean instrumentationRecoveryAttempted = false;

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS").withZone(ZoneId.systemDefault());

    @Override
    public void onStart(ITestContext context) {
        System.out.println("[DEBUG] ========== SUITE START ========== " + context.getName() + " [" + FMT.format(Instant.now()) + "]");
    }

    @Override
    public void onFinish(ITestContext context) {
        int passed = context.getPassedTests().size();
        int failed = context.getFailedTests().size();
        int skipped = context.getSkippedTests().size();
        System.out.println("[DEBUG] ========== SUITE END ========== " + context.getName()
                + " | Passed: " + passed + " | Failed: " + failed + " | Skipped: " + skipped
                + " | Total: " + (passed + failed + skipped) + " [" + FMT.format(Instant.now()) + "]");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String cls = result.getTestClass().getRealClass().getSimpleName();
        String method = result.getMethod().getMethodName();
        System.out.println("[DEBUG] [TEST_START] " + cls + "#" + method + " [" + FMT.format(Instant.now()) + "]");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        long durationMs = result.getEndMillis() - result.getStartMillis();
        String cls = result.getTestClass().getRealClass().getSimpleName();
        String method = result.getMethod().getMethodName();
        System.out.println("[DEBUG] [TEST_PASS] " + cls + "#" + method + " | duration=" + durationMs + "ms [" + FMT.format(Instant.now()) + "]");
    }

    private static boolean isInstrumentationDead(Throwable t) {
        if (t == null) return false;
        String msg = t.getMessage();
        if (msg != null && (msg.contains("instrumentation") && (msg.contains("not running") || msg.contains("crashed"))
                || msg.contains("cannot be proxied to UiAutomator2") || msg.contains("Session/instrumentation dead")))
            return true;
        return isInstrumentationDead(t.getCause());
    }

    private static void tryRecoverIfInstrumentationDead(ITestResult result) {
        if (instrumentationRecoveryAttempted || !isInstrumentationDead(result.getThrowable())) return;
        instrumentationRecoveryAttempted = true;
        try {
            System.out.println("[DEBUG] UiAutomator2 instrumentation dead detected — recreating session for remaining tests.");
            DriverManager.recoverFromInstrumentationCrash();
        } catch (Exception e) {
            System.out.println("[DEBUG] Recovery failed (non-fatal): " + e.getMessage());
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        long durationMs = result.getEndMillis() - result.getStartMillis();
        String cls = result.getTestClass().getRealClass().getSimpleName();
        String method = result.getMethod().getMethodName();
        Throwable t = result.getThrowable();
        System.out.println("[DEBUG] [TEST_FAIL] " + cls + "#" + method + " | duration=" + durationMs + "ms | " + (t != null ? t.getMessage() : "") + " [" + FMT.format(Instant.now()) + "]");
        tryRecoverIfInstrumentationDead(result);
        DebugSteps.captureFailureContext(cls, method, t);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        long durationMs = result.getEndMillis() - result.getStartMillis();
        String cls = result.getTestClass().getRealClass().getSimpleName();
        String method = result.getMethod().getMethodName();
        Throwable t = result.getThrowable();
        System.out.println("[DEBUG] [TEST_SKIP] " + cls + "#" + method + " | duration=" + durationMs + "ms" + (t != null ? " | " + t.getMessage() : "") + " [" + FMT.format(Instant.now()) + "]");
        tryRecoverIfInstrumentationDead(result);
        DebugSteps.captureSkipContext(cls, method, t);
    }
}

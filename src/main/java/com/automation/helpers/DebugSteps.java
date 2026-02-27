package com.automation.helpers;

import io.appium.java_client.android.AndroidDriver;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Industry-standard debug steps for all test types (positive, negative, smoke, regression).
 * Use in tests for step logging; used by DebugListener for failure/skip capture.
 */
public final class DebugSteps {

    private static final DateTimeFormatter TIMESTAMP_FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS").withZone(ZoneId.systemDefault());
    private static final int PAGE_SOURCE_SNIPPET_LEN = 4000;

    /**
     * Log a numbered step with timestamp. Use in test methods for traceability.
     * Format: [DEBUG] [STEP n] [timestamp] description
     */
    public static void logStep(int stepNumber, String description) {
        logStep(stepNumber, description, false);
    }

    /**
     * Log a numbered step and optionally take a screenshot (e.g. for critical steps).
     */
    public static void logStep(int stepNumber, String description, boolean takeScreenshot) {
        String ts = TIMESTAMP_FMT.format(Instant.now());
        System.out.println("[DEBUG] [STEP " + stepNumber + "] [" + ts + "] " + description);
        if (takeScreenshot) {
            try {
                String safe = "step_" + stepNumber + "_" + description.replaceAll("[^a-zA-Z0-9]", "_");
                if (safe.length() > 80) safe = safe.substring(0, 80);
                Actions.takeScreenshot("debug/" + safe);
            } catch (Exception e) {
                System.out.println("[DEBUG] Step screenshot skipped: " + e.getMessage());
            }
        }
    }

    /**
     * Log test phase (Given/When/Then style). Example: logPhase("Given", "user is on Trades tab");
     */
    public static void logPhase(String phase, String description) {
        String ts = TIMESTAMP_FMT.format(Instant.now());
        System.out.println("[DEBUG] [" + phase + "] [" + ts + "] " + description);
    }

    /**
     * Capture full failure context: screenshot, page source snippet, exception + stack.
     * Writes to ./debug/failures/ and logs to console. Safe to call when driver is null or dead.
     */
    public static void captureFailureContext(String testClass, String testMethod, Throwable throwable) {
        String ts = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss").withZone(ZoneId.systemDefault()).format(Instant.now());
        String label = testClass + "_" + testMethod + "_" + ts;
        String safeLabel = label.replaceAll("[^a-zA-Z0-9_-]", "_");

        // 1. Log to console (always)
        System.err.println("[DEBUG] ========== FAILURE CONTEXT ==========");
        System.err.println("[DEBUG] Test: " + testClass + "#" + testMethod);
        System.err.println("[DEBUG] Time: " + TIMESTAMP_FMT.format(Instant.now()));
        if (throwable != null) {
            System.err.println("[DEBUG] Exception: " + throwable.getClass().getSimpleName() + ": " + throwable.getMessage());
            StringWriter sw = new StringWriter();
            throwable.printStackTrace(new PrintWriter(sw));
            System.err.println("[DEBUG] Stack trace:\n" + sw.toString());
        }
        System.err.println("[DEBUG] =====================================");

        // 2. Write to debug/failures/
        try {
            Path dir = Paths.get("debug", "failures");
            Files.createDirectories(dir);

            StringBuilder report = new StringBuilder();
            report.append("Test: ").append(testClass).append("#").append(testMethod).append("\n");
            report.append("Time: ").append(TIMESTAMP_FMT.format(Instant.now())).append("\n\n");
            if (throwable != null) {
                report.append("Exception: ").append(throwable.getClass().getName()).append("\n");
                report.append("Message: ").append(throwable.getMessage()).append("\n\n");
                StringWriter sw = new StringWriter();
                throwable.printStackTrace(new PrintWriter(sw));
                report.append("Stack trace:\n").append(sw.toString()).append("\n\n");
            }

            AndroidDriver driver = null;
            try {
                driver = DriverManager.getDriver();
            } catch (Exception ignored) {
            }
            if (driver != null) {
                try {
                    String pageSource = driver.getPageSource();
                    String snippet = pageSource == null ? "(null)" : pageSource;
                    if (snippet.length() > PAGE_SOURCE_SNIPPET_LEN) {
                        snippet = snippet.substring(0, PAGE_SOURCE_SNIPPET_LEN) + "\n... [truncated]";
                    }
                    report.append("--- Page source snippet ---\n").append(snippet).append("\n");
                } catch (Exception e) {
                    report.append("Page source: capture failed - ").append(e.getMessage()).append("\n");
                }
                try {
                    String screenshotPath = Actions.takeScreenshotInDir("debug/failures", "FAIL_" + safeLabel);
                    report.append("\nScreenshot: ").append(screenshotPath != null ? screenshotPath : "failed").append("\n");
                } catch (Exception e) {
                    report.append("Screenshot: ").append(e.getMessage()).append("\n");
                }
            } else {
                report.append("Driver: not available (session not initialized or dead).\n");
            }

            Path reportPath = dir.resolve(safeLabel + ".txt");
            Files.write(reportPath, report.toString().getBytes(StandardCharsets.UTF_8));
            System.err.println("[DEBUG] Failure report written: " + reportPath.toAbsolutePath());
        } catch (Exception e) {
            System.err.println("[DEBUG] Could not write failure report: " + e.getMessage());
        }
    }

    /**
     * Capture skip context (screenshot + reason). Safe when driver is null.
     */
    public static void captureSkipContext(String testClass, String testMethod, Throwable throwable) {
        String ts = TIMESTAMP_FMT.format(Instant.now());
        System.out.println("[DEBUG] [SKIP] [" + ts + "] " + testClass + "#" + testMethod
                + (throwable != null ? " | Reason: " + throwable.getMessage() : ""));
        try {
            AndroidDriver driver = DriverManager.getDriver();
            if (driver != null) {
                Actions.takeScreenshotInDir("debug/skips", "SKIP_" + testClass + "_" + testMethod);
            }
        } catch (Exception ignored) {
        }
    }
}

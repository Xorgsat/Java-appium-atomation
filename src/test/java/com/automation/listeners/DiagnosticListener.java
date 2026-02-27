package com.automation.listeners;

import com.automation.helpers.DriverManager;
import com.automation.helpers.diagnostic.*;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

/**
 * Full diagnostic run: capture elements + screenshot per test (step 1 = start, step 2 = end),
 * detect screen, track navigation, log crashes, continue on failure. Generates final report on finish.
 */
public class DiagnosticListener implements ITestListener {

    private static final String RUN_ID = LocalDateTime.now(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

    @Override
    public void onStart(ITestContext context) {
        DiagnosticRunContext.init(RUN_ID);
        System.out.println("[Diagnostic] Run ID: " + RUN_ID + " | ExecutionRun/" + RUN_ID);
    }

    @Override
    public void onFinish(ITestContext context) {
        DiagnosticReportGenerator.generateAll(RUN_ID);
        System.out.println("[Diagnostic] Report generated under ExecutionRun/" + RUN_ID);
        DiagnosticRunContext.reset();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = getTestName(result);
        DiagnosticRunContext.getInstance().addExecutionEntry(testName, System.currentTimeMillis(), "START");
        String screen = captureStep(RUN_ID, testName, 1);
        if (screen == null) {
            handlePossibleCrash(testName, "after test start");
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = getTestName(result);
        DiagnosticRunContext.getInstance().incrementPassed();
        DiagnosticRunContext.getInstance().addExecutionEntry(testName, System.currentTimeMillis(), "PASS");
        String screen = captureStep(RUN_ID, testName, 2);
        if (screen == null) {
            handlePossibleCrash(testName, "after test success");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = getTestName(result);
        DiagnosticRunContext.getInstance().incrementFailed();
        DiagnosticRunContext.getInstance().addExecutionEntry(testName, System.currentTimeMillis(), "FAIL");
        String previousScreen = captureStep(RUN_ID, testName, 2);
        if (previousScreen == null) {
            handlePossibleCrash(testName, "after test failure");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = getTestName(result);
        DiagnosticRunContext.getInstance().incrementSkipped();
        DiagnosticRunContext.getInstance().addExecutionEntry(testName, System.currentTimeMillis(), "SKIP");
        String screen = captureStep(RUN_ID, testName, 2);
        if (screen == null) {
            handlePossibleCrash(testName, "after test skip");
        }
    }

    private static String getTestName(ITestResult result) {
        return result.getTestClass().getRealClass().getSimpleName() + "_" + result.getMethod().getMethodName();
    }

    private static String captureStep(String runId, String testName, int stepNumber) {
        try {
            return DiagnosticCapture.capture(runId, testName, stepNumber);
        } catch (Exception e) {
            System.err.println("[Diagnostic] Capture failed: " + e.getMessage());
            return null;
        }
    }

    private static void handlePossibleCrash(String testName, String when) {
        DiagnosticRunContext ctx = DiagnosticRunContext.getInstance();
        ctx.addCrash(testName, "unknown");
        System.err.println("[Diagnostic] APP_CRASH or session lost " + when + " for " + testName + ". Attempting relaunch once.");
        try {
            DriverManager.recoverSession();
        } catch (Exception e) {
            System.err.println("[Diagnostic] Relaunch failed: " + e.getMessage());
        }
    }
}

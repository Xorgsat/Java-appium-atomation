package com.automation.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.automation.helpers.Actions;
import com.automation.helpers.ElementDiscoveryHelper;
import com.automation.helpers.VisualHelper;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;

/**
 * Test Listener for ExtentReports
 * Generates HTML report with screenshots for visual verification
 */
public class TestListener implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/target/extent-report.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Flutter App Automation Report");
            spark.config().setReportName("Test Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java", System.getProperty("java.version"));
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    /** Class name for screenshot subfolder (e.g. TradesTest, DashboardTest). */
    private static String getClassFolder(ITestResult result) {
        Class<?> clazz = result.getTestClass().getRealClass();
        return clazz != null ? clazz.getSimpleName() : "Tests";
    }

    /** Take screenshot and capture page elements after every test. Saves to screenshots/ and element_dumps/ for coverage expansion. */
    private void captureScreenshotAfterTest(ITestResult result, String status) {
        String classFolder = getClassFolder(result);
        String methodName = result.getMethod().getMethodName();
        String filename = methodName + "_" + status;
        try {
            String screenshotPath = Actions.takeScreenshotInDir(classFolder, filename);
            if (screenshotPath != null && VisualHelper.isValidScreenshot(screenshotPath)) {
                test.get().addScreenCaptureFromPath(new File(screenshotPath).getAbsolutePath());
            }
        } catch (Exception e) {
            test.get().log(Status.INFO, "Screenshot skipped: " + e.getMessage());
        }
        try {
            ElementDiscoveryHelper.captureElementsForTest(classFolder, filename);
        } catch (Exception e) {
            test.get().log(Status.INFO, "Element capture skipped: " + e.getMessage());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed");
        captureScreenshotAfterTest(result, "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test Failed: " + (result.getThrowable() != null ? result.getThrowable().getMessage() : ""));
        captureScreenshotAfterTest(result, "FAIL");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test Skipped: " + (result.getThrowable() != null ? result.getThrowable().getMessage() : ""));
        captureScreenshotAfterTest(result, "SKIP");
    }
}

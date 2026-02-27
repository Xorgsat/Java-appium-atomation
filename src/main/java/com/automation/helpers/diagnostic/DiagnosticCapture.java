package com.automation.helpers.diagnostic;

import com.automation.helpers.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Captures for each step: full element list (JSON), screenshot, screen identity.
 * Writes to ExecutionRun/runId/TestName/screenshots/ and element_logs/.
 */
public final class DiagnosticCapture {

    private static final int MAX_TEXT_LENGTH = 500;
    private static final Pattern NODE_PATTERN = Pattern.compile(
            "<(android\\.\\w+(?:\\.\\w+)*)\\s+([^>]*)/?>",
            Pattern.DOTALL
    );
    private static final Pattern ATTR_PATTERN = Pattern.compile(
            "\\s(content-desc|resource-id|text|clickable|enabled|displayed)=\"([^\"]*)\""
    );

    /**
     * Capture screenshot and element log for this step. Detects screen, writes JSON and PNG.
     * Updates DiagnosticRunContext. Returns detected screen name, or null if driver/session invalid (caller may log crash).
     */
    public static String capture(String runId, String testName, int stepNumber) {
        AndroidDriver driver = null;
        try {
            driver = DriverManager.getDriver();
        } catch (Exception e) {
            return null;
        }
        if (driver == null) return null;
        try {
            String currentPackage = driver.getCurrentPackage();
            if (!DriverManager.APP_PACKAGE.equals(currentPackage)) {
                return null; // wrong package -> caller logs crash
            }
        } catch (Exception e) {
            return null; // session lost
        }

        String timestamp = DateTimeFormatter.ISO_INSTANT.format(Instant.now()).replace(":", "-");
        String screenName = ScreenDetector.detect(driver);
        String pageSource;
        try {
            pageSource = driver.getPageSource();
        } catch (Exception e) {
            pageSource = "";
        }
        List<DiagnosticRunContext.ElementRecord> elements = parsePageSourceToElements(pageSource);
        DiagnosticRunContext ctx = DiagnosticRunContext.getInstance();
        if (ctx != null) {
            ctx.appendNavigation(testName, screenName);
            ctx.addElements(screenName, elements);
        }

        String safeTestName = safeFileName(testName);
        Path testDir = Paths.get("ExecutionRun", runId, safeTestName);
        Path screenshotsDir = testDir.resolve("screenshots");
        Path elementLogsDir = testDir.resolve("element_logs");
        try {
            Files.createDirectories(screenshotsDir);
            Files.createDirectories(elementLogsDir);
        } catch (Exception e) {
            System.err.println("DiagnosticCapture: could not create dirs: " + e.getMessage());
            return screenName;
        }

        String screenshotFileName = safeFileName(testName + "_" + screenName + "_" + stepNumber + "_" + timestamp + ".png");
        String screenshotPath = null;
        try {
            Path destPath = screenshotsDir.resolve(screenshotFileName);
            File srcFile = driver.getScreenshotAs(OutputType.FILE);
            if (srcFile != null && srcFile.exists()) {
                Files.copy(srcFile.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);
                screenshotPath = destPath.toAbsolutePath().toString();
            }
        } catch (Exception e) {
            System.err.println("DiagnosticCapture: screenshot failed: " + e.getMessage());
        }
        if (ctx != null && screenshotPath != null) {
            ctx.addScreenshot(testName, screenName, stepNumber, timestamp, screenshotPath);
        }

        String json = buildElementJson(testName, screenName, timestamp, elements);
        String elementFileName = testName + "_" + screenName + "_" + stepNumber + "_" + timestamp + ".json";
        try {
            Path jsonPath = elementLogsDir.resolve(safeFileName(elementFileName));
            Files.write(jsonPath, json.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            System.err.println("DiagnosticCapture: element log write failed: " + e.getMessage());
        }
        return screenName;
    }

    private static List<DiagnosticRunContext.ElementRecord> parsePageSourceToElements(String source) {
        List<DiagnosticRunContext.ElementRecord> list = new ArrayList<>();
        if (source == null || source.isEmpty()) return list;
        Matcher nodeMatcher = NODE_PATTERN.matcher(source);
        while (nodeMatcher.find()) {
            String tag = nodeMatcher.group(1);
            String attrs = nodeMatcher.group(2);
            String contentDesc = "";
            String resourceId = "";
            String text = "";
            boolean clickable = false;
            boolean enabled = true;
            boolean displayed = true;
            Matcher attrMatcher = ATTR_PATTERN.matcher(attrs);
            while (attrMatcher.find()) {
                String key = attrMatcher.group(1);
                String val = attrMatcher.group(2);
                switch (key) {
                    case "content-desc":
                        contentDesc = truncate(val);
                        break;
                    case "resource-id":
                        resourceId = truncate(val);
                        break;
                    case "text":
                        text = truncate(val);
                        break;
                    case "clickable":
                        clickable = "true".equalsIgnoreCase(val);
                        break;
                    case "enabled":
                        enabled = "true".equalsIgnoreCase(val);
                        break;
                    case "displayed":
                        displayed = "true".equalsIgnoreCase(val);
                        break;
                    default:
                        break;
                }
            }
            String type = tag.substring(tag.lastIndexOf('.') + 1);
            list.add(new DiagnosticRunContext.ElementRecord(type, text, contentDesc, resourceId, enabled, displayed, clickable));
        }
        return list;
    }

    private static String truncate(String s) {
        if (s == null) return "";
        if (s.length() <= MAX_TEXT_LENGTH) return s;
        return s.substring(0, MAX_TEXT_LENGTH) + "...";
    }

    private static String buildElementJson(String testName, String screenName, String timestamp, List<DiagnosticRunContext.ElementRecord> elements) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n  \"testName\": \"").append(escapeJson(testName)).append("\",\n");
        sb.append("  \"screenName\": \"").append(escapeJson(screenName)).append("\",\n");
        sb.append("  \"timestamp\": \"").append(escapeJson(timestamp)).append("\",\n");
        sb.append("  \"elements\": [\n");
        for (int i = 0; i < elements.size(); i++) {
            DiagnosticRunContext.ElementRecord e = elements.get(i);
            sb.append("    {\n");
            sb.append("      \"type\": \"").append(escapeJson(e.type)).append("\",\n");
            sb.append("      \"text\": \"").append(escapeJson(e.text)).append("\",\n");
            sb.append("      \"accessibilityId\": \"").append(escapeJson(e.accessibilityId)).append("\",\n");
            sb.append("      \"resourceId\": \"").append(escapeJson(e.resourceId)).append("\",\n");
            sb.append("      \"enabled\": ").append(e.enabled).append(",\n");
            sb.append("      \"displayed\": ").append(e.displayed).append(",\n");
            sb.append("      \"clickable\": ").append(e.clickable).append("\n");
            sb.append("    }");
            if (i < elements.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("  ]\n}\n");
        return sb.toString();
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }

    private static String safeFileName(String name) {
        if (name == null) return "unknown";
        return name.replaceAll("[^a-zA-Z0-9_.-]", "_");
    }
}

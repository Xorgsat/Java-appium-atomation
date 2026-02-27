package com.automation.helpers;

import io.appium.java_client.android.AndroidDriver;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Captures testable elements from the current page (content-desc, resource-id, text)
 * so we know exactly what to test and can increase coverage.
 * Saves to element_dumps/&lt;classFolder&gt;/&lt;methodName&gt;_elements.txt
 */
public final class ElementDiscoveryHelper {

    private static final String ELEMENT_DUMPS_DIR = "element_dumps";
    private static final Pattern CONTENT_DESC = Pattern.compile("content-desc=\"([^\"]*)\"");
    private static final Pattern RESOURCE_ID = Pattern.compile("resource-id=\"([^\"]*)\"");
    private static final Pattern TEXT = Pattern.compile("text=\"([^\"]*)\"");
    private static final int MAX_ELEMENT_LENGTH = 200;

    /**
     * Capture all elements with content-desc, resource-id, or text from current page
     * and save to element_dumps/&lt;classFolder&gt;/&lt;methodName&gt;_elements.txt.
     * Non-fatal on failure (logs and returns).
     *
     * @param classFolder e.g. "TradesTest"
     * @param methodName  e.g. "TRADES_001_shouldVerifyTradesTabVisible_PASS"
     * @return path to written file, or null
     */
    public static String captureElementsForTest(String classFolder, String methodName) {
        try {
            AndroidDriver driver = DriverManager.getDriver();
            String source = driver.getPageSource();
            if (source == null || source.isEmpty()) {
                return null;
            }
            Set<String> lines = new LinkedHashSet<>();
            extractAttr(CONTENT_DESC, source, "content-desc", lines);
            extractAttr(RESOURCE_ID, source, "resource-id", lines);
            extractAttr(TEXT, source, "text", lines);
            if (lines.isEmpty()) {
                return null;
            }
            File root = new File(ELEMENT_DUMPS_DIR);
            File dir = classFolder == null || classFolder.isEmpty() ? root : new File(root, classFolder);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String safeName = (methodName == null ? "unknown" : methodName)
                    .replaceAll("[^a-zA-Z0-9_.-]", "_");
            if (safeName.length() > 100) {
                safeName = safeName.substring(0, 100);
            }
            Path outPath = Paths.get(dir.getPath(), safeName + "_elements.txt");
            List<String> header = new ArrayList<>();
            header.add("# Elements on this screen (content-desc, resource-id, text)");
            header.add("# Use this to add assertions or new test cases. Total: " + lines.size());
            header.add("");
            header.addAll(lines);
            Files.write(outPath, header, StandardCharsets.UTF_8);
            System.out.println("📋 Elements captured: " + outPath + " (" + lines.size() + " entries)");
            return outPath.toAbsolutePath().toString();
        } catch (Exception e) {
            System.out.println("⚠️ Element capture failed (non-fatal): " + e.getMessage());
            return null;
        }
    }

    private static void extractAttr(Pattern pattern, String source, String label, Set<String> out) {
        Matcher m = pattern.matcher(source);
        while (m.find()) {
            String value = m.group(1).trim();
            if (value.isEmpty()) continue;
            if (value.length() > MAX_ELEMENT_LENGTH) {
                value = value.substring(0, MAX_ELEMENT_LENGTH) + "...";
            }
            out.add(label + "=" + value);
        }
    }
}

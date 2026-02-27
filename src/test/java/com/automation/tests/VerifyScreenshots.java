package com.automation.tests;

import com.automation.helpers.VisualHelper;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class VerifyScreenshots {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       AUTOMATED VISUAL VERIFICATION    ");
        System.out.println("========================================");

        // 1. Check Report Existence
        String reportPath = System.getProperty("user.dir") + "/target/extent-report.html";
        File reportFile = new File(reportPath);
        if (reportFile.exists() && reportFile.length() > 0) {
            System.out.println("✅ Report Generated: " + reportPath + " (" + reportFile.length() + " bytes)");
        } else {
            System.out.println("❌ Report Missing or Empty: " + reportPath);
        }

        // 2. Scan and Verify Screenshots
        Path screenshotsDir = Paths.get("./screenshots");
        if (!Files.exists(screenshotsDir)) {
            System.out.println("❌ No ./screenshots directory found!");
            return;
        }

        try (Stream<Path> paths = Files.walk(screenshotsDir)) {
            long totalFiles = paths.filter(Files::isRegularFile).map(path -> {
                boolean valid = VisualHelper.isValidScreenshot(path.toString());
                String status = valid ? "✅ VALID" : "❌ INVALID";
                System.out.println(status + ": " + path.getFileName());
                return valid;
            }).count();

            System.out.println("----------------------------------------");
            System.out.println("Total Screenshots Processed: " + totalFiles);
        } catch (Exception e) {
            System.out.println("❌ Error scanning screenshots: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("========================================");
    }
}

package com.automation.tests;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;

/**
 * Sequential Test Runner — runs all tab tests with delays between suites
 * Java equivalent of run-all-tabs.js
 *
 * Usage: mvn exec:java -Dexec.mainClass="com.automation.tests.RunAllTabs"
 * Or: java -cp target/classes:target/test-classes
 * com.automation.tests.RunAllTabs
 */
public class RunAllTabs {

    private static final long DELAY_BETWEEN_SUITES = 10000; // 10 seconds
    private static final String HEADLESS = System.getenv("HEADLESS") != null ? System.getenv("HEADLESS") : "false";

    private static int totalPassed = 0;
    private static int totalFailed = 0;
    private static final StringBuilder resultsLog = new StringBuilder();

    public static void main(String[] args) {
        System.out.println("\n" + "*".repeat(60));
        System.out.println("🎯 E2E Test Runner - Sequential Execution (Java)");
        System.out.println("*".repeat(60) + "\n");

        System.out.println("Mode: " + ("false".equals(HEADLESS) ? "HEADED" : "HEADLESS"));
        System.out.println("Delay between suites: " + (DELAY_BETWEEN_SUITES / 1000) + "s\n");

        long startTime = System.currentTimeMillis();

        String[] suites = {
                "Trades", "Market", "News", "Opinion", "Advisors"
        };

        String[] testClasses = {
                "com.automation.tests.positive.TradesTest",
                "com.automation.tests.positive.MarketTest",
                "com.automation.tests.positive.NewsTest",
                "com.automation.tests.positive.OpinionTest",
                "com.automation.tests.positive.AdvisorsTest"
        };

        for (int i = 0; i < suites.length; i++) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("🚀 Running " + suites[i] + " Tests");
            System.out.println("=".repeat(60) + "\n");

            long suiteStart = System.currentTimeMillis();

            try {
                // Use Maven to run individual test class
                ProcessBuilder pb = new ProcessBuilder(
                        "cmd", "/c", "mvn", "test",
                        "-Dtest=" + testClasses[i],
                        "-Dsurefire.useFile=false");
                pb.directory(new File(System.getProperty("user.dir")));
                pb.inheritIO();
                Process process = pb.start();
                int exitCode = process.waitFor();

                long suiteDuration = System.currentTimeMillis() - suiteStart;
                String status = exitCode == 0 ? "✅" : "❌";
                String result = String.format("%s %s | %.2fs | exit=%d",
                        status, padRight(suites[i], 15),
                        suiteDuration / 1000.0, exitCode);
                resultsLog.append(result).append("\n");

                if (exitCode == 0)
                    totalPassed++;
                else
                    totalFailed++;

                System.out.println("\n" + result);

            } catch (Exception e) {
                totalFailed++;
                String result = "❌ " + padRight(suites[i], 15) + " | ERROR: " + e.getMessage();
                resultsLog.append(result).append("\n");
                System.out.println(result);
            }

            // Delay between suites (except after the last one)
            if (i < suites.length - 1) {
                System.out.println("\n⏰ Waiting " + (DELAY_BETWEEN_SUITES / 1000) + "s before next suite...\n");
                try {
                    Thread.sleep(DELAY_BETWEEN_SUITES);
                } catch (InterruptedException ignored) {
                }
            }
        }

        long totalDuration = System.currentTimeMillis() - startTime;

        // Print summary
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 TEST SUMMARY");
        System.out.println("=".repeat(60) + "\n");
        System.out.println(resultsLog);
        System.out.println("=".repeat(60));
        System.out.println("Total Suites: " + suites.length);
        System.out.println("Passed: " + totalPassed);
        System.out.println("Failed: " + totalFailed);
        System.out.printf("Pass Rate: %.2f%%%n", (totalPassed * 100.0 / suites.length));
        System.out.printf("Total Duration: %.2fs%n", totalDuration / 1000.0);
        System.out.println("=".repeat(60) + "\n");

        // Save results to file
        try {
            String resultsJson = String.format(
                    "{\n  \"timestamp\": \"%s\",\n  \"total\": %d,\n  \"passed\": %d,\n  \"failed\": %d,\n  \"duration\": \"%.2fs\"\n}",
                    LocalDateTime.now(), suites.length, totalPassed, totalFailed, totalDuration / 1000.0);
            Files.writeString(Paths.get("test-results.json"), resultsJson);
            System.out.println("📄 Results saved to: test-results.json\n");
        } catch (IOException e) {
            System.out.println("⚠️ Could not save results: " + e.getMessage());
        }

        System.exit(totalFailed > 0 ? 1 : 0);
    }

    private static String padRight(String s, int width) {
        return String.format("%-" + width + "s", s);
    }
}

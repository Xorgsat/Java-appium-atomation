package com.automation.helpers.diagnostic;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Generates final execution report, master element inventory, screen-wise grouping, screenshot index.
 */
public final class DiagnosticReportGenerator {

    public static void generateAll(String runId) {
        DiagnosticRunContext ctx = DiagnosticRunContext.getInstance();
        if (ctx == null) return;
        Path base = Paths.get("ExecutionRun", runId);
        try {
            Files.createDirectories(base);
        } catch (Exception e) {
            System.err.println("ReportGenerator: could not create base dir: " + e.getMessage());
            return;
        }
        writeExecutionReport(ctx, base);
        writeMasterElementInventory(ctx, base);
        writeScreenWiseElements(ctx, base);
        writeScreenshotIndex(ctx, base);
        writeCrashLog(ctx, base);
        writeNavigationFlows(ctx, base);
    }

    private static void writeExecutionReport(DiagnosticRunContext ctx, Path base) {
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("DIAGNOSTIC EXECUTION REPORT\n");
        sb.append("========================================\n\n");
        sb.append("Run ID: ").append(ctx.getRunId()).append("\n");
        sb.append("Run start: ").append(ctx.getRunStartTimestamp()).append("\n\n");
        sb.append("1. Total tests executed: ").append(ctx.getTotalTestsExecuted()).append("\n");
        sb.append("2. Passed: ").append(ctx.getTestsPassed()).append("\n");
        sb.append("3. Failed: ").append(ctx.getTestsFailed()).append("\n");
        sb.append("4. Skipped: ").append(ctx.getTestsSkipped()).append("\n\n");
        sb.append("5. Total unique screens discovered: ").append(ctx.getAllScreens().size()).append("\n");
        Set<String> uniqueElementKeys = ctx.getAllElements().stream()
                .map(DiagnosticRunContext.ElementRecord::dedupKey)
                .collect(Collectors.toSet());
        sb.append("6. Total unique elements discovered: ").append(uniqueElementKeys.size()).append("\n\n");
        Map<String, Integer> elemCount = ctx.getScreenElementCount();
        List<Map.Entry<String, Integer>> byElements = new ArrayList<>(elemCount.entrySet());
        byElements.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        sb.append("7. Screens with highest element count:\n");
        for (int i = 0; i < Math.min(10, byElements.size()); i++) {
            sb.append("   ").append(byElements.get(i).getKey()).append(": ").append(byElements.get(i).getValue()).append("\n");
        }
        sb.append("\n8. Screens visited most:\n");
        Map<String, Integer> visitCount = ctx.getScreenVisitCount();
        List<Map.Entry<String, Integer>> byVisits = new ArrayList<>(visitCount.entrySet());
        byVisits.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        for (int i = 0; i < Math.min(10, byVisits.size()); i++) {
            sb.append("   ").append(byVisits.get(i).getKey()).append(": ").append(byVisits.get(i).getValue()).append("\n");
        }
        sb.append("\n9. Crash count: ").append(ctx.getCrashEvents().size()).append("\n");
        long unknownCount = ctx.getNavigationFlows().values().stream()
                .flatMap(List::stream)
                .filter(s -> ScreenDetector.UNKNOWN_SCREEN.equals(s))
                .count();
        sb.append("10. Unknown screen occurrences: ").append(unknownCount).append("\n\n");
        sb.append("--- Execution order ---\n");
        for (DiagnosticRunContext.ExecutionEntry e : ctx.getExecutionOrder()) {
            sb.append(e.timestampMs).append(" | ").append(e.status).append(" | ").append(e.testName).append("\n");
        }
        try {
            Files.write(base.resolve("execution_report.txt"), sb.toString().getBytes(StandardCharsets.UTF_8));
            Files.write(base.resolve("execution_report.json"), buildReportJson(ctx, uniqueElementKeys).getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            System.err.println("ReportGenerator: write failed: " + e.getMessage());
        }
    }

    private static String buildReportJson(DiagnosticRunContext ctx, Set<String> uniqueElementKeys) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"runId\": \"").append(escape(ctx.getRunId())).append("\",\n");
        sb.append("  \"runStartTimestamp\": \"").append(escape(ctx.getRunStartTimestamp())).append("\",\n");
        sb.append("  \"totalTestsExecuted\": ").append(ctx.getTotalTestsExecuted()).append(",\n");
        sb.append("  \"passed\": ").append(ctx.getTestsPassed()).append(",\n");
        sb.append("  \"failed\": ").append(ctx.getTestsFailed()).append(",\n");
        sb.append("  \"skipped\": ").append(ctx.getTestsSkipped()).append(",\n");
        sb.append("  \"totalUniqueScreens\": ").append(ctx.getAllScreens().size()).append(",\n");
        sb.append("  \"totalUniqueElements\": ").append(uniqueElementKeys.size()).append(",\n");
        sb.append("  \"crashCount\": ").append(ctx.getCrashEvents().size()).append(",\n");
        long unknownCount = ctx.getNavigationFlows().values().stream()
                .flatMap(List::stream)
                .filter(s -> ScreenDetector.UNKNOWN_SCREEN.equals(s))
                .count();
        sb.append("  \"unknownScreenOccurrences\": ").append(unknownCount).append("\n");
        sb.append("}\n");
        return sb.toString();
    }

    private static void writeMasterElementInventory(DiagnosticRunContext ctx, Path base) {
        Map<String, DiagnosticRunContext.ElementRecord> byKey = new LinkedHashMap<>();
        for (DiagnosticRunContext.ElementRecord e : ctx.getAllElements()) {
            byKey.putIfAbsent(e.dedupKey(), e);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        List<DiagnosticRunContext.ElementRecord> unique = new ArrayList<>(byKey.values());
        for (int i = 0; i < unique.size(); i++) {
            DiagnosticRunContext.ElementRecord e = unique.get(i);
            sb.append("  {\"type\":\"").append(escape(e.type)).append("\",\"text\":\"").append(escape(e.text))
                    .append("\",\"accessibilityId\":\"").append(escape(e.accessibilityId))
                    .append("\",\"resourceId\":\"").append(escape(e.resourceId))
                    .append("\",\"enabled\":").append(e.enabled)
                    .append(",\"displayed\":").append(e.displayed)
                    .append(",\"clickable\":").append(e.clickable).append("}");
            if (i < unique.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]\n");
        try {
            Files.write(base.resolve("master_element_inventory.json"), sb.toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception ex) {
            System.err.println("ReportGenerator: master inventory write failed: " + ex.getMessage());
        }
    }

    private static void writeScreenWiseElements(DiagnosticRunContext ctx, Path base) {
        Map<String, List<DiagnosticRunContext.ElementRecord>> screenToElements = ctx.getScreenToElements();
        Map<String, List<DiagnosticRunContext.ElementRecord>> byScreenDedup = new LinkedHashMap<>();
        for (Map.Entry<String, List<DiagnosticRunContext.ElementRecord>> entry : screenToElements.entrySet()) {
            Set<String> keys = new LinkedHashSet<>();
            List<DiagnosticRunContext.ElementRecord> list = new ArrayList<>();
            for (DiagnosticRunContext.ElementRecord e : entry.getValue()) {
                if (keys.add(e.dedupKey())) list.add(e);
            }
            byScreenDedup.put(entry.getKey(), list);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        int screenIdx = 0;
        for (Map.Entry<String, List<DiagnosticRunContext.ElementRecord>> entry : byScreenDedup.entrySet()) {
            sb.append("  \"").append(escape(entry.getKey())).append("\": [\n");
            for (int i = 0; i < entry.getValue().size(); i++) {
                DiagnosticRunContext.ElementRecord e = entry.getValue().get(i);
                sb.append("    {\"type\":\"").append(escape(e.type)).append("\",\"text\":\"").append(escape(e.text))
                        .append("\",\"accessibilityId\":\"").append(escape(e.accessibilityId))
                        .append("\",\"resourceId\":\"").append(escape(e.resourceId))
                        .append("\",\"enabled\":").append(e.enabled)
                        .append(",\"displayed\":").append(e.displayed)
                        .append(",\"clickable\":").append(e.clickable).append("}");
                if (i < entry.getValue().size() - 1) sb.append(",");
                sb.append("\n");
            }
            sb.append("  ]");
            if (screenIdx < byScreenDedup.size() - 1) sb.append(",");
            sb.append("\n");
            screenIdx++;
        }
        sb.append("}\n");
        try {
            Files.write(base.resolve("screen_wise_elements.json"), sb.toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception ex) {
            System.err.println("ReportGenerator: screen-wise write failed: " + ex.getMessage());
        }
    }

    private static void writeScreenshotIndex(DiagnosticRunContext ctx, Path base) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        List<DiagnosticRunContext.ScreenshotEntry> list = ctx.getScreenshotIndex();
        for (int i = 0; i < list.size(); i++) {
            DiagnosticRunContext.ScreenshotEntry e = list.get(i);
            sb.append("  {\"testName\":\"").append(escape(e.testName)).append("\",\"screenName\":\"").append(escape(e.screenName))
                    .append("\",\"stepNumber\":").append(e.stepNumber)
                    .append(",\"timestamp\":\"").append(escape(e.timestamp))
                    .append("\",\"path\":\"").append(escape(e.path)).append("\"}");
            if (i < list.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]\n");
        try {
            Files.write(base.resolve("screenshot_index.json"), sb.toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception ex) {
            System.err.println("ReportGenerator: screenshot index write failed: " + ex.getMessage());
        }
    }

    private static void writeCrashLog(DiagnosticRunContext ctx, Path base) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        List<DiagnosticRunContext.CrashEvent> events = ctx.getCrashEvents();
        for (int i = 0; i < events.size(); i++) {
            DiagnosticRunContext.CrashEvent e = events.get(i);
            sb.append("  {\"event\": \"APP_CRASH\", \"testName\": \"").append(escape(e.testName))
                    .append("\", \"timestamp\": \"").append(e.timestampMs)
                    .append("\", \"previousScreen\": \"").append(escape(e.previousScreen)).append("\"}");
            if (i < events.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]\n");
        try {
            Files.write(base.resolve("crash_events.json"), sb.toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception ex) {
            System.err.println("ReportGenerator: crash log write failed: " + ex.getMessage());
        }
    }

    private static void writeNavigationFlows(DiagnosticRunContext ctx, Path base) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        int i = 0;
        for (Map.Entry<String, List<String>> entry : ctx.getNavigationFlows().entrySet()) {
            sb.append("  \"").append(escape(entry.getKey())).append("\": [");
            for (int j = 0; j < entry.getValue().size(); j++) {
                sb.append("\"").append(escape(entry.getValue().get(j))).append("\"");
                if (j < entry.getValue().size() - 1) sb.append(", ");
            }
            sb.append("]");
            if (i < ctx.getNavigationFlows().size() - 1) sb.append(",");
            sb.append("\n");
            i++;
        }
        sb.append("}\n");
        try {
            Files.write(base.resolve("navigation_flows.json"), sb.toString().getBytes(StandardCharsets.UTF_8));
        } catch (Exception ex) {
            System.err.println("ReportGenerator: navigation flows write failed: " + ex.getMessage());
        }
    }

    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
    }
}

package com.automation.helpers.diagnostic;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Holds all diagnostic run data for one execution: execution order, navigation flows,
 * crash events, screens discovered, elements (for dedup), screenshot index.
 * Thread-safe for parallel test execution.
 */
public final class DiagnosticRunContext {

    private static volatile DiagnosticRunContext instance;

    private final String runId;
    private final String runStartTimestamp;
    private final List<ExecutionEntry> executionOrder = new CopyOnWriteArrayList<>();
    private final Map<String, List<String>> navigationFlows = new ConcurrentHashMap<>();
    private final List<CrashEvent> crashEvents = new CopyOnWriteArrayList<>();
    private final Set<String> allScreens = ConcurrentHashMap.newKeySet();
    private final List<ElementRecord> allElements = new CopyOnWriteArrayList<>();
    private final Map<String, List<ElementRecord>> screenToElements = new ConcurrentHashMap<>();
    private final List<ScreenshotEntry> screenshotIndex = new CopyOnWriteArrayList<>();
    private final Map<String, Integer> screenVisitCount = new ConcurrentHashMap<>();
    private final Map<String, Integer> screenElementCount = new ConcurrentHashMap<>();
    private int testsPassed;
    private int testsFailed;
    private int testsSkipped;

    public DiagnosticRunContext(String runId) {
        this.runId = runId;
        this.runStartTimestamp = Instant.now().toString();
    }

    public static DiagnosticRunContext getInstance() {
        return instance;
    }

    public static void init(String runId) {
        instance = new DiagnosticRunContext(runId);
    }

    public static void reset() {
        instance = null;
    }

    public String getRunId() {
        return runId;
    }

    public String getRunStartTimestamp() {
        return runStartTimestamp;
    }

    public void addExecutionEntry(String testName, long timestampMs, String status) {
        executionOrder.add(new ExecutionEntry(testName, timestampMs, status));
    }

    public void appendNavigation(String testName, String screenName) {
        navigationFlows.computeIfAbsent(testName, k -> new CopyOnWriteArrayList<>()).add(screenName);
        allScreens.add(screenName);
        screenVisitCount.merge(screenName, 1, Integer::sum);
    }

    public void addCrash(String testName, String previousScreen) {
        crashEvents.add(new CrashEvent(testName, System.currentTimeMillis(), previousScreen));
    }

    public void addElements(String screenName, List<ElementRecord> elements) {
        allElements.addAll(elements);
        screenElementCount.merge(screenName, elements.size(), Integer::sum);
        screenToElements.computeIfAbsent(screenName, k -> new CopyOnWriteArrayList<>()).addAll(elements);
    }

    public void addScreenshot(String testName, String screenName, int stepNumber, String timestamp, String path) {
        screenshotIndex.add(new ScreenshotEntry(testName, screenName, stepNumber, timestamp, path));
    }

    public void incrementPassed() {
        testsPassed++;
    }

    public void incrementFailed() {
        testsFailed++;
    }

    public void incrementSkipped() {
        testsSkipped++;
    }

    public List<ExecutionEntry> getExecutionOrder() {
        return new ArrayList<>(executionOrder);
    }

    public Map<String, List<String>> getNavigationFlows() {
        return new HashMap<>(navigationFlows);
    }

    public List<CrashEvent> getCrashEvents() {
        return new ArrayList<>(crashEvents);
    }

    public Set<String> getAllScreens() {
        return new HashSet<>(allScreens);
    }

    public List<ElementRecord> getAllElements() {
        return new ArrayList<>(allElements);
    }

    public List<ScreenshotEntry> getScreenshotIndex() {
        return new ArrayList<>(screenshotIndex);
    }

    public Map<String, Integer> getScreenVisitCount() {
        return new HashMap<>(screenVisitCount);
    }

    public Map<String, Integer> getScreenElementCount() {
        return new HashMap<>(screenElementCount);
    }

    public Map<String, List<ElementRecord>> getScreenToElements() {
        Map<String, List<ElementRecord>> out = new HashMap<>();
        screenToElements.forEach((k, v) -> out.put(k, new ArrayList<>(v)));
        return out;
    }

    public int getTestsPassed() {
        return testsPassed;
    }

    public int getTestsFailed() {
        return testsFailed;
    }

    public int getTestsSkipped() {
        return testsSkipped;
    }

    public int getTotalTestsExecuted() {
        return testsPassed + testsFailed + testsSkipped;
    }

    public static final class ExecutionEntry {
        public final String testName;
        public final long timestampMs;
        public final String status;

        public ExecutionEntry(String testName, long timestampMs, String status) {
            this.testName = testName;
            this.timestampMs = timestampMs;
            this.status = status;
        }
    }

    public static final class CrashEvent {
        public final String testName;
        public final long timestampMs;
        public final String previousScreen;

        public CrashEvent(String testName, long timestampMs, String previousScreen) {
            this.testName = testName;
            this.timestampMs = timestampMs;
            this.previousScreen = previousScreen;
        }
    }

    public static final class ScreenshotEntry {
        public final String testName;
        public final String screenName;
        public final int stepNumber;
        public final String timestamp;
        public final String path;

        public ScreenshotEntry(String testName, String screenName, int stepNumber, String timestamp, String path) {
            this.testName = testName;
            this.screenName = screenName;
            this.stepNumber = stepNumber;
            this.timestamp = timestamp;
            this.path = path;
        }
    }

    public static final class ElementRecord {
        public final String type;
        public final String text;
        public final String accessibilityId;
        public final String resourceId;
        public final boolean enabled;
        public final boolean displayed;
        public final boolean clickable;

        public ElementRecord(String type, String text, String accessibilityId, String resourceId,
                             boolean enabled, boolean displayed, boolean clickable) {
            this.type = type != null ? type : "";
            this.text = text != null ? text : "";
            this.accessibilityId = accessibilityId != null ? accessibilityId : "";
            this.resourceId = resourceId != null ? resourceId : "";
            this.enabled = enabled;
            this.displayed = displayed;
            this.clickable = clickable;
        }

        public String dedupKey() {
            return type + "|" + accessibilityId + "|" + resourceId + "|" + text;
        }
    }
}

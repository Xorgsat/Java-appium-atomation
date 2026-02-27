package com.automation.tests.performance;

import com.automation.helpers.*;
import com.automation.pages.*;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.*;

/**
 * Performance Tests: Response Time Benchmarks
 * Measures specific operation response times.
 * Converted from tests/specs/performance/benchmarks.performance.spec.js
 */
public class BenchmarksTest {

    private final Map<String, List<Long>> benchmarks = new LinkedHashMap<>();

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("⚡ Starting Response Time Benchmark Tests...");
        benchmarks.put("elementFindTime", new ArrayList<>());
        benchmarks.put("tapResponseTime", new ArrayList<>());
        benchmarks.put("pageLoadTime", new ArrayList<>());
        benchmarks.put("scrollResponseTime", new ArrayList<>());
        DriverManager.initDriver();
        Actions.wait(5000);
    }

    @AfterClass
    public void teardown() {
        System.out.println("\n📊 PERFORMANCE BENCHMARK SUMMARY");
        System.out.println("================================");
        for (Map.Entry<String, List<Long>> entry : benchmarks.entrySet()) {
            List<Long> times = entry.getValue();
            if (!times.isEmpty()) {
                double avg = times.stream().mapToLong(Long::longValue).average().orElse(0);
                long min = times.stream().mapToLong(Long::longValue).min().orElse(0);
                long max = times.stream().mapToLong(Long::longValue).max().orElse(0);
                System.out.println(entry.getKey() + ":");
                System.out.println("  Average: " + String.format("%.2f", avg) + "ms");
                System.out.println("  Min: " + min + "ms");
                System.out.println("  Max: " + max + "ms");
            }
        }
        DriverManager.closeDriver();
    }

    @Test(priority = 1)
    public void BENCH_001_shouldMeasureElementFindTime() {
        AndroidDriver driver = DriverManager.getDriver();
        for (int i = 0; i < 5; i++) {
            long start = System.currentTimeMillis();
            try {
                driver.findElement(io.appium.java_client.AppiumBy.accessibilityId("English"));
            } catch (Exception ignored) {
            }
            benchmarks.get("elementFindTime").add(System.currentTimeMillis() - start);
        }
        double avg = benchmarks.get("elementFindTime").stream().mapToLong(Long::longValue).average().orElse(0);
        System.out.println("📊 Average element find time: " + String.format("%.2f", avg) + "ms");
        Assert.assertTrue(avg < 1000, "Element find time too slow");
    }

    @Test(priority = 2)
    public void BENCH_002_shouldMeasureTapResponseTime() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            long start = System.currentTimeMillis();
            Actions.tap(OnboardingPage.englishButton);
            benchmarks.get("tapResponseTime").add(System.currentTimeMillis() - start);
            Actions.wait(300);
        }
        double avg = benchmarks.get("tapResponseTime").stream().mapToLong(Long::longValue).average().orElse(0);
        System.out.println("📊 Average tap response time: " + String.format("%.2f", avg) + "ms");
        Assert.assertTrue(avg < 2000, "Tap response time too slow");
    }

    @Test(priority = 3)
    public void BENCH_003_shouldMeasurePageTransitionTime() throws InterruptedException {
        Actions.tap(OnboardingPage.englishButton);

        long start = System.currentTimeMillis();
        Actions.tap(OnboardingPage.getStartedButton);
        Actions.isDisplayed("~Proceed →", 10000);
        long transitionTime = System.currentTimeMillis() - start;

        benchmarks.get("pageLoadTime").add(transitionTime);
        System.out.println("📊 Page transition time: " + transitionTime + "ms");
        Assert.assertTrue(transitionTime < 10000, "Page transition too slow");
    }

    @Test(priority = 4)
    public void BENCH_004_shouldMeasureScrollPerformance() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();

        for (int i = 0; i < 5; i++) {
            long start = System.currentTimeMillis();
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence scroll = new Sequence(finger, 0);
            scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                    size.width / 2, (int) (size.height * 0.8)));
            scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            scroll.addAction(finger.createPointerMove(Duration.ofMillis(100), PointerInput.Origin.viewport(),
                    size.width / 2, (int) (size.height * 0.2)));
            scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Collections.singletonList(scroll));
            benchmarks.get("scrollResponseTime").add(System.currentTimeMillis() - start);
            Actions.wait(200);
        }
        double avg = benchmarks.get("scrollResponseTime").stream().mapToLong(Long::longValue).average().orElse(0);
        System.out.println("📊 Average scroll response time: " + String.format("%.2f", avg) + "ms");
        Assert.assertTrue(avg < 3000, "Scroll response time too slow");
    }

    @Test(priority = 5)
    public void BENCH_005_shouldMeasureVisibilityCheckPerformance() {
        List<Long> times = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            long start = System.currentTimeMillis();
            Actions.isDisplayed("~Proceed →");
            times.add(System.currentTimeMillis() - start);
        }
        double avg = times.stream().mapToLong(Long::longValue).average().orElse(0);
        System.out.println("📊 Average visibility check time: " + String.format("%.2f", avg) + "ms");
        Assert.assertTrue(avg < 1000, "Visibility check too slow");
    }
}

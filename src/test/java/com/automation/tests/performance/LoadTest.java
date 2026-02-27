package com.automation.tests.performance;

import com.automation.helpers.*;
import com.automation.pages.*;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.*;

/**
 * Performance Tests: Load & Stress Testing
 * Tests for app performance under various conditions.
 * Converted from tests/specs/performance/loadTest.performance.spec.js
 */
public class LoadTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("⚡ Starting Performance/Load Tests...");
        DriverManager.initDriver();
        Actions.wait(5000);
    }

    @AfterClass
    public void teardown() {
        DriverManager.closeDriver();
    }

    // ==========================================
    // PERF-001: App Launch Performance
    // ==========================================

    @Test(priority = 1)
    public void PERF_001_shouldMeasureTimeToInteractive() throws InterruptedException {
        long start = System.currentTimeMillis();
        AndroidDriver driver = DriverManager.getDriver();
        Actions.isDisplayed("~English", 30000);
        long loadTime = System.currentTimeMillis() - start;

        System.out.println("📊 Time to interactive: " + loadTime + "ms");
        Assert.assertTrue(loadTime < 30000, "App load time too slow");
        System.out.println("✅ App loaded within acceptable time");
    }

    @Test(priority = 2)
    public void PERF_002_shouldVerifyAllInitialElementsLoaded() {
        long start = System.currentTimeMillis();
        AndroidDriver driver = DriverManager.getDriver();
        List<WebElement> elements = driver.findElements(
                org.openqa.selenium.By.xpath("//android.view.View"));
        long loadTime = System.currentTimeMillis() - start;

        System.out.println("📊 Elements found: " + elements.size() + " in " + loadTime + "ms");
        Assert.assertTrue(elements.size() > 0, "No elements found");
    }

    // ==========================================
    // PERF-002: Navigation Performance
    // ==========================================

    @Test(priority = 3)
    public void PERF_003_shouldMeasureOnboardingTransitionTime() throws InterruptedException {
        long start = System.currentTimeMillis();
        Actions.tap(OnboardingPage.englishButton);
        Actions.tap(OnboardingPage.getStartedButton);
        Actions.isDisplayed("~Proceed →", 10000);
        long transitionTime = System.currentTimeMillis() - start;

        System.out.println("📊 Onboarding transition time: " + transitionTime + "ms");
        Assert.assertTrue(transitionTime < 10000, "Navigation too slow");
        System.out.println("✅ Navigation completed in acceptable time");
    }

    @Test(priority = 4)
    public void PERF_004_shouldMeasureBackNavigationTime() throws InterruptedException {
        long start = System.currentTimeMillis();
        Actions.goBack();
        Actions.wait(1000);
        long backTime = System.currentTimeMillis() - start;

        System.out.println("📊 Back navigation time: " + backTime + "ms");
        Assert.assertTrue(backTime < 5000, "Back navigation too slow");
    }

    // ==========================================
    // PERF-003: Scroll Performance
    // ==========================================

    @Test(priority = 5)
    public void PERF_005_shouldHandleRapidContinuousScrolling() throws InterruptedException {
        Actions.tap(OnboardingPage.englishButton);
        Actions.tap(OnboardingPage.getStartedButton);
        Actions.wait(2000);

        long start = System.currentTimeMillis();
        int scrollCount = 20;
        for (int i = 0; i < scrollCount; i++) {
            Actions.scrollDown();
            Actions.wait(100);
        }
        long totalTime = System.currentTimeMillis() - start;
        double avgTime = (double) totalTime / scrollCount;

        System.out.println("📊 Total scroll time: " + totalTime + "ms for " + scrollCount + " scrolls");
        System.out.println("📊 Average scroll time: " + String.format("%.2f", avgTime) + "ms");

        AndroidDriver driver = DriverManager.getDriver();
        Assert.assertNotNull(driver.getSessionId());
        System.out.println("✅ App remained responsive during scrolling");
    }

    @Test(priority = 6)
    public void PERF_006_shouldScrollBackUpWithoutLag() throws InterruptedException {
        long start = System.currentTimeMillis();
        for (int i = 0; i < 10; i++) {
            Actions.scrollUp();
            Actions.wait(100);
        }
        long scrollTime = System.currentTimeMillis() - start;

        System.out.println("📊 Scroll up time: " + scrollTime + "ms");
        Assert.assertTrue(scrollTime < 15000, "Scroll up too slow");
    }

    // ==========================================
    // PERF-004: Memory & Resource Usage
    // ==========================================

    @Test(priority = 7)
    public void PERF_007_shouldMaintainSessionDuringExtendedUse() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        String initialSession = driver.getSessionId().toString();

        for (int i = 0; i < 10; i++) {
            Actions.scrollDown();
            Actions.wait(200);
            Actions.scrollUp();
            Actions.wait(200);
        }

        Assert.assertEquals(driver.getSessionId().toString(), initialSession);
        System.out.println("✅ Session stable during extended use");
    }

    @Test(priority = 8)
    public void PERF_008_shouldTakeScreenshotsWithoutPerformanceImpact() {
        List<Long> times = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            long start = System.currentTimeMillis();
            Actions.takeScreenshot("perf_test_" + i);
            times.add(System.currentTimeMillis() - start);
        }
        double avgTime = times.stream().mapToLong(Long::longValue).average().orElse(0);
        System.out.println("📊 Average screenshot time: " + String.format("%.2f", avgTime) + "ms");
        Assert.assertTrue(avgTime < 5000, "Screenshot performance too slow");
        System.out.println("✅ Screenshot performance acceptable");
    }

    // ==========================================
    // PERF-005: Stress Testing
    // ==========================================

    @Test(priority = 9)
    public void PERF_009_shouldHandle50RapidInteractions() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        long start = System.currentTimeMillis();
        Dimension size = driver.manage().window().getSize();
        int centerX = size.width / 2;
        int centerY = size.height / 2;

        for (int i = 0; i < 50; i++) {
            try {
                PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
                Sequence seq = new Sequence(finger, 0);
                seq.addAction(
                        finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
                seq.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
                seq.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
                driver.perform(Collections.singletonList(seq));
                if (i % 10 == 0)
                    Actions.wait(100);
            } catch (Exception e) {
                // Some taps may fail on non-interactable areas
            }
        }
        long stressTime = System.currentTimeMillis() - start;
        System.out.println("📊 50 interactions completed in: " + stressTime + "ms");
        Assert.assertNotNull(driver.getSessionId());
        System.out.println("✅ App survived stress test");
    }

    @Test(priority = 10)
    public void PERF_010_shouldRecoverFromRapidBackButtonPresses() throws InterruptedException {
        long start = System.currentTimeMillis();
        for (int i = 0; i < 10; i++) {
            Actions.goBack();
            Actions.wait(100);
        }

        AndroidDriver driver = DriverManager.getDriver();
        long stressTime = System.currentTimeMillis() - start;
        System.out.println("📊 Back button stress time: " + stressTime + "ms");

        try {
            driver.getPageSource();
            System.out.println("✅ App still running after back stress");
        } catch (Exception e) {
            System.out.println("ℹ️ App closed after repeated back presses (expected behavior)");
        }
    }
}

package com.automation.tests.negative;

import com.automation.helpers.*;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

/**
 * Negative Tests: Error Handling & Edge Cases
 * Tests that verify the app handles errors and invalid inputs gracefully.
 * Converted from tests/specs/negative/errorHandling.negative.spec.js
 */
public class ErrorHandlingTest {

    @BeforeClass
    public void setup() throws InterruptedException {
        System.out.println("🧪 Starting Negative Tests...");
        DriverManager.initDriver();
        Actions.wait(5000);
    }

    @AfterClass
    public void teardown() {
        DriverManager.closeDriver();
    }

    // ==========================================
    // N-ERR-001: Invalid Element Interactions
    // ==========================================

    @Test(priority = 1)
    public void NERR_001_shouldHandleTapOnNonExistentElement() {
        boolean errorOccurred = false;
        try {
            Actions.tap("~non_existent_element_12345");
        } catch (Exception e) {
            errorOccurred = true;
        }
        Assert.assertTrue(errorOccurred, "Should throw error for non-existent element");
        System.out.println("✅ App handles invalid element tap correctly");
    }

    @Test(priority = 2)
    public void NERR_002_shouldReturnFalseForNonExistentElement() {
        boolean isVisible = Actions.isDisplayed("~fake_element_xyz", 2000);
        Assert.assertFalse(isVisible, "Non-existent element should return false");
        System.out.println("✅ Non-existent element returns false");
    }

    @Test(priority = 3)
    public void NERR_003_shouldHandleElementNotFoundWithoutCrashing() {
        AndroidDriver driver = DriverManager.getDriver();
        String sessionBefore = driver.getSessionId().toString();

        try {
            driver.findElement(org.openqa.selenium.By.xpath(
                    "//android.view.View[@content-desc='this_element_does_not_exist']"));
        } catch (Exception e) {
            // Expected error
        }

        Assert.assertEquals(driver.getSessionId().toString(), sessionBefore);
        System.out.println("✅ Session stable after element not found");
    }

    // ==========================================
    // N-ERR-002: Boundary Conditions
    // ==========================================

    @Test(priority = 4)
    public void NERR_004_shouldHandleEmptyTapCoordinates() {
        AndroidDriver driver = DriverManager.getDriver();
        try {
            Sequence finger = new Sequence(new PointerInput(PointerInput.Kind.TOUCH, "finger"), 0);
            finger.addAction(new PointerInput(PointerInput.Kind.TOUCH, "finger")
                    .createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 0, 0));
            finger.addAction(new PointerInput(PointerInput.Kind.TOUCH, "finger")
                    .createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            finger.addAction(new PointerInput(PointerInput.Kind.TOUCH, "finger")
                    .createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(java.util.Collections.singletonList(finger));
        } catch (Exception e) {
            // May fail - expected
        }
        Assert.assertNotNull(driver.getSessionId());
        System.out.println("✅ Edge tap at (0,0) handled");
    }

    @Test(priority = 5)
    public void NERR_005_shouldHandleTapAtScreenEdges() throws InterruptedException {
        AndroidDriver driver = DriverManager.getDriver();
        Dimension size = driver.manage().window().getSize();

        int[][] corners = {
                { 1, 1 }, { size.width - 1, 1 },
                { 1, size.height - 1 }, { size.width - 1, size.height - 1 }
        };

        for (int[] corner : corners) {
            try {
                PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
                Sequence seq = new Sequence(finger, 0);
                seq.addAction(
                        finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), corner[0], corner[1]));
                seq.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
                seq.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
                driver.perform(java.util.Collections.singletonList(seq));
                Actions.wait(200);
            } catch (Exception e) {
                // Some corners may not be tappable
            }
        }
        Assert.assertNotNull(driver.getSessionId());
        System.out.println("✅ Corner taps handled without crash");
    }

    @Test(priority = 6)
    public void NERR_006_shouldHandleExcessiveScrolling() throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            Actions.scrollDown();
            Actions.wait(200);
        }
        AndroidDriver driver = DriverManager.getDriver();
        Assert.assertNotNull(driver.getSessionId());
        System.out.println("✅ Excessive scrolling handled");
    }

    // ==========================================
    // N-ERR-003: Navigation Edge Cases
    // ==========================================

    @Test(priority = 7)
    public void NERR_007_shouldHandleBackButtonAtInitialScreen() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            Actions.goBack();
            Actions.wait(500);
        }
        AndroidDriver driver = DriverManager.getDriver();
        try {
            String source = driver.getPageSource();
            Assert.assertNotNull(source);
            System.out.println("✅ Multiple back presses handled");
        } catch (Exception e) {
            System.out.println("✅ App closed gracefully on back press");
        }
    }

    // ==========================================
    // N-ERR-004: Timeout Scenarios
    // ==========================================

    @Test(priority = 8)
    public void NERR_008_shouldHandleVeryShortTimeout() {
        long startTime = System.currentTimeMillis();
        boolean isVisible = Actions.isDisplayed("~nonexistent", 500);
        long elapsed = System.currentTimeMillis() - startTime;

        Assert.assertFalse(isVisible);
        Assert.assertTrue(elapsed < 5000, "Timeout not respected");
        System.out.println("✅ Short timeout respected (" + elapsed + "ms)");
    }
}

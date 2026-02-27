package com.automation.helpers;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Wait Utility — Enterprise Section 10.
 * Explicit waits only. No Thread.sleep. Use for all "wait for condition" needs.
 */
public final class WaitUtility {

    public static final int DEFAULT_TIMEOUT_MS = 10_000;
    public static final int SHORT_TIMEOUT_MS = 3_000;

    /**
     * Wait until condition is true or timeout.
     */
    public static <T> T waitUntil(ExpectedCondition<T> condition, int timeoutMs) {
        AndroidDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(timeoutMs));
        return wait.until(condition);
    }

    /**
     * Wait for element visible (explicit wait).
     */
    public static WebElement waitForVisible(String selector, int timeoutMs) {
        return waitUntil(
                ExpectedConditions.visibilityOfElementLocated(Actions.parseSelector(selector)),
                timeoutMs);
    }

    public static WebElement waitForVisible(String selector) {
        return waitForVisible(selector, DEFAULT_TIMEOUT_MS);
    }

    /**
     * Wait for element clickable.
     */
    public static WebElement waitForClickable(String selector, int timeoutMs) {
        return waitUntil(
                ExpectedConditions.elementToBeClickable(Actions.parseSelector(selector)),
                timeoutMs);
    }

    /**
     * Returns true if element becomes visible within timeout, false otherwise (no throw).
     */
    public static boolean isVisibleWithin(String selector, int timeoutMs) {
        try {
            waitForVisible(selector, timeoutMs);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

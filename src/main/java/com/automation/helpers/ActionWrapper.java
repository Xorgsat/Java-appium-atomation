package com.automation.helpers;

import io.appium.java_client.android.AndroidDriver;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/**
 * Action Wrapper — Enterprise Section 10.
 * performActionAndValidate: run guard, take snapshot (and optional screenshot hash), run action,
 * take snapshot after, compare state change; optionally assert screenshot changed.
 * Use to eliminate "action without assertion" and "no state validation".
 */
public final class ActionWrapper {

    /**
     * Perform an action and validate that UI state changed (element snapshot diff).
     * Does not re-login; caller must ensure correct screen beforehand (e.g. AppStateGuardian.assertOnMainNavOrFail()).
     *
     * @param pageName       for guard logging
     * @param isAtSupplier   page's isAt() — if null, guard skips screen check
     * @param action         the action to perform (e.g. tap, enter text)
     * @param expectStateChange if true, assert that element snapshot changed after action
     */
    public static void performActionAndValidate(
            String pageName,
            BooleanSupplier isAtSupplier,
            Runnable action,
            boolean expectStateChange) throws Exception {
        if (isAtSupplier != null && !AppStateGuardian.guardBeforeAction(pageName, isAtSupplier)) {
            throw new AssertionError("AppStateGuardian: Cannot perform action — not on screen: " + pageName);
        }
        AndroidDriver driver = DriverManager.getDriver();
        String pageSourceBefore = driver.getPageSource();
        UIStateSnapshot before = UIStateSnapshot.captureFromPageSource(pageSourceBefore);

        action.run();

        // Brief wait for UI to update
        Thread.sleep(500);

        String pageSourceAfter = driver.getPageSource();
        UIStateSnapshot after = UIStateSnapshot.captureFromPageSource(pageSourceAfter);
        ElementSnapshotComparator diff = new ElementSnapshotComparator(before, after);
        if (expectStateChange) {
            diff.assertStateChanged("action on " + pageName);
        }
    }

    /**
     * Perform action with custom post-action validator (e.g. assert specific element appeared).
     */
    public static void performActionAndValidate(
            String pageName,
            BooleanSupplier isAtSupplier,
            Runnable action,
            Consumer<ElementSnapshotComparator> postValidator) throws Exception {
        if (isAtSupplier != null && !AppStateGuardian.guardBeforeAction(pageName, isAtSupplier)) {
            throw new AssertionError("AppStateGuardian: Cannot perform action — not on screen: " + pageName);
        }
        AndroidDriver driver = DriverManager.getDriver();
        UIStateSnapshot before = UIStateSnapshot.captureFromPageSource(driver.getPageSource());
        action.run();
        Thread.sleep(500);
        UIStateSnapshot after = UIStateSnapshot.captureFromPageSource(driver.getPageSource());
        ElementSnapshotComparator diff = new ElementSnapshotComparator(before, after);
        if (postValidator != null) {
            postValidator.accept(diff);
        }
    }
}

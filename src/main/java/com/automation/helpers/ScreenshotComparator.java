package com.automation.helpers;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;

/**
 * Screenshot Intelligence — Enterprise Section 5.
 * Capture hash before and after action. If identical when change expected → flag failure.
 * If screenshot changed but DOM didn't (handled by ElementSnapshotComparator) → flag inconsistency.
 */
public final class ScreenshotComparator {

    private final String hashBefore;
    private final String hashAfter;
    private final boolean changed;

    public ScreenshotComparator(String hashBefore, String hashAfter) {
        this.hashBefore = hashBefore == null ? "" : hashBefore;
        this.hashAfter = hashAfter == null ? "" : hashAfter;
        this.changed = !this.hashBefore.equals(this.hashAfter);
    }

    public String getHashBefore() {
        return hashBefore;
    }

    public String getHashAfter() {
        return hashAfter;
    }

    public boolean screenshotChanged() {
        return changed;
    }

    /**
     * When UI change was expected (e.g. after tap), assert screenshot actually changed.
     */
    public void assertScreenshotChangedWhenExpected(String actionDescription) {
        if (!changed) {
            throw new AssertionError("ScreenshotIntelligence: Screenshot unchanged after action (change expected): "
                    + actionDescription);
        }
    }

    /**
     * Compute SHA-256 hash of file contents (for screenshot comparison).
     */
    public static String hashFile(Path path) {
        try {
            if (path == null || !Files.exists(path)) {
                return "";
            }
            byte[] bytes = Files.readAllBytes(path);
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(bytes);
            return HexFormat.of().formatHex(digest);
        } catch (Exception e) {
            return "";
        }
    }
}

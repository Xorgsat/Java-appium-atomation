package com.automation.helpers;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * UI State Snapshot — Enterprise Section 4.
 * Immutable snapshot of element identifiers (content-desc, resource-id, text) from current page.
 * Used to compare before/after action to detect new elements, disappeared elements, text/attribute changes.
 */
public final class UIStateSnapshot {

    private static final Pattern CONTENT_DESC = Pattern.compile("content-desc=\"([^\"]*)\"");
    private static final Pattern RESOURCE_ID = Pattern.compile("resource-id=\"([^\"]*)\"");
    private static final Pattern TEXT = Pattern.compile("text=\"([^\"]*)\"");
    private static final int MAX_LENGTH = 200;

    private final Set<String> lines;
    private final int elementCount;

    public UIStateSnapshot(Set<String> lines) {
        this.lines = lines == null ? Collections.emptySet() : new LinkedHashSet<>(lines);
        this.elementCount = this.lines.size();
    }

    public Set<String> getLines() {
        return Collections.unmodifiableSet(lines);
    }

    public int getElementCount() {
        return elementCount;
    }

    /**
     * Capture current page state from driver page source.
     */
    public static UIStateSnapshot captureFromPageSource(String pageSource) {
        if (pageSource == null || pageSource.isEmpty()) {
            return new UIStateSnapshot(Collections.emptySet());
        }
        Set<String> out = new LinkedHashSet<>();
        extractAttr(CONTENT_DESC, pageSource, "content-desc", out);
        extractAttr(RESOURCE_ID, pageSource, "resource-id", out);
        extractAttr(TEXT, pageSource, "text", out);
        return new UIStateSnapshot(out);
    }

    private static void extractAttr(Pattern pattern, String source, String label, Set<String> out) {
        Matcher m = pattern.matcher(source);
        while (m.find()) {
            String value = m.group(1).trim();
            if (value.isEmpty()) continue;
            if (value.length() > MAX_LENGTH) {
                value = value.substring(0, MAX_LENGTH) + "...";
            }
            out.add(label + "=" + value);
        }
    }
}

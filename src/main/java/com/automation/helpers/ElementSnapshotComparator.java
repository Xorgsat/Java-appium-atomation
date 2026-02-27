package com.automation.helpers;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Element Snapshot Comparator — Enterprise Section 4.
 * Compares UIStateSnapshot before vs after action.
 * Detects: new elements, disappeared elements, and (when lines are same set) count change implies attribute/text change.
 * If no measurable change when change was expected → use this to fail the test.
 */
public final class ElementSnapshotComparator {

    private final List<String> added = new ArrayList<>();
    private final List<String> removed = new ArrayList<>();
    private final boolean anyChange;

    public ElementSnapshotComparator(UIStateSnapshot before, UIStateSnapshot after) {
        Set<String> beforeSet = new HashSet<>(before.getLines());
        Set<String> afterSet = new HashSet<>(after.getLines());
        for (String line : afterSet) {
            if (!beforeSet.contains(line)) {
                added.add(line);
            }
        }
        for (String line : beforeSet) {
            if (!afterSet.contains(line)) {
                removed.add(line);
            }
        }
        anyChange = !added.isEmpty() || !removed.isEmpty() || before.getElementCount() != after.getElementCount();
    }

    public List<String> getAdded() {
        return new ArrayList<>(added);
    }

    public List<String> getRemoved() {
        return new ArrayList<>(removed);
    }

    /**
     * True if any element was added, removed, or count changed.
     */
    public boolean hasMeasurableChange() {
        return anyChange;
    }

    /**
     * Assert that a measurable change occurred. Use after an action that must change the UI.
     */
    public void assertStateChanged(String actionDescription) {
        if (!anyChange) {
            throw new AssertionError("UIStateValidation: No measurable UI change after action: " + actionDescription
                    + ". Added=" + added.size() + ", Removed=" + removed.size());
        }
    }

    @Override
    public String toString() {
        return "ElementSnapshotComparator{added=" + added.size() + ", removed=" + removed.size() + ", anyChange=" + anyChange + "}";
    }
}

package com.automation.helpers;

/**
 * Data Validation Engine — Enterprise Section 6.
 * For every data-related test: validate UI value vs expected, schema, null, type, boundary, negative.
 * Data Coverage % = (Validated Data Fields / Total Data Fields Present) * 100 — computed by reporting layer.
 */
public final class DataValidator {

    /**
     * Validate UI text equals expected (after trimming). Throws AssertionError on mismatch.
     */
    public static void assertUiEqualsExpected(String uiValue, String expected, String fieldName) {
        String u = uiValue == null ? "" : uiValue.trim();
        String e = expected == null ? "" : expected.trim();
        if (!u.equals(e)) {
            throw new AssertionError("DataValidator: UI value mismatch for [" + fieldName + "]. UI=\"" + u + "\", Expected=\"" + e + "\"");
        }
    }

    /**
     * Validate UI contains expected substring (e.g. partial match).
     */
    public static void assertUiContains(String uiValue, String expectedSubstring, String fieldName) {
        String u = uiValue == null ? "" : uiValue;
        if (!u.contains(expectedSubstring == null ? "" : expectedSubstring)) {
            throw new AssertionError("DataValidator: UI value does not contain expected for [" + fieldName + "]. UI=\"" + u + "\", ExpectedContains=\"" + expectedSubstring + "\"");
        }
    }

    /**
     * Null check: value must not be null for required fields.
     */
    public static void assertNotNull(Object value, String fieldName) {
        if (value == null) {
            throw new AssertionError("DataValidator: Required field [" + fieldName + "] is null");
        }
    }

    /**
     * Type check: numeric string (optional sign, digits, optional decimal).
     */
    public static boolean isNumericString(String value) {
        if (value == null || value.isEmpty()) return false;
        return value.trim().matches("-?\\d+(\\.\\d+)?");
    }

    /**
     * Boundary: string length within [min, max] inclusive.
     */
    public static void assertLengthInRange(String value, int minLen, int maxLen, String fieldName) {
        int len = value == null ? 0 : value.length();
        if (len < minLen || len > maxLen) {
            throw new AssertionError("DataValidator: [" + fieldName + "] length " + len + " not in range [" + minLen + "," + maxLen + "]");
        }
    }

    /**
     * Negative data: expect empty or invalid to be rejected (UI should show error or not accept).
     * Call after submitting invalid data — then assert error state or unchanged state.
     */
    public static void assertRejectedInvalidData(String fieldName) {
        // Placeholder: tests use this to document that invalid data was submitted and must be rejected.
        // Actual assertion is in the test (e.g. error message visible, value not saved).
    }
}

package com.automation.data;

/**
 * Test Data Management
 * Centralized source for test configuration and credentials
 * Converted from tests/data/testData.js
 */
public class TestData {

    // User credentials
    public static final String PHONE = System.getenv("TEST_PHONE") != null ? System.getenv("TEST_PHONE") : "8849537111";
    public static final String OTP = System.getenv("TEST_OTP") != null ? System.getenv("TEST_OTP") : "123456";
    public static final String INVALID_PHONE = "0000000000";
    public static final String INVALID_OTP = "000000";

    // Timeouts (use consistently for waits after navigation and element visibility)
    public static final int TIMEOUT_SHORT = 5000;
    public static final int TIMEOUT_MEDIUM = 10000;
    public static final int TIMEOUT_LONG = 30000;
    /** Wait for screen transition after tap (e.g. after Get OTP, after Proceed). */
    public static final int TIMEOUT_NAVIGATION = 6000;
}

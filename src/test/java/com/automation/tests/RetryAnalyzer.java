package com.automation.tests;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retry Analyzer for flaky mobile UI tests.
 * Automatically retries failed tests up to MAX_RETRY times.
 *
 * Usage:
 * 
 * @Test(retryAnalyzer = RetryAnalyzer.class)
 *                     public void myTest() { ... }
 *
 *                     Or wire globally via TestListener.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int MAX_RETRY = 2;

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < MAX_RETRY) {
            retryCount++;
            System.out.println("🔄 Retrying test '" + result.getName()
                    + "' (attempt " + retryCount + "/" + MAX_RETRY + ")");
            return true;
        }
        return false;
    }
}

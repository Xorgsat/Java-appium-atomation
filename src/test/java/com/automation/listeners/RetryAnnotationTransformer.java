package com.automation.listeners;

import com.automation.tests.RetryAnalyzer;
import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/**
 * Applies RetryAnalyzer to every @Test method so flaky tests get up to 2 retries automatically.
 * Add to suite XML: <listeners><listener class-name="com.automation.listeners.RetryAnnotationTransformer"/></listeners>
 */
public class RetryAnnotationTransformer implements IAnnotationTransformer {

    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }
}

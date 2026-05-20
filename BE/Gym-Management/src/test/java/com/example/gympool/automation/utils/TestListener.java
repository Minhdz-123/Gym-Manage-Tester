package com.example.gympool.automation.utils;

import com.example.gympool.automation.tests.BaseTest;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            ((BaseTest) testClass).takeScreenshot(result.getName());
            System.out.println("Test failed: " + result.getName() + ". Screenshot captured.");
        }
    }
}

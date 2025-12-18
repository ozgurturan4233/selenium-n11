package com.example.utils;

import org.testng.ITestContext;
import org.testng.ITestListener;

public class ExtentTestListener implements ITestListener {

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }
}

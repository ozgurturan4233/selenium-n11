package com.example.utils;

public class TestContext {
    private static ThreadLocal<String> currentStep = new ThreadLocal<>();
    private static ThreadLocal<String> testName = new ThreadLocal<>();

    public static void setStep(String step) {
        currentStep.set(step);
    }

    public static String getStep() {
        return currentStep.get();
    }

    public static void setTestName(String name) {
        testName.set(name);
    }

    public static String getTestName() {
        return testName.get();
    }
}

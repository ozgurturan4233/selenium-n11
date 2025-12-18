package com.example.utils;
public class StepExecutor {

    public static void step(String stepName, Runnable action) {

        String testName = TestContext.getTestName();
        TestContext.setStep(stepName);

        try {
            action.run();

            // Excel
            StepLogger.logStep(
                    testName,
                    stepName,
                    "PASS",
                    null
            );

            // Extent
            ExtentManager.getTest()
                    .pass("STEP: " + stepName);

        } catch (Throwable e) {

            // Excel
            StepLogger.logStep(
                    testName,
                    stepName,
                    "FAIL",
                    e.getMessage()
            );

            // Extent
            ExtentManager.getTest()
                    .fail("STEP FAILED: " + stepName)
                    .fail(e);

            throw e;
        }
    }
}

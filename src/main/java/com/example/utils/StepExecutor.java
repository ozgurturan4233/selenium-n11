package com.example.utils;
public class StepExecutor {

    public static void step(String stepName, Runnable action) {

        String testName = TestContext.getTestName();
        TestContext.setStep(stepName);

        try {
            action.run();

            // Extent
            ExtentManager.getTest()
                    .pass("STEP: " + stepName);
            // Excel
            StepLogger.logStep(
                    testName,
                    stepName,
                    "PASS",
                    null
            );


        } catch (Throwable e) {

            // Extent
            ExtentManager.getTest()
                    .fail("STEP FAILED: " + stepName)
                    .fail(e);
            // Excel
            StepLogger.logStep(
                    testName,
                    stepName,
                    "FAIL",
                    e.getMessage()
            );

            throw e;
        }
    }
}

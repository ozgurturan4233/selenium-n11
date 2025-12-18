package com.example.aspects;

import com.example.annotations.Step;
import com.example.utils.StepLogger;
import com.example.utils.TestContext;
import org.testng.*;

import java.lang.reflect.Method;

public class StepHook implements IHookable {

    @Override
    public void run(IHookCallBack callBack, ITestResult testResult) {

        Method method =
                testResult.getMethod()
                        .getConstructorOrMethod()
                        .getMethod();

        Step step = method.getAnnotation(Step.class);

        if (step == null) {
            callBack.runTestMethod(testResult);
            return;
        }

        String stepName = step.value();
        String testName = testResult.getMethod().getMethodName();

        TestContext.setStep(stepName);

        try {
            callBack.runTestMethod(testResult);

            StepLogger.logStep(
                    testName,
                    stepName,
                    "PASS",
                    null
            );

        } catch (Throwable e) {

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


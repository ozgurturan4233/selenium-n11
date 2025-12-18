package com.example.core;

import com.example.utils.ExtentManager;
import com.example.utils.ExtentTestListener;
import com.example.utils.TestContext;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
@Listeners(ExtentTestListener.class)
public class BaseTest {

    protected WebDriver driver;

    @BeforeSuite
    public void beforeSuite() {
        ExtentManager.init();

    }

    @BeforeMethod
    public void setUp(Method method) {

        TestContext.setTestName(method.getName());
        ExtentManager.createTest(method.getName());

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            ExtentManager.getTest()
                    .fail("Test Failed: " + result.getThrowable());
        } else {
            ExtentManager.getTest()
                    .pass("Test Passed");
        }
        driver.quit();
    }

    @AfterSuite
    public void afterSuite() {
        ExtentManager.flush();
    }
}

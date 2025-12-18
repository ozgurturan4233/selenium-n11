package com.example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Utils {
    public static void click(WebDriver driver, By locator) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        waitForClickable(driver, locator);
        System.out.println(" Element to be clicked: " + driver.findElement(locator).getText());
        driver.findElement(locator).click();
    }

    public static void jsClick(WebDriver driver, By locator) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        WebElement el = waitForClickable(driver, locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        System.out.println(" Element to be JS clicked: " + driver.findElement(locator).getText());
        js.executeScript("arguments[0].click();", el);
    }

    public static WebElement waitForVisibility(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitUntilPageStable(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(webDriver -> {
            JavascriptExecutor js = (JavascriptExecutor) webDriver;

            boolean documentReady =
                    js.executeScript("return document.readyState")
                            .equals("complete");

            boolean jQueryInactive =
                    (Boolean) js.executeScript(
                            "return window.jQuery == undefined || jQuery.active == 0");

            return documentReady && jQueryInactive;
        });
    }
}

package com.example.pages;

import com.example.annotations.Step;
import com.example.utils.Utils;
import org.openqa.selenium.*;

public class HomePage {

    WebDriver driver;

    By logo = By.cssSelector("a.logo");
    By searchBox = By.id("searchData");
    By searchButton = By.className("searchBtn");
    By signInBtn = By.className("btnSignIn");
    By loginBtn = By.id("loginButton");


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://www.n11.com");
    }

    @Step("Ana sayfanın açıldığı kontrol edildi.")
    public boolean isOpened() {
        return Utils.waitForVisibility(driver, logo).isDisplayed();
    }

    @Step("Login ekranına gidildi.")
    public void goToLogin() {
        Utils.click(driver, signInBtn);
    }

    public boolean checkLoginPage() {
        return Utils.waitForVisibility(driver, loginBtn).isDisplayed();
    }

    @Step("Arama yapıldı.")
    public void search(String text) {
        driver.findElement(searchBox).sendKeys(text);
        driver.findElement(searchButton).click();
    }
}

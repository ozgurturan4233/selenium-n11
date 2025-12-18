package com.example.pages;

import com.example.annotations.Step;
import com.example.utils.Utils;
import org.openqa.selenium.*;

public class LoginPage {

    WebDriver driver;

    By email = By.id("email");
    By password = By.id("password");
    By loginBtn = By.id("loginButton");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Giriş yapıldı.")
    public void login(String user, String pass) {
        driver.findElement(email).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        Utils.click(driver, loginBtn);
    }
}

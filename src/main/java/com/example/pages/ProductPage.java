package com.example.pages;

import com.example.annotations.Step;
import com.example.utils.Utils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    WebDriver driver;

    By likeBtn = By.id("addToFavouriteWishListBtn");
    By likePopup = By.xpath("//*[contains(normalize-space(text()),'Ürün favorilerinize eklenmiştir.')]");
    By likePopupNegative = By.xpath("//*[contains(normalize-space(text()),'Ürün favorilerinizden çıkarıldı.')]");
    By addToCart = By.id("addToCartButton");
    By cartPopup = By.xpath("//*[contains(text(),'Ürün sepetinize eklendi')]");


    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Ürün favorilere eklendi.")
    public void likeProduct() {
        Utils.click(driver, likeBtn);
        Utils.waitUntilPageStable(driver);
        if (!driver.findElements(likePopupNegative).isEmpty()){
            Utils.waitForClickable(driver,likeBtn);
            try {
                Thread.sleep(6000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Utils.click(driver, likeBtn);
        }
    }

    public boolean isLikedPopupVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(likePopup));
            return popup.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void addToCart() {
        Utils.click(driver, addToCart);
    }

    public boolean isAddedToCartPopupVisible() {
        return Utils.waitForVisibility(driver, cartPopup).isDisplayed();
    }
}

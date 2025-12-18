package com.example.pages;

import com.example.annotations.Step;
import com.example.utils.Utils;
import org.openqa.selenium.*;

public class FavoritesPage {

    WebDriver driver;

    By firstFav = By.cssSelector("#favouriteList > ul > li");
    By addToCart = By.xpath("//*[@class=\"btnGroup\"]/span");
    By chooseColor = By.xpath("/html/body/div[4]/div/div[3]/fieldset[1]/div/div/label[1]");
    By chooseStorage = By.xpath("/html/body/div[4]/div/div[3]/fieldset[2]/div/div/label[1]");
    By addToCart2 = By.xpath("//*[@id=\"js-addBasketSku\"]/i");

    public FavoritesPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean hasFavoriteProduct() {
        return Utils.waitForVisibility(driver, firstFav).isDisplayed();
    }

    @Step("Favorilerdeki ürün sepete eklendi")
    public void addFavoriteToCart() {
        Utils.click(driver, addToCart);
        if (!driver.findElements(chooseColor).isEmpty()) {
            Utils.click(driver, chooseColor);
            Utils.click(driver, chooseStorage);
            Utils.jsClick(driver, addToCart2);
        }
    }
}

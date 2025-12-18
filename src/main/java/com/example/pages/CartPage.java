package com.example.pages;

import com.example.annotations.Step;
import com.example.utils.Utils;
import org.openqa.selenium.*;

import java.util.List;

public class CartPage {

    WebDriver driver;

    By removeBtn = By.xpath("//*[@class=\"prodAction\"]/span");
    By removeButtons = By.xpath("//span[contains(@class,'prodAction')]");
    By removeApproveBtn = By.xpath("//*[@id=\"deleteBtnDFLB\"]");

    By emptyText = By.xpath("//*[contains(text(),'Sepetin Boş Görünüyor')]");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Ürün sepetten kaldırıldı")
    public void removeProduct() {
        Utils.click(driver, removeBtn);
    }

    public void removeAllProducts() {

        while (!driver.findElements(removeButtons).isEmpty()) {

            List<WebElement> buttons = driver.findElements(removeButtons);

            WebElement firstRemoveBtn = buttons.get(0);
            firstRemoveBtn.click();
            Utils.click(driver,removeApproveBtn);
            Utils.waitUntilPageStable(driver); // DOM refresh için
        }
    }

    @Step("Sepetin boş olduğu kontrol edildi")
    public boolean isCartEmpty() {
        return Utils.waitForVisibility(driver, emptyText).isDisplayed();
    }
}

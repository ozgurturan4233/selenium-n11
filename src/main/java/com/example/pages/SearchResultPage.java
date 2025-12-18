package com.example.pages;

import com.example.annotations.Step;
import com.example.utils.Utils;
import org.openqa.selenium.*;

public class SearchResultPage {

    WebDriver driver;

    By phoneCategory = By.xpath("//*[@data-category-id=\"1000472\"]");
    By resultText = By.cssSelector(".resultText");
    By secondProduct = By.cssSelector("li.column:nth-of-type(2) a.plink");

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public void filterPhones() {
        Utils.click(driver, phoneCategory);
    }

    @Step("Aramada çıkan ürünlerin doğruluğu kontrol edildi.")
    public boolean hasSamsungResult() {
        return driver.findElement(resultText).getText().toLowerCase().contains("samsung");
    }

    public void openSecondProduct() {
        Utils.click(driver, secondProduct);
    }
}

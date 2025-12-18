package com.example.tests;

import com.example.core.BaseTest;
import com.example.pages.*;
import com.example.utils.ExcelUtil;
import com.example.utils.ExtentManager;
import com.example.utils.StepExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

public class N11EndToEndTest extends BaseTest {

    @Test
    public void n11_full_scenario() {
        ExtentManager.createTest("n11 1–16 Uçtan Uca Senaryo");

        String[] login = ExcelUtil.readLogin();

        HomePage home = new HomePage(driver);
        StepExecutor.step("Ana sayfa açıldı.", () -> {
            home.open();
            Assert.assertTrue(home.isOpened(), "Ana sayfa açılmadı");
        });

        StepExecutor.step("Login ekranına gidildi.", () -> {
            home.goToLogin();
            Assert.assertTrue(home.checkLoginPage(), "Ana sayfa açılmadı");
        });

        new LoginPage(driver).login(login[0], login[1]);

        home.search("samsung");
        SearchResultPage result = new SearchResultPage(driver);
        result.filterPhones();

        StepExecutor.step("Arama yapıldı.", () -> {
            Assert.assertTrue(result.hasSamsungResult(), "Samsung sonucu yok");
        });
        result.openSecondProduct();

        ProductPage product = new ProductPage(driver);
        StepExecutor.step("Ürün favorilere eklendi.", () -> {
            product.likeProduct();
            Assert.assertTrue(product.isLikedPopupVisible(), "Like popup yok");
        });
        driver.get("https://www.n11.com/hesabim/favorilerim");
        FavoritesPage fav = new FavoritesPage(driver);

        StepExecutor.step("Ürün favorilere eklendiği kontrol edildi.", () -> {
            Assert.assertTrue(fav.hasFavoriteProduct(), "Favori ürün yok");
        });
        StepExecutor.step("Favorilerdeki ürün sepete eklendi.", () -> {
            fav.addFavoriteToCart();
            Assert.assertTrue(product.isAddedToCartPopupVisible(), "Sepete eklendi popup yok");
        });

        driver.get("https://www.n11.com/sepetim");
        CartPage cart = new CartPage(driver);
        StepExecutor.step("Ürün sepetten silindi.", () -> {
            cart.removeProduct();
            Assert.assertTrue(cart.isCartEmpty(), "Sepet boş değil");
        });
    }
}

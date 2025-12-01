package com.practice;

import com.practice.Data.LoginTestData;
import com.practice.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseMobile {
    LoginPage page;

    @Test
    public void addShoeToCart() {
        login();
        page.clickOnAddToCart()
                .clickOnCart();
        Assert.assertTrue(page.isShoeAddedToCart());

    }

    public void login() {
        page = new LoginPage(driver);

        page.clickDropdown()
                .scrollToCountry(LoginTestData.COUNTRY)
                .enterName(LoginTestData.NAME)
                .clickOnMale()
                .clickOnLetsShop();
        Assert.assertTrue(page.isProductsTitleDisplayed());

    }
}

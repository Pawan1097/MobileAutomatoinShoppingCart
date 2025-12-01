package com.practice.pages;

import com.practice.BaseMobile;
import com.practice.Data.LoginEntity;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage extends BaseMobile {
 public AndroidDriver driver;

    public LoginPage(AndroidDriver driver){
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @FindBy(id = "com.androidsample.generalstore:id/spinnerCountry")
    public WebElement dropdown;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='com.androidsample.generalstore:id/nameField']")
    public WebElement nameField;

    @FindBy(id = "com.androidsample.generalstore:id/radioMale")
    public WebElement maleRadioButton;

    @FindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    public WebElement LetsShopButton;

    @FindBy(xpath = "//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/toolbar_title']")
    public WebElement productsTitle;

    @FindBy(xpath = "(//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productAddCart'])[1]")
    public WebElement addToCart;

    @FindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
    public WebElement cartButton;

    @FindBy(id = "com.androidsample.generalstore:id/btnProceed")
    public WebElement completePurchaseButton;

    public LoginPage clickOnAddToCart(){
        waitUntil(addToCart);
        log.info("click on cart");
        this.addToCart.click();
        return this;
    }

    public LoginPage clickOnCart(){
        waitUntil(cartButton);
        log.warn("Clicked on cart");
        this.cartButton.click();
        return this;
    }

    public boolean isShoeAddedToCart(){
        waitUntil(completePurchaseButton);
        log.warn("complete Purchase is visible.");
        return completePurchaseButton.isDisplayed();

    }


    public LoginPage clickDropdown(){
        waitUntil(dropdown);
        this.dropdown.click();
        return this;
    }

    public LoginPage scrollToCountry(LoginEntity countryName) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"" + countryName.getCountry() + "\"))")).click();
        return this;
    }


    public LoginPage enterName(LoginEntity name){
        waitUntil(nameField);
        this.nameField.sendKeys(name.getName());
        return this;
    }

    public LoginPage clickOnMale(){
        waitUntil(maleRadioButton);
        this.maleRadioButton.click();
        return this;
    }

    public void clickOnLetsShop(){
        this.LetsShopButton.click();
    }

    public boolean isProductsTitleDisplayed(){
        waitUntil(productsTitle);
        return productsTitle.isDisplayed();
    }

}

package com.practice.pages;

import com.practice.ContactsEntity;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class VerifyContactUsPage {
    WebDriver driver;

    public VerifyContactUsPage(WebDriver driver) {// ✅ This is the constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='Contact us']")
    public WebElement contactUs;

    @FindBy(id = "id_contact")
    public WebElement dropDown;

    @FindBy(id = "email")
    public WebElement email;

    @FindBy(id = "id_order")
    public WebElement orderId;

    @FindBy(id = "message")
    public WebElement textArea;

    @FindBy(id = "submitMessage")
    public WebElement sendButton;

    @FindBy(xpath = "//p[normalize-space(text())='Your message has been successfully sent to our team.']")
    public WebElement successMessage;

    public VerifyContactUsPage selectDropdownByIndex(int value) {
        Select select = new Select(dropDown);
        select.selectByIndex(value);
        return this;
    }

    public VerifyContactUsPage openContactForm() {
        contactUs.click();
        return this;
    }

    public VerifyContactUsPage fillContactForm(ContactsEntity emailId, ContactsEntity orderID, ContactsEntity testMessage) {
        email.sendKeys(emailId.getEmailId());
        orderId.sendKeys(orderID.getOrderIds());
        textArea.sendKeys(testMessage.getTestMessage());
        return this;
    }

    public void clickOnSend() {
        sendButton.click();
    }

    public boolean isSuccessMessageVisible() {
        return successMessage.isDisplayed();
    }
}

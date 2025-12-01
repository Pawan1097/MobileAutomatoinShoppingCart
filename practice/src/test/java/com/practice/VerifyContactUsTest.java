package com.practice;

import com.practice.pages.VerifyContactUsPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class VerifyContactUsTest extends BaseClass {
    VerifyContactUsPage page;

    @Test
    public void testContactUs() {
        page = new VerifyContactUsPage(driver);

        page.openContactForm()
                .selectDropdownByIndex(1)
                .fillContactForm(VerifyContactsDataProvider.EMAIL, VerifyContactsDataProvider.ORDER_ID,VerifyContactsDataProvider.TEST_MESSAGE)
                .clickOnSend();

        waitUntil(page.successMessage);
        Assert.assertTrue(page.isSuccessMessageVisible());
    }
}

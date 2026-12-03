
package com.automationexercise.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.ContactUsPage;
import com.automationexercise.utils.ExcelUtils;

public class ContactUsTest extends BaseTest {

    String filePath = System.getProperty("user.dir")
            + "/TestData/ContactUsData.xlsx";

    @DataProvider(name = "contactUsData")
    public Object[][] getContactUsData() throws IOException {

        Object[][] data = ExcelUtils.getExcelData(
                filePath, "ContactUs"
        );

        Object[][] contactData = new Object[data.length][4];

        for (int i = 0; i < data.length; i++) {
            contactData[i][0] = data[i][0]; //Name
            contactData[i][1] = data[i][1]; //Email
            contactData[i][2] = data[i][2]; //Subject
            contactData[i][3] = data[i][3]; //Message
        }

        return contactData;
    }

    @Test(dataProvider = "contactUsData")
    public void verifyContactUsFields(String name, String email, String subject, String message) {

        ContactUsPage contactUsPage = new ContactUsPage(driver);

        // Click Contact Us
        contactUsPage.clickContactUsButton();

        // Verify Get In Touch heading
        Assert.assertTrue(
                contactUsPage.isGetInTouchHeadingDisplayed(),
                "Get In Touch heading is not displayed!"
        );

        // Enter Name
        contactUsPage.enterName(name);

        // Verify Name
        Assert.assertEquals(
                contactUsPage.getName(),
                name,
                "Name field value does not match!"
        );

        // Enter Email
        contactUsPage.enterEmail(email);

        // Verify Email
        Assert.assertEquals(
                contactUsPage.getEmail(),
                email,
                "Email field value does not match!"
        );

        // Enter Subject
        contactUsPage.enterSubject(subject);

        // Verify Subject
        Assert.assertEquals(
                contactUsPage.getSubject(),
                subject,
                "Subject field value does not match!"
        );

        // Enter Message
        contactUsPage.enterMessage(message);

        // Verify Message
        Assert.assertEquals(
                contactUsPage.getMessage(),
                message,
                "Message field value does not match!"
        );
    }
}


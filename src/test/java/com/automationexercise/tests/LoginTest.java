
package com.automationexercise.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;
import com.automationexercise.pages.RegistrationPage;
import com.automationexercise.utils.ExcelUtils;

public class LoginTest extends BaseTest {
        

    private String filePath = System.getProperty("user.dir")
            + "/TestData/RegistrationData.xlsx";

    @DataProvider(name = "registrationData")
    public Object[][] getRegistrationData() throws IOException {

        // Read signup details from Registration sheet
        Object[][] signupData = ExcelUtils.getExcelData(
                filePath, "Registration");

        // Read account details from AccountDetails sheet
        Object[][] accountData = ExcelUtils.getExcelData(
                filePath, "AccountDetails");

        // Validate matching row counts
        if (signupData.length != accountData.length) {
            throw new IllegalArgumentException(
                    "Registration and AccountDetails sheets must have the same number of data rows."
            );
        }

        // Validate required columns
        for (int i = 0; i < signupData.length; i++) {

            if (signupData[i].length < 2) {
                throw new IllegalArgumentException(
                        "Registration sheet row " + (i + 2)
                        + " must contain Name and Email."
                );
            }

            if (accountData[i].length < 15) {
                throw new IllegalArgumentException(
                        "AccountDetails sheet row " + (i + 2)
                        + " must contain Title, Password, Day, Month,Year and First Name."
                );
            }
        }

        // Combine data from both sheets
        Object[][] combinedData = new Object[signupData.length][17];

        for (int i = 0; i < signupData.length; i++) {

            combinedData[i][0] = signupData[i][0];  // Name
            combinedData[i][1] = signupData[i][1];  // Email

            combinedData[i][2] = accountData[i][0]; // Title
            combinedData[i][3] = accountData[i][1]; // Password
            combinedData[i][4] = accountData[i][2]; // Day
            combinedData[i][5] = accountData[i][3]; // Month
            combinedData[i][6] = accountData[i][4]; // Year
            combinedData[i][7] = accountData[i][5]; // First Name
            combinedData[i][8] = accountData[i][6]; // Last Name
            combinedData[i][9] = accountData[i][7]; // Company Name
            combinedData[i][10] = accountData[i][8]; // Address
            combinedData[i][11] = accountData[i][9]; // Address2
            combinedData[i][12] = accountData[i][10]; // Country
            combinedData[i][13] = accountData[i][11]; // State
            combinedData[i][14] = accountData[i][12]; // City
            combinedData[i][15] = accountData[i][13]; // Zipcode
            combinedData[i][16] = accountData[i][14]; // Mobile Number
        }       

        return combinedData;
    }

    @Test(dataProvider = "registrationData")
    public void verifyUserRegistration(
            String name,
            String email,
            String title,
            String password,
            String day,
            String month,
            String year,
            String firstName,
            String lastName,
            String companyName,
            String address,
            String address2,
            String country,
            String state,
            String city,
            String zipcode,
            String mobileNumber 
        ) {

        // Navigate to Signup/Login page
        HomePage homePage = new HomePage(driver);

        homePage.clickSignUpLoginButton();

        // Enter initial signup details
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterSignupName(name);
        loginPage.enterSignupEmail(email);

        loginPage.clickSignupButton();

        // Account Information page
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        // Verify prefilled Name
        Assert.assertEquals(
                registrationPage.getName(),
                name,
                "Name field value does not match!"
        );

        // Verify prefilled Email
        Assert.assertEquals(
                registrationPage.getEmail(),
                email,
                "Email field value does not match!"
        );

        // Select and verify Title
        registrationPage.selectTitle(title);

        Assert.assertTrue(
                registrationPage.isTitleSelected(title),
                "Title selection failed!"
        );

        // Enter and verify Password
        registrationPage.enterPassword(password);

        Assert.assertEquals(
                registrationPage.getPasswordValue(),
                password,
                "Password field value does not match!"
        );

        // Select Date of Birth
        registrationPage.selectDay(day);
        registrationPage.selectMonth(month);
        registrationPage.selectYear(year);

        // Verify selected Date of Birth
        Assert.assertEquals(
                registrationPage.getSelectedDay(),
                day,
                "Selected day does not match!"
        );

        Assert.assertEquals(
                registrationPage.getSelectedMonth(),
                month,
                "Selected month does not match!"
        );

        Assert.assertEquals(
                registrationPage.getSelectedYear(),
                year,
                "Selected year does not match!"
        );

        // Select Newsletter checkbox
        registrationPage.selectNewsletterCheckbox();
        Assert.assertTrue(
                registrationPage.isNewsletterSelected(),
                "Newsletter checkbox is not selected!"
        );

        // Select Special Offers checkbox
        registrationPage.selectSpecialOffersCheckbox();
        Assert.assertTrue(
                registrationPage.isSpecialOffersSelected(),
                "Special Offers checkbox is not selected!"
        );

        // Scroll page method
        registrationPage.scrollToFirstNameField();
        {}

        // Enter First Name
        registrationPage.enterFirstName(firstName);
        Assert.assertEquals(
                registrationPage.getFirstName(),
                firstName,
                "First Name field value does not match!"
        );

        // Enter Last Name
        registrationPage.enterLastName(lastName);
        Assert.assertEquals(
                registrationPage.getLastName(),
                lastName,
                "Last Name field value does not match!"
        );

        // Enter Company Name
        registrationPage.enterCompanyName(companyName);
        Assert.assertEquals(
                registrationPage.getCompanyName(),
                companyName,
                "Company Name field value does not match!"
        );

        // Enter Address
        registrationPage.enterAddress(address);
        Assert.assertEquals(
                registrationPage.getAddress(),
                address,
                "Address field value does not match!"
        );

        // Enter Address2
        registrationPage.enterAddress2(address2);
        Assert.assertEquals(
                registrationPage.getAddress2(),
                address2,
                "Address2 field value does not match!"
        ); 

        // Select Country
        registrationPage.selectCountry(country);
        Assert.assertEquals(
                registrationPage.getSelectedCountry(),
                country,
                "Selected country does not match!"
        );

        // Enter State
        registrationPage.enterState(state);
        Assert.assertEquals(
                registrationPage.getState(),
                state,
                "State field value does not match!"
        );

        //Enter City
        registrationPage.enterCity(city);
        Assert.assertEquals(
                registrationPage.getCity(),
                city,
                "City field value does not match!"                  
        );  

        //Enter Zipcode
        registrationPage.enterZipcode(zipcode);
        Assert.assertEquals(
                registrationPage.getZipcode(),
                zipcode,
                "Zipcode field value does not match!"
        );

        //Enter Mobile Number
        registrationPage.enterMobileNumber(mobileNumber);
        Assert.assertEquals(
                registrationPage.getMobileNumber(),
                mobileNumber,
                "Mobile Number field value does not match!"             
        );

        // Click Create Account button
        registrationPage.clickCreateAccountButton();
        Assert.assertTrue(
                registrationPage.isAccountCreatedMessageDisplayed(),
                "Account created message is not displayed!"
        );

        // Click Continue button
        registrationPage.clickContinueButton();
        Assert.assertTrue(
                registrationPage.isLoggedInAsDisplayed(),
                "Logged in as message is not displayed!"

        );      

        // // Click Logout button
        // registrationPage.clickLogoutButton();
        // Assert.assertTrue(
        //         registrationPage.isLogoutButtonDisplayed(),
        //         "Logout button is not displayed!"
        // );   
        
        registrationPage.clickDeleteAccountButton();
        Assert.assertTrue(
                registrationPage.isSignUpLoginbutttonDisplayed(),
                "Account deleted message is not displayed!"
        );

    }
}

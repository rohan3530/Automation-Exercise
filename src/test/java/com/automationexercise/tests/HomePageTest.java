
package com.automationexercise.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.HomePage;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageIsDisplayed() {

        HomePage homePage = new HomePage(driver);

        boolean actualResult = homePage.isHomePageHeadingDisplayed();

        Assert.assertTrue(
            actualResult,
            "Automation Exercise homepage heading is not displayed!"
        );
    }

    @Test 
    public void verifyNewUserSignupIsDisplayed() {

        HomePage homePage = new HomePage(driver);

        homePage.clickSignUpLoginButton();
        boolean isNewUserSignupDisplayed = homePage.isNewUserSignupDisplayed();

        Assert.assertTrue(
            isNewUserSignupDisplayed,
            "New User Signup is not displayed!"
        );
    }
}


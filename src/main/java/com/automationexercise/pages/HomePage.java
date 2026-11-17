package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locator
    private By homePageHeading = By.xpath(
        "//h2[contains(text(),'Full-Fledged practice website for Automation Engineers')]"
    );
    private By signUpLoginButton = By.xpath("//a[contains(text(),'Signup / Login')]");

    // Page Action
    public boolean isHomePageHeadingDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(homePageHeading)
        ).isDisplayed();
    }

    public void clickSignUpLoginButton() {
        wait.until(
            ExpectedConditions.elementToBeClickable(signUpLoginButton)
        ).click();
    }

    public boolean isNewUserSignupDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'New User Signup!')]"))
        ).isDisplayed();
    }
}


package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Signup Form Locators
    private By signupName = By.xpath("//input[@data-qa='signup-name']");

    private By signupEmail = By.xpath("//input[@data-qa='signup-email']");

    private By signupButton = By.xpath("//button[@data-qa='signup-button']");

    // Page Actions
    public void enterSignupName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(signupName))
                .sendKeys(name);
    }

    public void enterSignupEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(signupEmail))
                .sendKeys(email);
    }

    public void clickSignupButton() {
        wait.until(ExpectedConditions.elementToBeClickable(signupButton))
                .click();
    }

    public boolean isAccountInformationDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//b[text()='Enter Account Information']")
                )
        ).isDisplayed();
    }
}


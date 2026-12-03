package com.automationexercise.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactUsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ContactUsPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

    // Locators
    private By contactUsButton =
            By.xpath("//a[@href='/contact_us']");

    private By getInTouchHeading =
            By.xpath("//h2[normalize-space()='Get In Touch']");

    private By nameField =
            By.xpath("//input[@data-qa='name']");
    
    private By emailField =
        By.xpath("//input[@data-qa='email']");
    
    private By subjectField =
        By.xpath("//input[@data-qa='subject']");
    
    private By messageField =
        By.xpath("//textarea[@data-qa='message']");


// Click Contact Us button
public void clickContactUsButton() { 
    wait.until(
        ExpectedConditions.elementToBeClickable(contactUsButton)
    ).click();
}

// Verify Get In Touch heading is displayed
public boolean isGetInTouchHeadingDisplayed() {
    return wait.until(
        ExpectedConditions.visibilityOfElementLocated(getInTouchHeading)
    ).isDisplayed();
}

//Name Field
public void enterName(String name) {
    wait.until(
        ExpectedConditions.visibilityOfElementLocated(nameField)
    ).sendKeys(name);
}

//Get Name Field Value
public String getName() {
    return driver.findElement(nameField).getAttribute("value");
}

//Email Field
public void enterEmail(String email) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
            .sendKeys(email);
}

//Get Email Field Value
public String getEmail() {
    return driver.findElement(emailField).getAttribute("value");
}

//Subject Field
public void enterSubject(String subject) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(subjectField))
            .sendKeys(subject);
}

public String getSubject() {
    return driver.findElement(subjectField).getAttribute("value");
}

//Message Field
public void enterMessage(String message) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(messageField))
            .sendKeys(message);
}

public String getMessage() {
    return driver.findElement(messageField).getAttribute("value");      
}

}

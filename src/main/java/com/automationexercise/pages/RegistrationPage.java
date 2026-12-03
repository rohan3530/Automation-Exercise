
package com.automationexercise.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//https://causal-backtrack-untainted.ngrok-free.dev

//  https://causal-backtrack-untainted.ngrok-free.dev

import java.time.Duration;

public class RegistrationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By titleMr = By.xpath("//input[@id='id_gender1']");

    private By titleMrs = By.xpath("//input[@id='id_gender2']");

    private By nameInput = By.xpath("//input[@data-qa='name']");

    private By emailInput = By.xpath("//input[@data-qa='email']");

    private By passwordInput = By.xpath("//input[@data-qa='password']");

    private By dayDropdown = By.xpath("//select[@data-qa='days']");

    private By monthDropdown = By.xpath("//select[@data-qa='months']");

    private By yearDropdown = By.xpath("//select[@data-qa='years']");

    private By newsletterCheckbox = By.xpath("//input[@id='newsletter']");

    private By specialOffersCheckbox = By.xpath("//input[@id='optin']");

    private By firstNameInput = By.xpath("//input[@data-qa='first_name']");
    
    private By lastNameInput =By.xpath("//input[@data-qa='last_name']");

    private By companyNameInput = By.xpath("//input[@data-qa='company']");

    private By addressInput = By.xpath("//input[@data-qa='address']");

    private By address2Input = By.xpath("//input[@data-qa='address2']");

    private By countryDropdown = By.xpath("//select[@data-qa='country']");

    private By stateInput = By.xpath("//input[@data-qa='state']");

    private By cityInput = By.xpath("//input[@data-qa='city']");

    private By zipcodeInput = By.xpath("//input[@data-qa='zipcode']");  

    private By mobileNumberInput = By.xpath("//input[@data-qa='mobile_number']");

    private By createAccountButton = By.xpath("//button[@data-qa='create-account']");   

    private By continueButton = By.xpath("//a[@data-qa='continue-button']");

    private By loggedInAsText = By.xpath("//a[contains(.,'Logged in as')]");

   // private By newUserSignupHeading = By.xpath("//h2[contains(text(),'New User Signup!')]");
   
   private By deleteAccountButton = By.xpath("//a[contains(.,'Delete Account')]");

    // Page Actions

    public void selectTitle(String title) {

        if (title.equalsIgnoreCase("Mr")) {

            wait.until(ExpectedConditions.elementToBeClickable(titleMr)).click();

        } else if (title.equalsIgnoreCase("Mrs")) {

            wait.until(ExpectedConditions.elementToBeClickable(titleMrs)).click();

        } else {

            throw new IllegalArgumentException("Invalid title: " + title);
        }
    }

    public String getName() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(nameInput)
        ).getAttribute("value");
    }

    public String getEmail() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailInput)
        ).getAttribute("value");
    }

    public void enterPassword(String password) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordInput)
        ).sendKeys(password);
    }

    public String getPasswordValue() {

    return wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordInput)
    ).getAttribute("value");
}

    public boolean isTitleSelected(String title) {

        if (title.equalsIgnoreCase("Mr")) {
            return driver.findElement(titleMr).isSelected();
        }

        if (title.equalsIgnoreCase("Mrs")) {
            return driver.findElement(titleMrs).isSelected();
        }

        throw new IllegalArgumentException("Invalid title: " + title);
    }

    //Date of Birth Selectors
    public void selectDay(String day) {

    Select select = new Select(
            wait.until(ExpectedConditions.visibilityOfElementLocated(dayDropdown))
    );

    select.selectByVisibleText(day);
}
    //Date of Birth Selectors
public void selectMonth(String month) {

    Select select = new Select(
            wait.until(ExpectedConditions.visibilityOfElementLocated(monthDropdown))
    );

    select.selectByVisibleText(month);
}
    //Date of Birth Selectors
public void selectYear(String year) {

    Select select = new Select(
            wait.until(ExpectedConditions.visibilityOfElementLocated(yearDropdown))
    );

    select.selectByVisibleText(year);
}
public String getSelectedDay() {
    return new Select(driver.findElement(dayDropdown))
            .getFirstSelectedOption().getText();
}

public String getSelectedMonth() {
    return new Select(driver.findElement(monthDropdown))
            .getFirstSelectedOption().getText();
}

public String getSelectedYear() {
    return new Select(driver.findElement(yearDropdown))
            .getFirstSelectedOption().getText();
}

// Additional methods for newsletter checkbox
public void selectNewsletterCheckbox() {

    WebElement checkbox = wait.until(
            ExpectedConditions.elementToBeClickable(newsletterCheckbox)
    );

    if (!checkbox.isSelected()) {
        checkbox.click();
    }
}
public boolean isNewsletterSelected() {
    return driver.findElement(newsletterCheckbox).isSelected();
}

// Additional methods for Special Offers checkbox
public void selectSpecialOffersCheckbox() {

    WebElement checkbox = wait.until(
            ExpectedConditions.elementToBeClickable(specialOffersCheckbox)
    );

    if (!checkbox.isSelected()) {
        checkbox.click();
    }
}
public boolean isSpecialOffersSelected() {
    return driver.findElement(specialOffersCheckbox).isSelected();
}

//Scroll Page to Element
public void scrollToFirstNameField() {

    WebElement element = wait.until(
            ExpectedConditions.presenceOfElementLocated(firstNameInput)
    );

    JavascriptExecutor js = (JavascriptExecutor) driver;

    js.executeScript(
            "arguments[0].scrollIntoView({block: 'center'});",
            element
    );
}

// Enter First Name
public void enterFirstName(String firstName) {

    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(firstNameInput)
    );

    element.clear();
    element.sendKeys(firstName);
}

// Get First Name field value
public String getFirstName() {

    return driver.findElement(firstNameInput)
            .getAttribute("value");
}

//Enter Last Name 
public void enterLastName(String lastName) {

    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(lastNameInput)
    );

    element.clear();
    element.sendKeys(lastName);  
}
//Get Last Name field value
public String getLastName() {   

    return driver.findElement(lastNameInput)
            .getAttribute("value"); 
}

// Enter Company Name
public void enterCompanyName(String companyName) {  

    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(companyNameInput)
    );

    element.clear();
    element.sendKeys(companyName);  

}

// Get Company Name field value
public String getCompanyName() {    

    return driver.findElement(companyNameInput)
            .getAttribute("value");     
}

// Enter Address
public void enterAddress(String address) {

    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(addressInput)
    );

    element.clear();
    element.sendKeys(address);  
    
}
 // Get Address field value
public String getAddress() {    

    return driver.findElement(addressInput)
            .getAttribute("value");     
}

//Enter Address2
public void enterAddress2(String address2) {    

    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(address2Input)
    );

    element.clear();
    element.sendKeys(address2);  
    
}

//Get Address2 field value  
public String getAddress2() {    

    return driver.findElement(address2Input)
            .getAttribute("value");        
}

// Select Country
public void selectCountry(String country) {     

    Select select = new Select(
            wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown))
    );

    select.selectByVisibleText(country);
    
}
// Get selected Country
public String getSelectedCountry() {
    
    return new Select(driver.findElement(countryDropdown))
            .getFirstSelectedOption().getText();
}

//Enter State
public void enterState(String state) {
        
    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(stateInput)
    );

    element.clear();
    element.sendKeys(state);  
    
}

//Get State field value
public String getState() {
    return driver.findElement(stateInput)
            .getAttribute("value");
}
// Enter City
public void enterCity(String city) {        
    
    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(cityInput)
    );

    element.clear();
    element.sendKeys(city); 
   
}
//Get City field value
public String getCity(){
    return driver.findElement(cityInput)
            .getAttribute("value");
}

//Enter Zipcode
public void enterZipcode(String zipcode) {
        
    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(zipcodeInput)
    );

    element.clear();
    element.sendKeys(zipcode); 
}

//Get Zipcode field value
public String getZipcode() {
    return driver.findElement(zipcodeInput)
            .getAttribute("value");

}

//Enter Mobile Number
public void enterMobileNumber(String mobileNumber) {
        
    WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(mobileNumberInput)
    );

    element.clear();
    element.sendKeys(mobileNumber);  
     try {
        Thread.sleep(10000); // Optional: Add a short wait to ensure the input is registered
    } catch (InterruptedException e) {
        e.printStackTrace();
    } 
}
//Get Mobile Number field value
public String getMobileNumber() {
    return driver.findElement(mobileNumberInput)

            .getAttribute("value");         
}
//Click Create Account Button
public void clickCreateAccountButton() {
    WebElement button = wait.until(
            ExpectedConditions.elementToBeClickable(createAccountButton)
    );
    button.click();
}

public boolean isAccountCreatedMessageDisplayed() {
    return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//b[normalize-space()='Account Created!']")
            )
    ).isDisplayed();    
}
//Click Continue Button
public void clickContinueButton() {
    WebElement button = wait.until(
            ExpectedConditions.elementToBeClickable(continueButton)
    );
    button.click();

}

public boolean isLoggedInAsDisplayed() {
    return wait.until(
            ExpectedConditions.visibilityOfElementLocated(loggedInAsText)
    ).isDisplayed();
}

// //Click on the log out button
// public void clickLogoutButton() {
//     WebElement logoutButton = wait.until(
//             ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'Logout')]")
//             )
//     );
//     logoutButton.click();   
// }
// public boolean isLogoutButtonDisplayed() {
//     return wait.until(
//             ExpectedConditions.visibilityOfElementLocated(newUserSignupHeading)
//             ).isDisplayed();
// }

//Click on the Delete Account button
public void clickDeleteAccountButton() {
    WebElement deleteButton = wait.until(
            ExpectedConditions.elementToBeClickable(deleteAccountButton)
    );
    deleteButton.click();


}
//Signup Form Locators
public boolean isSignUpLoginbutttonDisplayed() {
    return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[@href='/login' and contains(.,'Signup / Login')]")
            )
    ).isDisplayed();
}
}







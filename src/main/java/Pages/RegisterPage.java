package Pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
import driver.DriverFactory;
 
public class RegisterPage {
 
    WebDriver driver;
 
    public RegisterPage() {
        driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }
 
    // Register Link
    @FindBy(className = "ico-register")
    WebElement registerLink;
 
    // Gender
    @FindBy(id = "gender-male")
    WebElement maleRadio;
 
    @FindBy(id = "gender-female")
    WebElement femaleRadio;
 
    // First Name
    @FindBy(id = "FirstName")
    WebElement firstName;
 
    // Last Name
    @FindBy(id = "LastName")
    WebElement lastName;
 
    // Email
    @FindBy(id = "Email")
    WebElement email;
 
    // Password
    @FindBy(id = "Password")
    WebElement password;
 
    // Confirm Password
    @FindBy(id = "ConfirmPassword")
    WebElement confirmPassword;
 
    // Register Button
    @FindBy(id = "register-button")
    WebElement registerButton;
 
    // Success Message
    @FindBy(className = "result")
    WebElement successMessage;
    
    @FindBy(xpath="//span[@for='Email']")
    WebElement emailError;
     
    @FindBy(xpath="//span[@for='ConfirmPassword']")
    WebElement confirmPasswordError;
     
    @FindBy(xpath="//div[@class='validation-summary-errors']")
    WebElement validationSummary;
     
 
    // Methods
 
    public void clickRegisterLink() {
        registerLink.click();
    }
 
    public void selectMale() {
        maleRadio.click();
    }
 
    public void enterFirstName(String fname) {
        firstName.sendKeys(fname);
    }
 
    public void enterLastName(String lname) {
        lastName.sendKeys(lname);
    }
 
    public void enterEmail(String mail) {
        email.sendKeys(mail);
    }
 
    public void enterPassword(String pass) {
        password.sendKeys(pass);
    }
 
    public void enterConfirmPassword(String cpass) {
        confirmPassword.sendKeys(cpass);
    }
 
    public void clickRegisterButton() {
        registerButton.click();
    }
 
    public String getSuccessMessage() {
        return successMessage.getText();
    }
    public String generateRandomEmail() {
    	    return "afrin" + System.currentTimeMillis()+ "@gmail.com";
    }
    public String getEmailError() {
        return emailError.getText();
    }
     
    public String getPasswordMismatchError() {
        return confirmPasswordError.getText();
    }
     
    public String getValidationSummary() {
        return validationSummary.getText();
    }
}
 

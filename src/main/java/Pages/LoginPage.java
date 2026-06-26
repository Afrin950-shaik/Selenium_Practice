package Pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
import driver.DriverFactory;
 
public class LoginPage {
 
    WebDriver driver;
 
    public LoginPage() {
        driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }
 
    @FindBy(linkText = "Log in")
    WebElement loginLink;
 
    @FindBy(id = "Email")
    WebElement email;
 
    @FindBy(id = "Password")
    WebElement password;
 
    @FindBy(xpath = "//input[@value='Log in']")
    WebElement loginButton;
    
    @FindBy(xpath="//div[@class='validation-summary-errors']")
    WebElement loginError;
 
    public void clickLoginLink() {
        loginLink.click();
    }
 
    public void enterEmail(String mail) {
        email.clear();
        email.sendKeys(mail);
    }
 
    public void enterPassword(String pwd) {
        password.clear();
        password.sendKeys(pwd);
    }
 
    public void clickLoginButton() {
        loginButton.click();
    }
    public String getLoginError() {
        return loginError.getText();
    }
    
}
 

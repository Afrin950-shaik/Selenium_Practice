package Pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
import driver.DriverFactory;
 
public class CheckOutPage {
 
    WebDriver driver;
 
    public CheckOutPage() {
        driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }
 
    @FindBy(id = "termsofservice")
    WebElement termsOfService;
 
    @FindBy(id = "checkout")
    WebElement checkoutButton;
 
    public void acceptTerms() {
        termsOfService.click();
    }
 
    public void clickCheckout() {
        checkoutButton.click();
    }
}

package Pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
import driver.DriverFactory;
 
public class CartPage {
 
    WebDriver driver;
 
    public CartPage() {
        driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }
 
    @FindBy(xpath = "//input[@value='Add to cart']")
    WebElement addToCartButton;
 
    @FindBy(linkText = "Shopping cart")
    WebElement shoppingCartLink;

    @FindBy(id = "termsofservice")
    WebElement termsCheckbox;

    @FindBy(id = "checkout")
    WebElement checkoutButton;

    public void openCart() {
        shoppingCartLink.click();
    }

    public void acceptTerms() {
        termsCheckbox.click();
    }

    public void clickCheckout() {
        checkoutButton.click();
    }

    public void clickAddToCart() {
    		addToCartButton.click();
}

}

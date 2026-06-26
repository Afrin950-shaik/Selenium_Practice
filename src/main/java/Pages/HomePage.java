package Pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverFactory;

public class HomePage {

    WebDriver driver;

    public HomePage() {
        driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "small-searchterms")
    WebElement searchBox;

    @FindBy(xpath = "//input[@value='Search']")
    WebElement searchButton;

    @FindBy(linkText = "Log out")
    WebElement logoutLink;

    public void enterProduct(String product) {
        searchBox.clear();
        searchBox.sendKeys(product);
    }

    public void clickSearch() {
        searchButton.click();
    }

    
    public boolean isUserLoggedIn() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(logoutLink));

        return logoutLink.isDisplayed();
    }
    @FindBy(css = ".product-item")
    java.util.List<WebElement> products;

    public boolean isSearchResultDisplayed() {

    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    				wait.until(ExpectedConditions.visibilityOfAllElements(products));

    					return products.size() > 0;

    }
}
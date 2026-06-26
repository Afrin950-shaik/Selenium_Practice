package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverFactory;

public class SearchPage {
	
	 WebDriver driver;
	 
	    public SearchPage() {
	        driver = DriverFactory.getDriver();
	        PageFactory.initElements(driver, this);
	    }
	 
	    @FindBy(id = "small-searchterms")
	    WebElement searchBox;
	 
	    @FindBy(xpath = "//input[@value='Search']")
	    WebElement searchButton;
	 
	    public void searchProduct(String product) {
	        searchBox.clear();
	        searchBox.sendKeys(product);
	    }
	 
	    public void clickSearch() {
	        searchButton.click();
	    }
	 
	    public String getPageTitle() {
	        return driver.getTitle();
	    }

	    public void openLaptopProduct() {

	    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    			wait.until(
	    					ExpectedConditions.elementToBeClickable(
	    							By.linkText("14.1-inch Laptop")
            )
        ).click();
    }


}

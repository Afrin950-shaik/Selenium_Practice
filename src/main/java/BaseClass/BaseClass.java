package BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import driver.DriverFactory;

public class BaseClass {
	 public static WebDriver driver;
	 
	    public void launchBrowser() {
	 
	        //WebDriverManager.chromedriver().setup();
	 
	        driver = new ChromeDriver();
	        DriverFactory.setDriver(driver);
	 
	        driver.manage().window().maximize();
	 
	        driver.get("https://demowebshop.tricentis.com/");
	    }
	 
	    public void closeBrowser() {
	 
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	 
	    public WebDriver getDriver() {
	        return driver;
	    }

	
}

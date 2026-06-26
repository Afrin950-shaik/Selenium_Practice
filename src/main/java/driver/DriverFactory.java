package driver;

import org.openqa.selenium.WebDriver;

public class DriverFactory {
	
	private static WebDriver driver;
	 
    public static void setDriver(WebDriver webDriver) {
        driver = webDriver;
    }
 
    public static WebDriver getDriver() {
        return driver;
    }

	
}

package utilities;



import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
 
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
 
public class ScreenshotUtility {
 
    public static void takeScreenshot(WebDriver driver, String testName) {
 
        TakesScreenshot ts = (TakesScreenshot) driver;
 
        File source = ts.getScreenshotAs(OutputType.FILE);
 
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
 
        File destination = new File(
                "Screenshots/" + testName + "_" + timeStamp + ".png");
 
        try {
            FileUtils.copyFile(source, destination);
            System.out.println("Screenshot saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
 
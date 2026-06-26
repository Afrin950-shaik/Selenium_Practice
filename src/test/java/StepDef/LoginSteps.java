package StepDef;
 
import org.testng.Assert;

import Pages.HomePage;
import Pages.LoginPage;
import driver.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ScreenshotUtility;
 
public class LoginSteps {
 
    LoginPage loginPage;
 
    @Given("User is on Demo Web Shop Login page")
    public void user_is_on_demo_web_shop_login_page() {
 
        loginPage = new LoginPage();
        loginPage.clickLoginLink();
    }
 
    @When("User enters login email {string}")
    public void user_enters_login_email(String email) {
 
        loginPage.enterEmail(email);
    }
 
    @When("User enters login password {string}")
    public void user_enters_login_password(String password) {
 
        loginPage.enterPassword(password);
    }
 
    @When("User clicks Login button")
    public void user_clicks_login_button() {
 
        loginPage.clickLoginButton();
        //ScreenshotUtility.takeScreenshot(DriverFactory.getDriver(),"LoginPage");
    }
 
    @Then("User should login successfully")
    public void user_should_login_successfully() {
    		HomePage home = new HomePage();

        Assert.assertTrue(home.isUserLoggedIn(), "Login failed");
    }
    @Then("Invalid login message should be displayed")
    public void invalid_login_message_should_be_displayed() {
     
        Assert.assertTrue(
                loginPage.getLoginError()
                .contains("Login was unsuccessful"));
    }
}
 
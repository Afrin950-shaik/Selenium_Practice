package StepDef;

import io.cucumber.java.en.*;
import utilities.ScreenshotUtility;

import org.testng.Assert;
import Pages.RegisterPage;
import driver.DriverFactory;
 
public class RegisterSteps {
 
    RegisterPage registerPage;
 
    @Given("User is on Demo Web Shop Register page")
    public void user_is_on_demo_web_shop_register_page() {
        registerPage = new RegisterPage();
        registerPage.clickRegisterLink();
    }
 
    @When("User selects gender")
    public void user_selects_gender() {
        registerPage.selectMale();
    }
 
    @When("User enters first name {string}")
    public void user_enters_first_name(String fname) {
        registerPage.enterFirstName(fname);
    }
 
    @When("User enters last name {string}")
    public void user_enters_last_name(String lname) {
        registerPage.enterLastName(lname);
    }
 
    @When("User enters email {string}")
    public void user_enters_email(String email) {
    	    if(email.equals("random")) {
    	    		email=registerPage.generateRandomEmail();
    	    }
        registerPage.enterEmail(email);
    }
 
    @When("User enters password {string}")
    public void user_enters_password(String password) {
        registerPage.enterPassword(password);
    }
 
    @When("User enters confirm password {string}")
    public void user_enters_confirm_password(String password) {
        registerPage.enterConfirmPassword(password);
    }
 
    @When("User clicks Register button")
    public void user_clicks_register_button() {
        registerPage.clickRegisterButton();
        //ScreenshotUtility.takeScreenshot(DriverFactory.getDriver(),"RegisterPage");
    }
 
    @Then("Registration should be successful")
    public void registration_should_be_successful() {
        Assert.assertEquals(registerPage.getSuccessMessage(),
                "Your registration completed");
    }
    @Then("Invalid email error should be displayed")
    public void invalid_email_error_should_be_displayed() {
     
        Assert.assertTrue(
                registerPage.getEmailError().contains("Wrong email"));
    }
     
    @Then("Password mismatch error should be displayed")
    public void password_mismatch_error_should_be_displayed() {
     
        Assert.assertTrue(
                registerPage.getPasswordMismatchError()
                .contains("The password and confirmation password do not match."));
    }
     
    @Then("Existing email error should be displayed")
    public void existing_email_error_should_be_displayed() {
     
        Assert.assertTrue(
                registerPage.getValidationSummary()
                .contains("The specified email already exists"));
    }
    @Then("Mandatory field errors should be displayed")
    public void mandatory_field_errors_should_be_displayed() {
        // Write code here that turns the phrase above into concrete actions
        //throw new io.cucumber.java.PendingException();
    }
}
 

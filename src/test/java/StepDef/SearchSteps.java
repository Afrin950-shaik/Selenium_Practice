package StepDef;

import org.testng.Assert;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.SearchPage;
import driver.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ScreenshotUtility;

public class SearchSteps {
	
	private HomePage homePage;
	 
	@Given("User is on Demo Web Shop home page")
	public void user_is_on_demo_web_shop_home_page() {
	 
	    LoginPage login = new LoginPage();
	 
	    login.clickLoginLink();
	    login.enterEmail("sa0542717@gmail.com");
	    login.enterPassword("Afrin*123");
	    login.clickLoginButton();
	 
	    SearchPage searchPage = new SearchPage();
	    homePage = new HomePage();
	}
 
    @When("User enters {string} in the search box")
    public void user_enters_in_the_search_box(String product) {
        homePage.enterProduct(product);
    }
 
    @When("User clicks the Search button")
    public void user_clicks_the_search_button() {
        homePage.clickSearch();
        //ScreenshotUtility.takeScreenshot(DriverFactory.getDriver(),"SearchPage");
    }
 
    @Then("Search results should be displayed")
    public void search_results_should_be_displayed() {
        //System.out.println("Search completed successfully.");
    		Assert.assertTrue(homePage.isSearchResultDisplayed(),"Search results not displayed");

    }

}

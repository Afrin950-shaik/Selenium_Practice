package StepDef;
import org.testng.Assert;

import Pages.CartPage;
import Pages.LoginPage;
import Pages.SearchPage;
import driver.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ScreenshotUtility;
 
public class CartSteps {
 
    LoginPage loginPage;
    SearchPage searchPage;
    CartPage cartPage;
 
    @Given("User is logged in")
    public void user_is_logged_in() {
 
        loginPage = new LoginPage();
 
        loginPage.clickLoginLink();
        loginPage.enterEmail("sa0542717@gmail.com");
        loginPage.enterPassword("Afrin*123");
        loginPage.clickLoginButton();
 
        searchPage = new SearchPage();
        cartPage = new CartPage();
    }
 
    @When("User searches for {string}")
    public void user_searches_for(String product) {
 
        searchPage.searchProduct(product);
        searchPage.clickSearch();
    }
 
    @When("User opens the Laptop product")
    public void user_opens_the_laptop_product() {
 
    		searchPage.openLaptopProduct();
    }
 
    @When("User clicks Add to Cart")
    public void user_clicks_add_to_cart() {
 
        cartPage.openCart();
        //ScreenshotUtility.takeScreenshot(DriverFactory.getDriver(),"Cart");
    }
 
    @Then("Product should be added to Shopping Cart")
    public void product_should_be_added_to_shopping_cart() {
 
        Assert.assertTrue(
            DriverFactory.getDriver().getPageSource().contains("Shopping cart"));
    }
}

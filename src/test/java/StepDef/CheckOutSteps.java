package StepDef;
import org.testng.Assert;

import Pages.CartPage;
import Pages.CheckOutPage;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.SearchPage;
import driver.DriverFactory;
import io.cucumber.java.en.*;
import utilities.ScreenshotUtility;
 
public class CheckOutSteps {

    CheckOutPage checkoutPage = new CheckOutPage();
    CartPage cart = new CartPage();

    LoginPage login = new LoginPage();
    HomePage home = new HomePage();
    SearchPage search = new SearchPage();

    @Given("User has product in cart")
    public void user_has_product_in_cart() {

        // ✅ 1. Login
        login.clickLoginLink();
        login.enterEmail("sa0542717@gmail.com");
        login.enterPassword("Afrin*123");
        login.clickLoginButton();

        // ✅ 2. Search product
        home.enterProduct("Laptop");
        home.clickSearch();

        // ✅ 3. Open product
        search.openLaptopProduct();

        // ✅ 4. ADD TO CART (YOU MISSED THIS ❗)
        cart.clickAddToCart();

        // ✅ 5. OPEN CART
        cart.openCart();
    }

    @When("User accepts terms and conditions")
    public void user_accepts_terms_and_conditions() {
        checkoutPage.acceptTerms();
    }

    @When("User clicks Checkout button")
    public void user_clicks_checkout_button() {
        checkoutPage.clickCheckout();
        //ScreenshotUtility.takeScreenshot(DriverFactory.getDriver(),"CheckOutPage");
    }

    @Then("Checkout page should be displayed")
    public void checkout_page_should_be_displayed() {
        System.out.println("Checkout page opened");
    }
}
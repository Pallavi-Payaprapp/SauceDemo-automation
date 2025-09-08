package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import com.saucedemo_automation.base.BaseTest;
import com.saucedemo_automation.pages.*;

public class EndToEndSteps extends BaseTest {

    private LoginPage loginPage;
    private ProductsPage prodPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private CheckoutOverviewPage overviewPage;
    private CheckoutCompletePage completePage;

    @Given("user is on the SauceDemo login page")
    public void user_is_on_the_saucedemo_login_page() {
        // Use the static driver from BaseTest
        loginPage = new LoginPage(BaseTest.driver);
        prodPage = new ProductsPage(BaseTest.driver);
        cartPage = new CartPage(BaseTest.driver);
        checkoutPage = new CheckoutPage(BaseTest.driver);
        overviewPage = new CheckoutOverviewPage(BaseTest.driver);
        completePage = new CheckoutCompletePage(BaseTest.driver);

        BaseTest.driver.get("https://www.saucedemo.com/");
    }

    @When("user logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
    }

    @Then("products page should be displayed")
    public void products_page_should_be_displayed() {
        Assert.assertTrue(prodPage.isPageDisplayed(), "Products page not displayed after login.");
    }

    @When("user adds {string} to the cart")
    public void user_adds_to_the_cart(String productName) {
        if ("Sauce Labs Backpack".equalsIgnoreCase(productName)) {
            prodPage.addBackpackToCart();
        }
    }

    @When("user navigates to the cart")
    public void user_navigates_to_the_cart() {
        prodPage.goToCart();
    }

    @Then("{string} should be present in the cart")
    public void product_should_be_present_in_the_cart(String productName) {
        Assert.assertTrue(cartPage.isProductInCart(productName), productName + " not found in cart.");
    }

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() {
        cartPage.clickCheckout();
    }

    @When("user enters checkout details {string} {string} {string}")
    public void user_enters_checkout_details(String firstName, String lastName, String postalCode) {
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterPostalCode(postalCode);
    }

    @When("user continues checkout")
    public void user_continues_checkout() {
        checkoutPage.clickContinue();
    }

    @Then("{string} should be displayed in the checkout overview")
    public void product_should_be_displayed_in_the_checkout_overview(String productName) {
        Assert.assertTrue(overviewPage.isProductDisplayed(productName), productName + " not visible in checkout overview.");
    }

    @When("user finishes the order")
    public void user_finishes_the_order() {
        overviewPage.clickFinish();
    }

    @Then("order confirmation should be displayed")
    public void order_confirmation_should_be_displayed() {
        Assert.assertTrue(completePage.isOrderComplete(), "Order completion message not displayed.");
    }

    @Then("user goes back home and logs out")
    public void user_goes_back_home_and_logs_out() {
        completePage.clickBackHome();
        prodPage.logout();
    }
}

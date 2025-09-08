package com.saucedemo_automation.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.saucedemo_automation.base.BaseTest;
import com.saucedemo_automation.pages.CartPage;
import com.saucedemo_automation.pages.CheckoutCompletePage;
import com.saucedemo_automation.pages.CheckoutOverviewPage;
import com.saucedemo_automation.pages.CheckoutPage;
import com.saucedemo_automation.pages.LoginPage;
import com.saucedemo_automation.pages.ProductsPage;

public class test extends BaseTest{
	//Page objects
	LoginPage loginPage;
    ProductsPage prodPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;
    CheckoutOverviewPage overviewPage;
    CheckoutCompletePage completePage;
    
    @BeforeMethod
    public void init() {
    	//Initialize all pages before each test
        loginPage=new LoginPage(driver);
        prodPage=new ProductsPage(driver);
        cartPage=new CartPage(driver);
        checkoutPage=new CheckoutPage(driver);
        overviewPage=new CheckoutOverviewPage(driver);
        completePage=new CheckoutCompletePage(driver);
    }
   
  @Test(priority=1)
  public void completePurchaseFlowAndLogout() throws InterruptedException {
	  test=extent.createTest("TC_endToend_051 - Purchase Single Product");
	  //Step1:Login
      loginPage.enterUsername("standard_user");
      loginPage.enterPassword("secret_sauce");
      loginPage.clickLogin();
      Thread.sleep(2000);
      Assert.assertTrue(prodPage.isPageDisplayed(), "Products page not displayed after login.");
      test.pass("User logged in successfully");
      
      //Step2:Add product to cart
      prodPage.addBackpackToCart();
      Thread.sleep(2000);
      test.info("Added Backpack to cart.");
      
      //Step3:Verify cart
      prodPage.goToCart();
      Thread.sleep(2000);
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"),"Backpack not found in cart.");
      test.pass("Verified Backpack in cart.");
      
      //Step4:Checkout
      cartPage.clickCheckout();
      checkoutPage.enterFirstName("Ram");
      checkoutPage.enterLastName("Singh");
      checkoutPage.enterPostalCode("12345");
      Thread.sleep(1000);
      checkoutPage.clickContinue();
      Thread.sleep(2000);
      
      //Step5:Verify product in overview
      Assert.assertTrue(overviewPage.isProductDisplayed("Sauce Labs Backpack"),"Backpack not visible in checkout overview.");
      test.pass("Verified product in checkout overview.");
      
      //Step6:Finish order
      overviewPage.clickFinish();
      Thread.sleep(2000);
      Assert.assertTrue(completePage.isOrderComplete(), "Order completion message not displayed.");
      test.pass("Order completed successfully.");
      
      //Step7:Back to home and logout
      completePage.clickBackHome();
      Thread.sleep(2000);
      prodPage.logout();
      test.pass("Single product checkout flow completed successfully");
  }
  
  @Test(priority=2)
  public void verifyMultipleProductsPurchase() throws InterruptedException { 
	  test=extent.createTest("TC_endToend_052 - Purchase Multiple Products");
	  
	  //Login
	  loginPage.enterUsername("standard_user");
      loginPage.enterPassword("secret_sauce");
      loginPage.clickLogin();
      Thread.sleep(2000);
      Assert.assertTrue(prodPage.isPageDisplayed(), "Products page not displayed after login.");
      test.pass("User logged in successfully");

      //Add multiple products
      prodPage.sortProducts("lohi");
      Thread.sleep(2000);
      test.info("Sorted products by Low to High.");
      prodPage.addOnesieToCart();
      prodPage.addBikeLightToCart();
      Thread.sleep(3000);
      test.info("Added onsie and bike light to cart.");
      
      //Verify in cart
      prodPage.goToCart();
      Thread.sleep(2000);
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Onesie"),"Onesie not found in cart.");
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Bike Light"), "Bike Light not found in cart.");
      test.pass("Verified multiple products in cart.");
      
      //Checkout
      cartPage.clickCheckout();
      checkoutPage.enterFirstName("Ram");
      checkoutPage.enterLastName("Singh");
      checkoutPage.enterPostalCode("12345");
      Thread.sleep(1000);
      checkoutPage.clickContinue();
      Thread.sleep(2000);
      test.info("Entered checkout information and continued");
      
      //Verify products in overview
      Assert.assertTrue(overviewPage.isProductDisplayed("Sauce Labs Onesie"),"Onesie not visible in overview.");
      Assert.assertTrue(overviewPage.isProductDisplayed("Sauce Labs Bike Light"), "Bike Light not visible in overview.");
      test.pass("Verified products in checkout overview.");
      
      //Finish
      overviewPage.clickFinish();
      Thread.sleep(2000);
      Assert.assertTrue(completePage.isOrderComplete(), "Order completion message not displayed.");
      test.pass("Order completed successfully");
      
      completePage.clickBackHome();
      prodPage.logout();
      test.pass("Multiple product checkout flow completed successfully");

	  

	  
  }
  
  @Test(priority=3)
  public void verifyContinueShoppingFlow() throws InterruptedException {
	  test = extent.createTest("TC_endToend_053 - Continue Shopping Flow");
	  
	  //Login
	  loginPage.enterUsername("standard_user");
      loginPage.enterPassword("secret_sauce");
      loginPage.clickLogin();
      Thread.sleep(2000);
      Assert.assertTrue(prodPage.isPageDisplayed(), "Products page not displayed after login.");
      test.pass("User logged in successfully");
      
      //Add first product
      prodPage.addBackpackToCart();
      Thread.sleep(2000);
      test.info("Added Backpack in cart");
      prodPage.goToCart();
      Thread.sleep(2000);
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"),"Backpack not found in cart.");
      test.pass("Verified Backpack in cart.");
      
      
      //Continue shopping and add another product
      cartPage.clickContinueShopping();
      Thread.sleep(2000);
      test.info("Clicked Continue Shopping.");
      prodPage.addBikeLightToCart();
      Thread.sleep(2000);
      test.info("Added Bike Light to cart.");
      prodPage.goToCart();
      Thread.sleep(2000);
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Bike Light"),"Bike Light not found in cart.");
      test.pass("Verified Bike Light in cart.");
      
      //Checkout flow
      cartPage.clickCheckout();
      checkoutPage.enterFirstName("Ram");
      checkoutPage.enterLastName("Singh");
      checkoutPage.enterPostalCode("12345");
      Thread.sleep(1000);
      checkoutPage.clickContinue();
      Thread.sleep(2000);
      test.info("Entered checkout information and continued.");
      
      //Verify both products
      Assert.assertTrue(overviewPage.isProductDisplayed("Sauce Labs Backpack"), "Backpack not visible in overview.");
      Assert.assertTrue(overviewPage.isProductDisplayed("Sauce Labs Bike Light"),"Bike Light not visible in overview.");
      test.pass("Verified both products in checkout overview.");
      
      //Finish
      overviewPage.clickFinish();
      Thread.sleep(2000);
      Assert.assertTrue(completePage.isOrderComplete(),"Order completion message not displayed.");
      test.pass("Order completed successfully.");
      completePage.clickBackHome();
      prodPage.logout();
      test.pass("User continued shopping, added more products, and successfully completed checkout.");
      
	  
  }
  
  @Test(priority=4)
  public void verifyCartPersistenceAfterLogoutLogin() throws InterruptedException {
	  test=extent.createTest("TC_endToend_054 - Verify cart persistence across logout and login");
	  
	  //Login and add products
	  loginPage.enterUsername("standard_user");
      loginPage.enterPassword("secret_sauce");
      loginPage.clickLogin();
      Thread.sleep(3000);
      Assert.assertTrue(prodPage.isPageDisplayed(), "Products page not displayed after login.");
      test.pass("User logged in successfully");

      prodPage.addBackpackToCart();
      Thread.sleep(2000);
      prodPage.addBikeLightToCart();
      Thread.sleep(2000);
      test.info("Added Backpack and Bike Light to cart.");
      prodPage.goToCart();
      Thread.sleep(2000);
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "Backpack not found in cart.");
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Bike Light"), "Bike Light not found in cart.");
      test.pass("Verified products in cart.");
      
      //Logout and Login again
      prodPage.logout();
      Thread.sleep(1000);
      test.info("User logged out.");
      loginPage.enterUsername("standard_user");
      loginPage.enterPassword("secret_sauce");
      loginPage.clickLogin();
      Thread.sleep(2000);
      Assert.assertTrue(prodPage.isPageDisplayed(), "Products page not displayed after re-login.");
      test.pass("User logged in again.");
      
      //Verify cart persistence
      prodPage.goToCart();
      Thread.sleep(2000);
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "Backpack not persisted in cart after re-login.");
      Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Bike Light"), "Bike Light not persisted in cart after re-login.");
      test.pass("Verified cart persistence after re-login.");
      
      //Checkout flow
      cartPage.clickCheckout();
      checkoutPage.enterFirstName("Ram");
      checkoutPage.enterLastName("Singh");
      checkoutPage.enterPostalCode("12345");
      Thread.sleep(1000);
      checkoutPage.clickContinue();
      Thread.sleep(2000);
      test.info("Entered checkout information and continued.");
      
      
      Assert.assertTrue(overviewPage.isProductDisplayed("Sauce Labs Backpack"), "Backpack not visible in overview.");
      Assert.assertTrue(overviewPage.isProductDisplayed("Sauce Labs Bike Light"), "Bike Light not visible in overview.");
      test.pass("Verified persisted products in checkout overview.");
      
      //Finish
      overviewPage.clickFinish();
      Assert.assertTrue(completePage.isOrderComplete(), "Order completion message not displayed.");
      test.pass("Order completed successfully.");
      
      completePage.clickBackHome();
      prodPage.logout();
      test.pass("Cart persisted after logout/login and checkout completed successfully.");
      
      

      
	  
	  
  }
  
  @Test(priority=5)
  public void tc_063_removeProductDuringCheckout() throws InterruptedException {
      test = extent.createTest("TC_063 Remove Product During Checkout");

      //Login
      loginPage.enterUsername("standard_user");
      loginPage.enterPassword("secret_sauce");
      loginPage.clickLogin();
      Thread.sleep(3000);
      test.pass("User logged in successfully");

      //Add products and remove one
      prodPage.addBackpackToCart();
      prodPage.addTShirtRedToCart();
      Thread.sleep(2000);
      test.info("Added Backpack and T-Shirt to cart.");
      prodPage.goToCart();
      Thread.sleep(2000);
      cartPage.removeTShirtFromCart();
      test.info("Removed T-shirt from cart before checkout.");
      

      //Checkout flow
      cartPage.clickCheckout();
      checkoutPage.enterFirstName("Ram");
      checkoutPage.enterLastName("Singh");
      checkoutPage.enterPostalCode("12345");
      Thread.sleep(1000);
      checkoutPage.clickContinue();
      Thread.sleep(2000);
      test.info("Entered checkout information and continued.");
      
      //Verify removed product is not shown
      Assert.assertTrue(overviewPage.isProductDisplayed("Sauce Labs Backpack"));
      Assert.assertFalse(driver.getPageSource().contains("Sauce Labs Bolt T-Shirt"));
      test.pass("Verified removed product is not displayed in checkout overview.");



      //Finish
      overviewPage.clickFinish();
      Assert.assertTrue(completePage.isOrderComplete());
      test.pass("Order completed successfully.");

      completePage.clickBackHome();
      prodPage.logout();
      test.pass("Removed product and placed order successfully");
  }
  
  
  
  
  
}

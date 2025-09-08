package com.saucedemo_automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	private WebDriver driver;

	//Locators
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");

    //Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    //Actions
    public boolean isProductInCart(String productName) {
        return driver.getPageSource().contains(productName);
    }

    public void clickCheckout() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
       
    }
    
    public void clickContinueShopping() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
    }
    
    public void removeTShirtFromCart() {
        driver.findElement(By.id("remove-sauce-labs-bolt-t-shirt")).click();
    }

}


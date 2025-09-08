package com.saucedemo_automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage{
	 private WebDriver driver;

	    //Locators
	    private By backHomeButton = By.id("back-to-products");
	    private By completeHeader = By.className("complete-header");

	    //Constructor
	    public CheckoutCompletePage(WebDriver driver) {
	        this.driver = driver;
	    }

	    //Actions
	    public boolean isOrderComplete() {
	        return driver.findElement(completeHeader).isDisplayed();
	    }

	    public void clickBackHome() {
	        driver.findElement(backHomeButton).click();
	    }
	

}

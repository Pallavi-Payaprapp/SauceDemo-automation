package com.saucedemo_automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {
	 private WebDriver driver;

	    //Locators
	    private By backpack = By.id("add-to-cart-sauce-labs-backpack");
	    private By cartIcon = By.id("shopping_cart_container");
	    private By menuButton = By.id("react-burger-menu-btn");
	    private By logoutLink = By.id("logout_sidebar_link");
	    private By sortDropdown = By.className("product_sort_container");
	    private By addOnesieToCart = By.id("add-to-cart-sauce-labs-onesie");
	    private By addBikeLightToCart = By.id("add-to-cart-sauce-labs-bike-light");
	    private By tshirtRed = By.id("add-to-cart-sauce-labs-bolt-t-shirt");

	    //Constructor
	    public ProductsPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    //Actions
	    public boolean isPageDisplayed() {
	        return driver.getTitle().contains("Swag Labs");
	    }

	    public void addBackpackToCart() {
	        driver.findElement(backpack).click();
	    }

	    public void goToCart() {
	        driver.findElement(cartIcon).click();
	    }

	    public void logout() {
	        driver.findElement(menuButton).click();
	        driver.findElement(logoutLink).click();
	    }
	    public void sortProducts(String optionValue) {
	        Select dropdown = new Select(driver.findElement(sortDropdown));
	        dropdown.selectByValue(optionValue); 
	    }
	    
	    public void addOnesieToCart() {
	        driver.findElement(addOnesieToCart).click();
	    }

	    public void addBikeLightToCart() {
	        driver.findElement(addBikeLightToCart).click();
	    }
	    
	    public void addTShirtRedToCart() {
	        driver.findElement(tshirtRed).click();
	    }
	

}

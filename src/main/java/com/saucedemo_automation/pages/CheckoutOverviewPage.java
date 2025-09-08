package com.saucedemo_automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutOverviewPage{
	private WebDriver driver;

	//Locators
    private By finishButton = By.id("finish");
    private By cancelButton = By.id("cancel");
    private By productList = By.cssSelector(".cart_item");

    //Constructor
    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    //Actions
    public boolean isProductDisplayed(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productList));

        return driver.findElements(productList)
                     .stream()
                     .anyMatch(e -> e.getText().contains(productName));
    }


    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }

}

package com.saucedemo_automation.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.saucedemo_automation.utilities.ExtentManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class BaseTest {
	public static WebDriver driver;
	protected static ExtentReports extent;
	protected static ExtentTest test;


	@BeforeSuite
	public void setupreport() {
		extent = ExtentManager.getInstance();
	}

	@BeforeMethod
	public void setup() {
		System.out.println("Before method");
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
	}

	@AfterMethod
	public void teardown() {
		System.out.println("After method");
		driver.quit();
	}

	@AfterSuite
	public void flushreport()
	{
		extent.flush();
	}

	
	
	

}

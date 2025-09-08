package Hooks;

import com.saucedemo_automation.base.BaseTest;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class Hook extends BaseTest {

	@Before
	public void beforeScenario() {
	    System.out.println(">> Starting browser before scenario");

	    if (BaseTest.driver == null) {
	        WebDriverManager.chromedriver().setup();
	        BaseTest.driver = new ChromeDriver();
	        BaseTest.driver.manage().window().maximize();
	        BaseTest.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }
	    BaseTest.driver.get("https://www.saucedemo.com/");
	}

	@After
	public void afterScenario() {
	    System.out.println(">> Closing browser after scenario");

	    if (BaseTest.driver != null) {
	        BaseTest.driver.quit();
	        BaseTest.driver = null;
	    }
	}
}

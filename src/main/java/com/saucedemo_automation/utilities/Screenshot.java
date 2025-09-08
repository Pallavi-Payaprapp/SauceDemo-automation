package com.saucedemo_automation.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
	static String projectpath=System.getProperty("user.dir")  ;
	
	public static String captureScreenshot(WebDriver driver, String TestName) throws IOException
	{
		//Take ScreenShot
		File scr=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//Create timestamp for uniqueness
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		//Destination Path
		String dest = projectpath +"/src/test/resources/Screenshots/" + TestName + "_" + timestamp + ".png";
        File detfile=new File(dest);
		FileUtils.copyFile(scr, detfile);
        return dest;
	}

	

}

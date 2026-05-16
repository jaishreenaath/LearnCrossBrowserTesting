package org.test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserMethodTestingSIngleclass {
	
	@Parameters({"browser"})
	@BeforeMethod
	public void setupBrowser(String br)
	{
		DriverFactory.setdriver(br);
		
	}
	
	@Test
	public void openAmazon()
	{
		WebDriver driver = DriverFactory.getDriver();
		
		driver.get("https://www.amazon.in/");
	}
	
	@Test
	public void openFlipkart()
	{
		WebDriver driver = DriverFactory.getDriver();
		
		driver.get("https://www.flipkart.com/");
	}
	
	

}

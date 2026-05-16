package org.test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
	
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeClass
	public void setupBrowser(String br)
	{
		DriverFactory.setdriver(br);
	}
	
	@Test
	public void openGoogle() throws InterruptedException
	{
		driver = DriverFactory.getDriver();
		
		driver.get("https://www.google.com");
		
		Thread.sleep(5000);
	}

}

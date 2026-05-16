package org.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();;

	public static void setdriver(String browser) {

		if (browser.equalsIgnoreCase("chrome")) {

			WebDriverManager.chromedriver().setup();

			tlDriver.set(new ChromeDriver());

		} else if (browser.equalsIgnoreCase("firefox")) {

			WebDriverManager.firefoxdriver().setup();

			tlDriver.set(new FirefoxDriver());

		}

		else {
			
			System.out.println("Please pass the correct browser value: " + browser);
		}

	}

	public static WebDriver getDriver() {
		
		return tlDriver.get();
		
	}

	public static void unload() {
		
		tlDriver.remove();
		
	}

}

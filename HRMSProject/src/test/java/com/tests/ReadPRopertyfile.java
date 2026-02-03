package com.tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ReadPRopertyfile {
	// @BeforeClass defines this Test has to run before every @Test methods in
	// the current class/program
	
	Properties config;
	Properties OR;
	Page driver;
	Playwright playwright;
	Browser browser;
	
	@BeforeClass
	public void intilize() throws IOException {

	
		//>Access the config.properties file into working environment

		FileInputStream fis = new FileInputStream("C:\\Users\\supra\\git\\localrepository\\HRMSProject\\src\\main\\java\\com\\propertyFiles\\config.properties");

		//>Create the memory space for that config.properties file

		 config = new Properties();

		//>store config.properties file in an memory space

		config.load(fis);
				
				//>Access the OR.properties file into working environment

				FileInputStream fiss = new FileInputStream("C:\\Users\\supra\\git\\localrepository\\HRMSProject\\src\\main\\java\\com\\propertyFiles\\OR.properties");

				//>Create the memory space for that OR.properties file

				 OR = new Properties();

				//>store OR.properties file in an memory space

				OR.load(fiss);
		
		if (config.getProperty("browser").equals("Firefox")) {

			 playwright = Playwright.create();
			
			 browser = playwright.Firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			 driver=browser.newPage();

		} else {
			
			
			System.out.println("Unable to launch the Firefox browser");
		}
	}

	@Test
	public void Login() throws Exception {
		
		driver.navigate(config.getProperty("TestSuitename"));
		
		driver.locator("xpath=" + OR.getProperty("Login_userID")).fill("playwright");
		
		
		driver.locator("xpath=" + OR.getProperty("Login_password")).fill("playwright");
		
		driver.locator("xpath=" + OR.getProperty("Login_button")).click();
		
		driver.locator("xpath=" + OR.getProperty("Logout_link")).click();
		
		/*
		
		driver.findElement(By.xpath(OR.getProperty("Login_userID"))).fill("playwright");
		
		
		
		
		
		driver.findElement(By.xpath(OR.getProperty("Login_password"))).fill("playwright");

		
		
		
		driver.findElement(By.xpath(OR.getProperty("Login_button"))).click();

		Thread.sleep(3000);

		driver.findElement(By.xpath(OR.getProperty("Logout_link"))).click();
       */

	}

	@AfterClass
	public void closebrowser() {
		driver.close();

	}

}


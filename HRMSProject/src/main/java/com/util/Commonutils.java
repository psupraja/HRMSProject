package com.util;

import java.io.FileInputStream;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


public class Commonutils {
	public static Playwright playwright;
	public static Browser browser;
   public static BrowserContext context;
  public static Page page;
  public static Properties config;
  public static FileInputStream fis;
  public static Loginpage loginpage;
	public static void readPropertiesFile()
	{
		try
		{
	
	
		//>Access the config.properties file into working environment

				 fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\com\\propertyFiles\\config.properties");

				//>Create the memory space for that config.properties file

				 config = new Properties();

				//>store config.properties file in an memory space

				config.load(fis);
	
	    }	
	catch(Exception e)
	{
		TestNGUtility.assertFail(e.getMessage());
						
	}
      	}
	// start the browser
		public static void startBrowser() throws InterruptedException {

		String browserName = config.getProperty("browser");
		
		
		switch (browserName.toUpperCase()) {

		case "CHROME":
			playwright = Playwright.create();
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;

		case "FIREFOX":
			playwright = Playwright.create();
			browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;

		case "EDGE":
			playwright = Playwright.create();
			browser = playwright.chromium()
					.launch(new BrowserType.LaunchOptions().setChannel("msedge").setHeadless(false));
			break;

		default:
			Testngutil.assertFail("Invalid browser name");
		}

	
		page = browser.newPage();
		page.navigate(config.getProperty("url"));
		//return page;
		
		
	}



}

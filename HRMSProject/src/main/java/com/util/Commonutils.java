package com.util;

import java.io.FileInputStream;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
public class Commonutils {
	
	public static Playwright playwright;
	public static Browser browser;
    public static Page page;
    public static Properties config;
    public static FileInputStream fis;

	public static void readPropertiesFile()
	{
		try
		{
	
           //>Access the config.properties file into working environment

				 fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\config.properties");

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
			TestNGUtility.assertFail("Invalid browser name");
		}

	
	   Page	page = browser.newPage();
		page.navigate(config.getProperty("url"));
		//return page;
    }
   
  //-------findElement-----------------//
      public static Locator findElement(String selector)
      {
    	  Locator element=null;
      try
      {
    	 Locator page;
		element=page.locator(selector);
    	  
      }
      catch(Exception e)
      {
    	  TestNGUtility.assertFail(e.getMessage());
      }  
      return element;
     }
      //--------------enterValues------------------//
      public static void enterValue(String selector,String value)
      {
    	  try
    	  {
    	  findElement("selector").clear();
    	  findElement("selector").fill("value");
      } catch(Exception e)
    	  {
    	  TestNGUtility.assertFail(e.getMessage());
    	  }
      }  
    	 //---------------clickElement--------------// 
      public static void clickElement(String selector)
      {
    	  try
    	  {
    		  findElement(selector);
    		  
    	  }catch(Exception e)
    	  {
    		  TestNGUtility.assertFail(e.getMessage());
    	  }
      }
    	  
    	  //---------------Get the Element-----------------//
      public static String getElementText(String selector)
      {
    	  Locator elementtext;
    	  
    	  try
    	  {
            elementtext=findElement("selector")textContent();
    	  }
      
    	  catch(Exception e)
    	  {
    	  
    		  TestNGUtility.assertFail(e.getMessage());
    	  }
    	  
    	  
      }
      
}
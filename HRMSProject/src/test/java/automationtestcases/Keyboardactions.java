package automationtestcases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class Keyboardactions {
	Page driver;
  @Test
  public void keyboardaction() {
	  //open the url
	  driver.navigate("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	  //enter username
	  driver.locator("[name='txtUserName']").fill("playwright");
	  //select all elements
	  driver.keyboard().press("Control+A");
	  //press tab 
	  driver.keyboard().press("Tab");
	  //delete the element
	  driver.keyboard().press("Delete");
	  //Again enter the username
	  driver.locator("[name='txtUserName']").fill("playwright");
	  //enter the password
	  driver.locator("[name='txtPassword']").fill("playwright");
	  //click on login
	  driver.locator("[name='Submit']").click();
	  
  }
  @BeforeClass
	  public void openTheBrowser() {
		  //start the playwright engine
		  
		Playwright  playwright=Playwright.create();
		//open firefox browser
		Browser browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
		//open the fire fox in new page
		 driver=browser.newPage();
	 }

	  @AfterClass
	  public void closeTheBrowser() {
		  driver.close();
	  }

	}

	  
 

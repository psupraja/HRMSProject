package automationtestcases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class Doubleclick {
	Page driver;
  @Test
  public void doubleclick() {
	 
	driver.navigate("file:///C:/Users/supra/Downloads/doubleClickMe%20(1).html");
	driver.locator("xpath=/html/body/button").dblclick();
     String	text=driver.locator("#field2").inputValue();
     System.out.println(text);
     if(text.equals("Hello World!"))
     {
    	 System.out.println("Double click action performed sucessfully");
     }
     else
     {
    	 System.out.println("Double click action not performed sucessfully");
     }
  }
  @BeforeClass
          public void openTheBrowser() {
		  //start the playwright engine
		  
		Playwright  playwright=Playwright.create();
		//open firefox browser
		Browser browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
		//open the fire fox in new page
		 driver = browser.newPage();
  }

  @AfterClass
  public void afterClass() {
  }

}

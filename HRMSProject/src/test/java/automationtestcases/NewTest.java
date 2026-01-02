package automationtestcases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class NewTest {
	Page driver;
  @Test
  public void verifywelcomepage() {
	  
	  //naviagate the application url
	 driver.navigate("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	 //get the title
	  String title=driver.title();
	  //print the title
	  System.out.println("Title of the webpage:"+title);
	  /*if (title.equals("orangeHRM Magament"))
	  {
		  System.out.println("title verified successfully");
		  
	  }
	  else
	  {
		  System.out.println("title verified not successfully");
	  }*/
	  Assert.assertEquals(title, "OrangeHRM - New Level of HR Management");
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
  }

}

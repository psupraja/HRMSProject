package automationtestcases;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class NewTest {
	Page driver;
  @Test
  public void verifywelcomepage() throws InterruptedException {
	  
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
	  System.out.println("title verified successfully");
	  driver.locator("[name='txtUserName']").fill("playwright");
	  driver.locator("[name='txtPassword']").fill("playwright");
	  driver.locator("[name='Submit']").click();
	  driver.locator("#pim").hover();
	  //wait for 5sec
	  Thread.sleep(5000);
	  driver.locator("xpath=/html/body/div[4]/ul/li[2]/ul/li[2]/a/span").click();
	  //identify frame
      FrameLocator  frame=driver.frameLocator("#rightMenu");
      System.out.println("Frame identified successfully");
      //do some action on drop down
	  //identify dropdown
      Locator dropdown=driver.locator("loc_code");
      System.out.println("Drop down identified successfully");
      //identify dropdown list
      Locator droplist=driver.locator("option");
      //identify dropdown list size
      System.out.println("droplist:"+droplist.count());
      //print all the dropdown list values
      for(int i=0;i<droplist.count();i++)
      {
    	  System.out.println(droplist.nth(i).textContent());
      }
      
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

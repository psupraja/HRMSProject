package automationtestcases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class Arrowfunctions {
	Page driver;
  @Test
  public void arrowactions() throws InterruptedException {
	  driver.navigate("https://www.google.com");
	  //identify and click search box
	  driver.locator("#APjFqb").click();
	  Thread.sleep(3000);
	  //press shift key
	  driver.keyboard().down("Shift");
	  //press arrow button down
	  driver.keyboard().press("ArrowDown");
	  driver.keyboard().up("Shift");
	  driver.keyboard().press("Enter");
	  
	  
  }
  @BeforeClass
  public void opentheBrowser() {
	  //start the playwright engine
	  
		Playwright  playwright=Playwright.create();
		//open firefox browser
		Browser browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
		//open the fire fox in new page
		 driver=browser.newPage();

  }

  @AfterClass
  public void afterClass() {
  }

}

package automationtestcases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.MouseButton;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class Rightclick {
	Page driver;
  @Test
  public void rightclick() {
	  driver.navigate("https://demoqa.com/buttons");
	  driver.locator("#rightClickBtn").click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
	  String text=driver.locator("#rightClickMessage").textContent();
	  System.out.println(text);
	  if(text.equals("You have done a right click"))
	  {
		  System.out.println("Right click action performed successfully");
	  }
	  else
	  {
		  System.out.println("Right click action is not performed successfully");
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

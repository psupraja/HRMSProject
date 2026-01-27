package automationtestcases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class Basicprograms {
	Page driver;
  @Test
  public void action(){
   driver.navigate("https://jqueryui.com/resources/demos/droppable/default.html");
   driver.locator("#draggable").dragTo(driver.locator("#droppable"));
    String text=driver.locator("xpath=/html/body/div[2]/p").textContent();
   System.out.println(text);
   if(text.equals("Dropped!"))
   {
	   System.out.println("Drag and drop action is performed successfully");
   }
   else
   {
	   System.out.println("Drag and drop action is not performed successfully");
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
  public void afterClass() {
  }

}

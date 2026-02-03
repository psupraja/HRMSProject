package automationtestcases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;


public class Checkandradiobutton {
	Page driver;
  @Test
  public void buttonactions() throws InterruptedException {
	  
	driver.navigate("https://www.demo.guru99.com/test/radio.html");
	//identify multiple checkboxes
	/*Locator allcheckboxes=driver.locator("xpath=//input[@type='checkbox']");
	System.out.println("allcheckboxes:"+allcheckboxes.count());
	//click on checkbox one by one
	for(int i=0;i<allcheckboxes.count();i++)
	{
		allcheckboxes.nth(i).click();
		if(allcheckboxes.nth(i).isChecked())
		{
			System.out.println("checkbox is selected");
		}
		else
		{
			System.out.println("checkbox is not selected");
		}
	}*/
	    Locator allradiobuttons =driver.locator("xpath=//input[@type='radio']");
	    System.out.println("allradiobuttons:"+allradiobuttons.count());
	    for(int i=0;i<allradiobuttons.count();i++)
	{
		allradiobuttons.nth(i).click();
		if(allradiobuttons.nth(i).isChecked())
		{
			System.out.println("radiobutton is selected");
		}
		else
		{
			System.out.println("radiobutton is not selected");
		}
	}
	
  }	
	
		
	
/*	identify checkbox
	Locator checkbox1=driver.locator("#vfb-6-0");
	//click the checkbox
	 checkbox1.click();
	 //verify the checkbox
	 if(checkbox1.isChecked())
	 {
		 System.out.println("checkbox is selected");
	 }
	 else
	 {
		 System.out.println("checkbox is not selected");
	 }
     //identify radiobutton
    Locator radiobutton=driver.locator("#vfb-7-1");
    //click the radio button  
    radiobutton.click();
    //verify the radiobutton
    if(radiobutton.isChecked())
    {
    	System.out.println("radiobutton is selected");
    }
    else
    {
    	System.out.println("radiobutton is not selected");
    }
    	
   */    
  
  
  @BeforeClass
  public void openthebrowser() {
	  //start the playwright engine
	  
			Playwright  playwright=Playwright.create();
			//open firefox browser
			Browser browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			//open the fire fox in new page
			 driver = browser.newPage();
		 
  }

  @AfterClass
  public void closethebrowser() {
	  
  }

}

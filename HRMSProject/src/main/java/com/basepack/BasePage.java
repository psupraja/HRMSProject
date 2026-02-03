package com.basepack;

import org.testng.annotations.BeforeTest;
import com.util.Commonutils;


public class BasePage {
	


	@BeforeTest
	public void setup() throws InterruptedException {

		// Load config properties
		Commonutils.readPropertiesFile();

		// Start Playwright browser
		Commonutils.startBrowser();
	
}
}

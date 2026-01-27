package com.basepack;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.Commonutils;
import com.microsoft.playwright.Page;
import com.util.Commonutils;


public class BasePage {
	
	public Page page;


	@BeforeTest
	public void setup() throws InterruptedException {

		// Load config properties
		Commonutils.readPropertiesFile();

		// Start Playwright browser
		Commonutils.startBrowser();
	}

	@AfterTest
	public void tearDown() {

		// Close Playwright browser
	//	page.close();
	}
}

package com.tests;

import com.basepack.BasePage;
import com.pages.LoginPage;
import com.util.Commonutils;

public  class Testpimpage extends BasePage {


	LoginPage loginPage = new LoginPage(); 

public  void addemployee();
{
		 TestNGUtility.assertTrue(Commonutils.getElementText(loginPage.verifyWelcomePage()),"Welcome selenium");

}
    }    
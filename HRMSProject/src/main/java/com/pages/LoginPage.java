package com.pages;

import com.util.Commonutils;
import com.util.TestNGUtility;

public class LoginPage
{

    // Locators (NON-static)
    private String usernameInputLocator="input[name='txtUserName']";
    private String passwordInputLocator="input[name='txtPassword']";
    private String loginInputLocator="input[name='Submit]";
    private String verifywelcomeInputLocator="xpath=/html/body/div[3]/ul/li[1']";
    private String clickonlogout="xpath=/html/body/div[3]/ul/li[3]/a";

     public String enterusername()
     {
           return usernameInputLocator;
     }
     public String enterpassword()
     {
    	 return passwordInputLocator;
     }
     public String clickonlogin()
     {
    	 return loginInputLocator;
     }
     public String verifyWelcomePage()
     {
    	 return verifywelcomeInputLocator;
     }
     public String clickonlogout()
     {
    	 return clickonlogout;
 
     }
}
//------------------Helping Functions--------------------------//
public void login()
{
	try
	{
		Commonutils.enterValue(enterusername(),"playwright");
		Commonutils.enterValue(enterpassword(),"playwright");
		Commonutils.clickElement(clickonlogin());
		Commonutils.verifyWelcomePage();
	}
	
catch(Exception e)
{
	TestNGUtility.assertFail(e.getMessage());
}
     
     }
}

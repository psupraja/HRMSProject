package com.util;

import org.testng.Assert;

public class TestNGUtility {

	public static void assertFail(String message)
	{
		// TODO Auto-generated method stub
		
	public static void assertTrue(String actual,String expected)
	{
		if(actual.contains(expected))
		{
			Assert.assertTrue(actual.contains(expected));
		}
		else
		{
		     Assert.fail(expected+" not present in"+actual);
		}
	}
	
}
   }
	
	
	



package com.client.VTiger.Organization;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestNG_Attributes 
{
	@Test(invocationCount = 5)
	public void t1()
	{
		System.out.println("Hi");
	}
	
	//data provider...
	@Test(dataProvider = "getData")
	public void t2(String un, String pass)
	{
		System.out.println(un+"  >>>>>>  "+pass);
	}
	
	@DataProvider
	public Object[][] getData()
	{
		Object[][] obj=new Object[3][2];
		obj[0][0]="tek1";
		obj[0][1]="pass1";
		obj[1][0]="tek2";
		obj[1][1]="pass2";
		obj[2][0]="tek3";
		obj[2][1]="pass3";
		return obj;
	}
	
}

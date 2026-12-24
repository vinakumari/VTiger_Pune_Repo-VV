package com.client.VTiger.Organization;

import org.testng.Assert;
import org.testng.annotations.Test;


public class ContactTest{
	@Test
	public void createContactTest()
	{
		System.out.println("create contact test method");
		Assert.fail();
	}
	@Test
	public void updateContactTest()
	{
		System.out.println("update contact test method");
	}
	@Test
	public void getContactTest()
	{
		System.out.println("get contact test method");
	}
	@Test(enabled = false)
	public void deleteContactTest()
	{
		System.out.println("delete contact test method");
	}
	
	@Test(dependsOnMethods = "t2")
	public void t1()
	{
		System.out.println("T1 update");
	}
	@Test(retryAnalyzer = com.Client.VTiger.genericUtility.RetryAnalyzer.class)
	public void t2()
	{
		System.out.println("T2 update");
		Assert.fail();
	}
}

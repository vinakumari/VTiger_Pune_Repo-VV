package com.client.VTiger.Organization;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.Client.VTiger.genericUtility.BaseClass;
import com.Client.VTiger.genericUtility.WebDriverUtility;
import com.clientName.VTiger.ObjectRepository.NewOrganization;
import com.clientName.VTiger.ObjectRepository.OrganizationPage;

public class CreateOrgTest extends BaseClass
{
	@Test(groups = "smoke")
	public void createOrgTest() throws InterruptedException
	{
		System.out.println("create org test method");
		hp.getOrgBtn().click();
		OrganizationPage orgObj=new OrganizationPage(driver);
		orgObj.getCreateOrgBtn().click();
		NewOrganization newOrg=new NewOrganization(driver);
		newOrg.getOrganizationName().sendKeys("Tek Pyramid");
		Thread.sleep(1000);
		
	}
	
	@Test(groups = "regression")
	public void getOrg()
	{

		String a="pyramid";
		String b="PYramid";
		//Assert.assertEquals(a,b);

		System.out.println("2nd testcase");

		System.out.println("TE1 update.....");

		System.out.println("TE1 update");
		System.out.println("VG");
		System.out.println("VG1");
		
		
	}
	@Test(groups = "regression")
	public void t1()
	{
		
		System.out.println("t1 testcase");
		
	}
	@Test(groups = "smoke")
	public void t2()
	{
		
		System.out.println("t2 testcase");
	}
	@Test(groups = "smoke")
	public void t3()
	{
		
		System.out.println("t3 testcase");
	}
}

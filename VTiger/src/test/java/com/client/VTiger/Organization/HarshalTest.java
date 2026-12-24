package com.client.VTiger.Organization;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import com.Client.VTiger.genericUtility.FileUtility;
import com.clientName.VTiger.ObjectRepository.DocumentsPage;
import com.clientName.VTiger.ObjectRepository.Homepage;
import com.clientName.VTiger.ObjectRepository.LoginPage;

public class HarshalTest 
{
	@Test
	public void EveningBreak() throws InterruptedException
	{
		System.out.println("I want Tea Break at 5:15 pm");
		FileUtility fu=new FileUtility();
		String browser = fu.getDataFromProperty("browser");
		System.out.println(browser);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(fu.getDataFromProperty("url"));
		
		LoginPage lp=new LoginPage(driver);
		WebElement un = lp.getUsernameTF();
		un.sendKeys("admin");		
		lp.getPasswordTF().sendKeys("admin");
		lp.getLoginBtn().click();
		
		DocumentsPage dp = new DocumentsPage(driver);
		dp.documentBtn.click();	
		dp.createBtn.click();
		dp.title.sendKeys("rutuja");
		dp.save.submit();

		Homepage hm=new Homepage(driver);
		hm.getOrgBtn().click();
		hm.getContactsBtn().click();
		hm.getusermenu().click();
		hm.getLogoutBtn().click();
		
		
	}

}

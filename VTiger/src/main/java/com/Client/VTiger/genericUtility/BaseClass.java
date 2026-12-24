package com.Client.VTiger.genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.xml.XmlTest;

import com.clientName.VTiger.ObjectRepository.Homepage;
import com.clientName.VTiger.ObjectRepository.LoginPage;

public class BaseClass 
{
	public WebDriver driver;
	public static WebDriver sdriver;
	public Homepage hp;
	public WebDriverUtility webUtil=new WebDriverUtility();
	FileUtility fu=new FileUtility();
	
@BeforeSuite(alwaysRun = true)
public void bsConfigM()
{
	System.out.println("before suite");
	System.out.println("databse connected");
}
@AfterSuite(alwaysRun = true)
public void asConfigM()
{
	System.out.println("after suite");
	System.out.println("database close");
}
@BeforeClass(alwaysRun = true)
public void bcConfigM(XmlTest test)
{
	System.out.println("before class");
	System.out.println("launch browser");
	String browser=System.getProperty("browser");
	System.out.println(browser);
	if(browser.equals("chrome")) {
		driver=new ChromeDriver();
	}else if(browser.equals("edge")) {
		driver=new EdgeDriver();
	}else {
		driver = new FirefoxDriver();
	}
	sdriver=driver;
	webUtil.maximizeWindow(driver);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get(fu.getDataFromProperty("url"));
}
@AfterClass(alwaysRun = true)
public void acConfigM()
{
	System.out.println("after class");
	driver.quit();
	System.out.println("close browser");
}
@BeforeMethod(alwaysRun = true)
public void bmConfigM()
{
	System.out.println("before method");
	LoginPage lp=new LoginPage(driver);
	lp.loginToApp();
	hp=new Homepage(driver);
	System.out.println("login to app");
}
@AfterMethod(alwaysRun = true)
public void amConfigM()
{
	System.out.println("after method");
	hp.getusermenu().click();
	hp.getLogoutBtn().click();
	System.out.println("logout from app");
}
}

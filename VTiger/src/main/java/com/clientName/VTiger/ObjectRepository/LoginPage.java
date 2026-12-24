package com.clientName.VTiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Client.VTiger.genericUtility.FileUtility;

public class LoginPage 
{
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "user_name")
	private WebElement usernameTF;
	public WebElement getUsernameTF()
	{
		return usernameTF;
	}
	
	@FindBy(name = "user_password")
	private WebElement passwordTF;
	public WebElement getPasswordTF()
	{
		return passwordTF;
	}
	
	@FindBy(id = "submitButton")
	private WebElement loginBtn;
	public WebElement getLoginBtn()
	{
		return loginBtn;
	}
	
	public void loginToApp() {
		FileUtility fu=new FileUtility();
		usernameTF.sendKeys(fu.getDataFromProperty("username"));
		passwordTF.sendKeys(fu.getDataFromProperty("password"));
		loginBtn.click();
	}
	
}

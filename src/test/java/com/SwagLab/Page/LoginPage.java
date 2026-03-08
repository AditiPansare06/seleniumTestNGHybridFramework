package com.SwagLab.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	
	private WebDriver driver;
	
	public  LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	//locator
	@FindBy(id="user-name")
	WebElement username;
	
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement btn;
	
	//Methods
	
	public String getAppUrl()
	{
		return driver.getCurrentUrl();
	}
	
	public String getAppTitle()
	{
		return driver.getTitle();
	}
	
	public InventoryPage doLogin(String un,String psw)
	{
		username.sendKeys(un);
		password.sendKeys(psw);
		btn.click();
		
		//change current state of page
		return new InventoryPage(driver);//it is returning new inevntory page hence here we have return new inventorypage()
	}
		
	

}

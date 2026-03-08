package com.SwagLab.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {

	
	public WebDriver driver;
	
	public CheckOutPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(id="first-name")
	WebElement firstname;
	
	@FindBy(id="last-name")
	WebElement Lastname;
	
	@FindBy(id="postal-code")
	WebElement Postalcode;
	
	@FindBy(id="continue")
	WebElement ctnbtn;
	
	@FindBy(id="cancel")
	WebElement canclbtn;
	
	//method
	
	public OverviewPage doContn(String fn,String ln,String pc)
	{
		firstname.sendKeys(fn);
		Lastname.sendKeys(ln);
		Postalcode.sendKeys(pc);
		ctnbtn.click();
		return new OverviewPage(driver);
		
	}
	
	public void CancleItem()
	{
		canclbtn.click();
	}
	
	
	
	
	
}

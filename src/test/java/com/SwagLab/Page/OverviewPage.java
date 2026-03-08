package com.SwagLab.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OverviewPage {
	
	//constructor
	public WebDriver driver;
	public OverviewPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	//locators
	
	@FindBy(xpath="//div[@class='summary_info']")
	WebElement summary;
	
	@FindBy(id="cancel")
	WebElement canclebtn;
	
	@FindBy(id="finish")
	WebElement finishbtn;
	
	@FindBy(tagName="h2")
	WebElement msg;
	//methods
	public void getSummary()
	{
		System.out.println("*****product Summary*****");
		System.out.println(summary.getText());
	}
	
	public void clickfinish()
	{
		finishbtn.click();
		System.out.println(msg.getText());
	}
	
	
}

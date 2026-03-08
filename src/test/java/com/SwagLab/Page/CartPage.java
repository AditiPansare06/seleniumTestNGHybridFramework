package com.SwagLab.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	
	public WebDriver driver;
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	//locators
	@FindBy(xpath="//div[@class='cart_item_label']")
	WebElement details;
	
	@FindBy(id="remove-sauce-labs-backpack")
	WebElement removeBtn;
	
	@FindBy(id="continue-shopping")
	WebElement ctnbtn;
	
	@FindBy(id="checkout")
	WebElement checkout;
	@FindBy(xpath="//div[@class='inventory_item_name']")
	WebElement pname;
	
	//methods
	
	public void getAddedProductDetails()
	{
		System.out.println(details.getText());
	}
	
	public void removeProduct()
	{
		removeBtn.click();
		System.out.println("Item removed"+pname.getText());
	}
	public InventoryPage doContinueShopping()
	{
		ctnbtn.click();
		return new InventoryPage(driver);
	}
	
	public CheckOutPage clickOnCheckout()
	{
		checkout.click();
		return new CheckOutPage(driver);
	}
	
	
	

}

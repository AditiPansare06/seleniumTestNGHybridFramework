package com.SwagLab.Page;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage {
	
	WebDriver driver;
	
	public InventoryPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	//locators
	@FindBy(xpath="//div[contains(@class,'inventory_item_label')]")
	List<WebElement> product;
	@FindBy(xpath="//button[@name='add-to-cart-sauce-labs-backpack']")
	WebElement btn;
	@FindBy(id="shopping_cart_container")
	WebElement cartbtn;
	
	//methods
	public int getProductCount()
	{
		int count=product.size();
		return count;
	}
	
	public void productDetails()
	{
		for(WebElement i:product)
		{
			System.out.println(i.getText());
		}
	}
	
	public void addProductToCart(String pname)
	{
		for(WebElement i:product)
		{
			if(i.getText().contains(pname))
			{
				i.click();
				break;
			}
		}
		btn.click();
		System.out.println("Product added to cart "+pname);
	}
	
	public CartPage openCartPage()
	{
		cartbtn.click();
		return new CartPage(driver);
	}

}

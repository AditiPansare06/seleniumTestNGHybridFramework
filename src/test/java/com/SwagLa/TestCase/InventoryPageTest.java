package com.SwagLa.TestCase;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.SwagLab.Base.BaseTest;


public class InventoryPageTest extends BaseTest {
	@BeforeClass
	public void pagesetup()
	{
		ip=lp.doLogin("standard_user","secret_sauce");
	}
  @Test(priority=1)
  public void validateProductCount() {
	  
	  int count=ip.getProductCount();
	  Assert.assertEquals(count,6);
	  System.out.println("Product count matched"+count);
	  
	  }
  @Test(priority=2)
  public void validateProductDetails() {
	  
	 ip.productDetails();
	  
	  }
  @Test(priority=3)
  public void validateAddToCart() {
	  
	  ip.addProductToCart("Sauce Labs Backpack");
	  
	  }
  @Test(priority=4)
  public void validateLaunchOfCartPage() {
	  
	  ip.openCartPage();
	  
	  }
 
}

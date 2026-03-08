package com.SwagLa.TestCase;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.SwagLab.Base.BaseTest;

public class CartPageTest extends BaseTest {
	@BeforeClass
	public void pagesetup()
	{
		ip=lp.doLogin("standard_user","secret_sauce");
		ip.addProductToCart("Sauce Labs Fleece Jacket");
		cp1=ip.openCartPage();
	}
  @Test(priority=1)
  public void ValidateAddedProductdetails() {
	  cp1.getAddedProductDetails();
	
	  
  }
  @Test(priority=2)
  public void ValidateRemoveProduct() {
	  cp1.removeProduct();
}
  @Test(priority=3)
  public void ValidateContinueShopping() {
	ip=cp1.doContinueShopping();
	ip.addProductToCart("Sauce Labs Bolt T-Shirt");
	ip.openCartPage();
	  
  }
  @Test(priority=4)
  public void ValidateLAunchingofCheckoutPage() {
	  cp1.clickOnCheckout();
	  }
}

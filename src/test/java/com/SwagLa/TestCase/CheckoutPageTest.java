package com.SwagLa.TestCase;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.SwagLab.Base.BaseTest;

public class CheckoutPageTest extends BaseTest {
	@BeforeClass
  @Test
  public void pageSetup() {
	  ip=lp.doLogin("standard_user","secret_sauce");
		ip.addProductToCart("Sauce Labs Fleece Jacket");
		cp1=ip.openCartPage();
		  ch=cp1.clickOnCheckout();
	
	  
	  
  }
  
  
  @Test
  public void ValidateCheckout() {
	  ch.doContn("aditi","pan","456783");
	  
	  
	  
	  
	  
  }
  
}

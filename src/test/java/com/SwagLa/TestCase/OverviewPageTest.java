package com.SwagLa.TestCase;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.SwagLab.Base.BaseTest;

public class OverviewPageTest extends BaseTest {
	@BeforeClass
  @Test
  public void pageSetup (){
	  
	  ip=lp.doLogin("standard_user","secret_sauce");
	 ip.addProductToCart("Sauce Labs Fleece Jacket");
	 AddWait();
	 cp1=ip.openCartPage();
	 AddWait();
	 ch=cp1.clickOnCheckout();
	 AddWait();
	 op=ch.doContn("Aditi","pansare","456897");
	 AddWait();
 }
	
	 @Test (priority=1)
	public void ValidateSummary()
	{
		op.getSummary();
	}
	
	 @Test(priority=2)
	public void doFinish()
	{
		op.clickfinish();
	}
}

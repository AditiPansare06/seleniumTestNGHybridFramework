package com.SwagLa.TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.SwagLab.Base.BaseTest;

public class LoginPageTest extends BaseTest {
  @Test(priority=1)
  public void ValidateUrl() {
	  
	  String url=lp.getAppUrl();
	  Assert.assertTrue(url.contains("saucedemo"),"Test failed");
	  System.out.println("Test passed and url is"+url);
	  
	  
  }
  @Test(priority=2)
 public void ValidateTitle() {
	  
	  String title=lp.getAppTitle();
	  Assert.assertTrue(title.contains("Labs"),"Test failed");
	  System.out.println("Test passed and title is"+title);
	  
	  
  }
  @Test(priority=3)
 public void ValidateLogin() {
	  
	  lp.doLogin("standard_user","secret_sauce");
	  Assert.assertTrue(lp.getAppUrl().contains("inventory"));
	  System.out.println("Login completed");
	  
 }
}

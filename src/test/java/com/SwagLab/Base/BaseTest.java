package com.SwagLab.Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

import com.SwagLab.Page.CartPage;
import com.SwagLab.Page.CheckOutPage;
import com.SwagLab.Page.InventoryPage;
import com.SwagLab.Page.LoginPage;
import com.SwagLab.Page.OverviewPage;

public class BaseTest {
	
	public WebDriver driver;
	public LoginPage lp;
	public InventoryPage ip;
	public CartPage cp1;
	public CheckOutPage ch;
	public OverviewPage op;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		lp=new LoginPage(driver);
		ip=new InventoryPage(driver);
		cp1=new CartPage(driver);
		ch=new CheckOutPage(driver);
		op=new OverviewPage(driver);
	}
	
	public void AddWait()
	{
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	

}

package com.shopping.testcase;

import java.time.Duration;

import org.testng.annotations.Test;

import com.shopping.pageobject.EcomAccountCreation;
import com.shopping.pageobject.EcomAddressPage;
import com.shopping.pageobject.EcomCheckoutPage;
import com.shopping.pageobject.EcomProductPage;
import com.shopping.pageobject.EcomSignIn;
import com.shopping.pageobject.MyFirstAddress;

public class EcomTest extends BaseClass
{
	@Test(priority = 0)
	public void SignPage()
	{
		driver.get(url);
		driver.manage().window().maximize();
		EcomSignIn si=new EcomSignIn(driver);
		randomEmail = generateRandomEmail();   // from BaseClass
		System.out.println("Generated Email: " + randomEmail);
		si.signIn();
		si.emailCreate(randomEmail);
		si.createAccountBtn();
	}
    @Test(priority = 1)
    public void PersonalDetail() throws InterruptedException
    {
    	EcomAccountCreation ec=new EcomAccountCreation(driver);
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//    	Thread.sleep(2000);
    	ec.gender();
//    	Thread.sleep(2000);
    	ec.Firstname("Anup");
//    	Thread.sleep(2000);
    	ec.Lastname("Singh");
//    	Thread.sleep(2000);
    	ec.password("tata@12345");
//    	Thread.sleep(2000);
    	ec.days();
//    	Thread.sleep(2000);
    	ec.months();
//    	Thread.sleep(2000);
    	ec.years();
//    	Thread.sleep(2000);
    	ec.Newsletter();
//    	Thread.sleep(2000);
    	ec.submitAccount();
//    	Thread.sleep(2000);
    }
    @Test(priority = 3)
    public void Address() throws InterruptedException
    {
    	EcomAddressPage ad=new EcomAddressPage(driver);
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//    	Thread.sleep(2000);
    	ad.Company("Ducat");
//    	Thread.sleep(2000);
    	ad.Address1("Test");
//    	Thread.sleep(2000);
    	ad.Address2("Sector 16");
//    	Thread.sleep(2000);
    	ad.City("Noida");
//    	Thread.sleep(2000);
    	ad.state();
//    	Thread.sleep(2000);
    	ad.Postcode("00000");
//    	Thread.sleep(2000);
    	ad.phone("9887463890");
//    	Thread.sleep(2000);
    	ad.Mobile("9887463899");
//    	Thread.sleep(2000);
    	ad.alias("Nothing");
//    	Thread.sleep(2000);
    	ad.save();
    }
	@Test(priority = 4)
    public void Product() throws InterruptedException
    {
    	EcomProductPage pp=new EcomProductPage(driver);
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//    	Thread.sleep(3000);
    	pp.product();
//    	Thread.sleep(3000);
    	pp.SelectDress();
//    	Thread.sleep(3000);
    	pp.DressSize();
//    	Thread.sleep(3000);
    	pp.AddToCart();
    	
    }
	@Test(priority = 5)
	public void Chechout() throws InterruptedException
	{
		EcomCheckoutPage cp=new EcomCheckoutPage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
//		Thread.sleep(3000);
		cp.checkout();
//		Thread.sleep(3000);
		cp.cartcheckout();
//		Thread.sleep(3000);
		cp.AddressCheckout();
//		Thread.sleep(3000);
		cp.Terms();
//		Thread.sleep(3000);
		cp.Shipping();
//		Thread.sleep(3000);
		cp.BankWire();
//		Thread.sleep(3000);
		cp.Confirm();
//		Thread.sleep(3000);
	}
	@Test(priority = 2)
	public void Firstaddress()
	{
		MyFirstAddress fa=new MyFirstAddress(driver);
		fa.firstaddress();
	}

}

package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pages.LaptopPage;
import pages.LoginPage;
import pages.PhonesPage;
import pages.AddToCartPage;

public class AddToCartTest extends BaseTest{
	AddToCartPage cart;
	PhonesPage phone;
	LoginPage login;
	LaptopPage Lap;
	SoftAssert soft;
	@Test(priority=1)
	public void verifyNavigationToCartPage() 
{
		// TODO Auto-generated method stub
		System.out.println("Test Case: Verify navigation to cart");
		cart = new AddToCartPage(driver);
		soft = new SoftAssert();
		goToHomePage(soft);
		cart.goToaddtocart(soft);
		soft.assertAll();

	}
	
	@Test(priority=2)
	public void verifyEmptyCart() 
{
		// TODO Auto-generated method stub
		System.out.println("Test Case: Verify empty cart");
		cart = new AddToCartPage(driver);
		soft = new SoftAssert();
		goToHomePage(soft);
		cart.goToaddtocart(soft);
		cart.verifyEmptyCart(soft);
		soft.assertAll();

	}
	
	
	
	@Test(priority=3)
	public void verifyaddtoToCartPage() 
{
		// TODO Auto-generated method stub
		System.out.println("Test Case: Verify add to cart");
		
		soft = new SoftAssert();
		goToHomePage(soft);
		Lap = new LaptopPage(driver);
		Lap.goToLaptopPage(soft);
		//Lap.clickOnaProductTile(soft);
		cart = new AddToCartPage(driver);
		cart.addaproducttocart(soft);
		soft.assertAll();

	}
	@Test(priority=4)
	public void verifyaddingmultipleproductstoToCartPage() 
{
		// TODO Auto-generated method stub
		System.out.println("Test Case: Verify adding multiple number of products to cart");
		
		soft = new SoftAssert();
		goToHomePage(soft);
		Lap = new LaptopPage(driver);
		Lap.goToLaptopPage(soft);
		//Lap.clickOnaProductTile(soft);
		cart = new AddToCartPage(driver);
		cart.addaproducttocart(soft);
		goToHomePage(soft);
		phone = new PhonesPage(driver);
		phone.goToPhonePage(soft);
		cart.addmultipleproducts(soft);
		soft.assertAll();

	}
	
	@Test(priority=5)
	public void verifyloginAddtoToCartPage() 
	{
			// TODO Auto-generated method stub
			System.out.println("Test Case: Verify loging in & add to cart");
			soft = new SoftAssert();
			goToHomePage(soft);
			login = new LoginPage(driver);
			login.goToLogin();  
	        login.validUsernamePasswordlogin("koroth","koroth",soft); 
			Lap = new LaptopPage(driver);
			Lap.goToLaptopPage(soft);
			//Lap.clickOnaProductTile(soft);
			cart = new AddToCartPage(driver);
			cart.addaproducttocart(soft);
			soft.assertAll();

		}
	@Test(priority=6)
	public void verifyCartSum() 
	{
			// TODO Auto-generated method stub
			System.out.println("Test Case: Verify cart sum");		
			soft = new SoftAssert();
			goToHomePage(soft);
			login = new LoginPage(driver);
			login.goToLogin();  
	        login.validUsernamePasswordlogin("koroth","koroth",soft); 
			goToHomePage(soft);
			Lap = new LaptopPage(driver);
			Lap.goToLaptopPage(soft);
			//Lap.clickOnaProductTile(soft);
			cart = new AddToCartPage(driver);
			cart.addaproducttocart(soft);
			goToHomePage(soft);
			phone = new PhonesPage(driver);
			phone.goToPhonePage(soft);
			cart.addmultipleproducts(soft);
			cart.verifycartsum(soft);
			soft.assertAll();
		

		}
	
}

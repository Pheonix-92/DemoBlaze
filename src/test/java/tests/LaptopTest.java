package tests;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pages.LaptopPage;


public class LaptopTest extends BaseTest {
	LaptopPage Lap;
	SoftAssert soft;

@Test(priority=1)
	public void verifyNavigationToLaptopPage() 
{
		// TODO Auto-generated method stub
		System.out.println("Test Case: Verify  the Laptop Page");
		Lap = new LaptopPage(driver);
		soft = new SoftAssert();
		goToHomePage(soft);
		Lap.goToLaptopPage(soft);
		soft.assertAll();

	}
@Test(priority=2)
public void verifyContentsOfLaptopPage()
{
	System.out.println("TestCase:Verify whether the laptop Page loads sucessfully");
	Lap=new LaptopPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	Lap.goToLaptopPage(soft);
	Lap.verifyContentsOfLaptopPage(soft);
	soft.assertAll();
}
@Test(priority=3)
public void verifyPreviousbuttonOnFirstPage()
{
	System.out.println("TestCase: Verify the presence of previous button on the first page");
	Lap=new LaptopPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	Lap.goToLaptopPage(soft);
	Lap.verifyPreviousButton(soft);
	soft.assertAll();
	}
@Test(priority=4)
public void verifyNextbuttonWorks()
{
	System.out.println("TestCase: Verify the presence of next button on the first page and its functioning");
	Lap=new LaptopPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	Lap.goToLaptopPage(soft);
	Lap.verifynextbutton(soft);
	soft.assertAll();
	}
@Test(priority=5)
public void verifyProductTile()
{
	System.out.println("TestCase: Verify navigation to product details while clicking on a product Card");
	Lap=new LaptopPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	Lap.goToLaptopPage(soft);
	Lap.clickOnaProductTile(soft);
	soft.assertAll();
	}
@Test(priority=6)
public void VerifyProduct_Details()
{
	System.out.println("TestCase: Verify details of product tiles are displayed");
	Lap=new LaptopPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	Lap.goToLaptopPage(soft);
	Lap.verifyProductDetails(soft);
	soft.assertAll();
	}


@Test(priority=7)
public void Verify_scroll()
{
	System.out.println("TestCase: Verify scroll of on  product pahge ");
	Lap=new LaptopPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	Lap.goToLaptopPage(soft);
	Lap.verifyProductAfterScroll(soft);
	soft.assertAll();
	}
}




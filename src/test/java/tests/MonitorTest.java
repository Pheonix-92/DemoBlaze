package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pages.LaptopPage;
import pages.PhonesPage;
import pages.MonitorPage;

public class MonitorTest extends BaseTest{
	MonitorPage mn;
	SoftAssert soft;


@Test(priority=1)
public void verifyNavigationToPhonePage() 
{
	// TODO Auto-generated method stub
	System.out.println("Test Case: Verify  the monitor Page");
	mn = new MonitorPage(driver);
	soft = new SoftAssert();
	goToHomePage(soft);
	mn.goToMonitorPage(soft);
	soft.assertAll();

}
@Test(priority=2)
public void verifyContentsOfLaptopPage()
{
	System.out.println("TestCase:Verify whether the laptop Page loads sucessfully");
	mn=new MonitorPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	mn.goToMonitorPage(soft);
	mn.verifyContentsOfMonitorPage(soft);
	soft.assertAll();
}
@Test(priority=3)
public void verifyPreviousbuttonOnFirstPage()
{
	System.out.println("TestCase: Verify the presence of previous button on the first page");
	mn=new MonitorPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	mn.goToMonitorPage(soft);
	mn.verifyPreviousButton(soft);
	soft.assertAll();
	}
@Test(priority=4)
public void verifyProductTile()
{
	System.out.println("TestCase: Verify navigation to product details while clicking on a product Card");
	mn=new MonitorPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	mn.goToMonitorPage(soft);
	mn.clickOnaProductTile(soft);
	soft.assertAll();
	}
@Test(priority=5)
public void VerifyProduct_Details()
{
	System.out.println("TestCase: Verify details of product tiles are displayed");
	mn=new MonitorPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	mn.goToMonitorPage(soft);
	mn.verifyProductDetails(soft);
	soft.assertAll();
	}


@Test(priority=6)
public void Verify_scroll()
{
	System.out.println("TestCase: Verify scroll of on  product page ");
	mn=new MonitorPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	mn.goToMonitorPage(soft);
	mn.verifyProductAfterScroll(soft);
	soft.assertAll();
	}
}


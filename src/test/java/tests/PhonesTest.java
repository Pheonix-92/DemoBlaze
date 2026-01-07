package tests;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pages.LaptopPage;
import pages.PhonesPage;


public class PhonesTest extends BaseTest {
	PhonesPage phone;
	SoftAssert soft;

@Test(priority=1)
	public void verifyNavigationToPhonePage() 
{
		// TODO Auto-generated method stub
		System.out.println("Test Case: Verify  the Phone Page");
		phone = new PhonesPage(driver);
		soft = new SoftAssert();
		goToHomePage(soft);
		phone.goToPhonePage(soft);
		soft.assertAll();

	}
@Test(priority=2)
public void verifyContentsOfPhonePage()
{
	System.out.println("TestCase:Verify whether the phone Page loads sucessfully");
	phone=new PhonesPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	phone.goToPhonePage(soft);
	phone.verifyContentsOfPhonePage(soft);
	soft.assertAll();
}
@Test(priority=3)
public void verifyPreviousbuttonOnFirstPage()
{
	System.out.println("TestCase: Verify the presence of previous button on the first page");
	phone=new PhonesPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	phone.goToPhonePage(soft);
	phone.verifyPreviousButton(soft);
	}
@Test(priority=4)
public void verifyNextbuttonWorks()
{
	System.out.println("TestCase: Verify the presence of next button on the first page and its functioning");
	phone=new PhonesPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	phone.goToPhonePage(soft);
	phone.verifynextbutton(soft);
	}
@Test(priority=6)
public void Verify_scroll()
{
	System.out.println("TestCase: Verify scroll of on  product page ");
	phone=new PhonesPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	phone.goToPhonePage(soft);
	phone.verifyPhoneAfterScroll(soft);
	}
@Test(priority=7)
public void VerifyPhone_Details()
{
	System.out.println("TestCase: Verify details of product tiles are displayed");
	phone=new PhonesPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	phone.goToPhonePage(soft);
    phone.verifyPhoneDetails(soft);
	}
@Test(priority=5)
public void verifyProductTile()
{
	System.out.println("TestCase: Verify product tile");
	phone=new PhonesPage(driver);
	soft=new SoftAssert();
	goToHomePage(soft);
	phone.goToPhonePage(soft);
	phone.clickOnaProductTile(soft);
	}
}
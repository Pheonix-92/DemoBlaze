package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pages.ContactPage;

public class ContactTest extends BaseTest{
	ContactPage ct;
	SoftAssert soft;

@Test(priority=1)
	public void verifyNavigationToContactPage() 
{
		// TODO Auto-generated method stub
		System.out.println("Test Case: Verify  the navigation to Contact Page");
		ct = new ContactPage(driver);
		soft = new SoftAssert();
		goToHomePage(soft);
		ct.goToContact();
		soft.assertAll();

	}
@Test(priority=2)
public void ValidEmailNameMessage() 
{
	// TODO Auto-generated method stub
	System.out.println("Test Case: Verify  the valid email id,name and message");
	ct = new ContactPage(driver);
	soft = new SoftAssert();
	goToHomePage(soft);
	ct.goToContact();
	ct.validEmailNameMessage("kk@gmail.com","keerthy","Is Product S34 available",soft);
	soft.assertAll();

}
@Test(priority=3)
public void EmptyEmailNameMessage() 
{
	// TODO Auto-generated method stub
	System.out.println("Test Case: Verify with empty email id,name and message");
	ct = new ContactPage(driver);
	soft = new SoftAssert();
	goToHomePage(soft);
	ct.goToContact();
	ct.EmptyEmail("","keerthy","Is Product S34 available",soft);
	soft.assertAll();

}	
@Test(priority=4)
public void EmptyEmailEmptyNameEmptyMsg() 
{
	// TODO Auto-generated method stub
	System.out.println("Test Case: Verify with empty email id,name and message");
	ct = new ContactPage(driver);
	soft = new SoftAssert();
	goToHomePage(soft);
	ct.goToContact();
	ct.EmptyEmailEmptyNameEmptyMessage("","","",soft);
	soft.assertAll();

}	
@Test(priority=5)
public void InvalidEmail() 
{
	// TODO Auto-generated method stub
	System.out.println("Test Case: Verify with invalid email id,name and message");
	ct = new ContactPage(driver);
	soft = new SoftAssert();
	goToHomePage(soft);
	ct.goToContact();
	ct.EmptyEmailEmptyNameEmptyMessage("kkhuhj","Meena","S#$ is out of stock",soft);
	soft.assertAll();

}	
@Test(priority=6)
public void close() 
{
	// TODO Auto-generated method stub
	System.out.println("Test Case: Verify close button");
	ct = new ContactPage(driver);
	soft = new SoftAssert();
	goToHomePage(soft);
	ct.goToContact();
	ct.closeContactWindow(soft);
	soft.assertAll();

}	
}

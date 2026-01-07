package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pages.AboutPage;

public class AboutTest extends BaseTest{
	AboutPage abt;
	SoftAssert soft;

@Test(priority=1)
	public void verifyNavigationToAboutPage() 
{
		// TODO Auto-generated method stub
		System.out.println("Test Case: Verify  the navigation to About Page");
		abt = new AboutPage(driver);
		soft = new SoftAssert();
		goToHomePage(soft);
		abt.goToAbout();
		soft.assertAll();

	}
@Test(priority=2)
public void verifytestVideoPlayback()
{
	// TODO Auto-generated method stub
	System.out.println("Test Case: Verify  the navigation to About Page");
	abt = new AboutPage(driver);
	soft = new SoftAssert();
	goToHomePage(soft);
	abt.goToAbout();
	abt.testVideoPlayback();
	soft.assertAll();

}
}
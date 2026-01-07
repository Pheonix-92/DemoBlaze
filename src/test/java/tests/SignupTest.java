package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import pages.SignupPage;

public class SignupTest extends BaseTest {
	SignupPage sign_up;
	SoftAssert soft;

	@Test(priority = 1)
	public void verifySignupWindow() {
		System.out.println("TestCase:Verify whether signup window appears");
		sign_up = new SignupPage(driver);
		goToHomePage(soft);
		sign_up.goToSignup();

	}

	@Test(priority = 2)
	public void validusername() {
		System.out.println("TestCase:Verify Signup with valid credentials");
		sign_up = new SignupPage(driver);
		goToHomePage(soft);
		sign_up.goToSignup();
		sign_up.validUsername("shymaP", "amazon1234", soft);

	}

@Test(priority=3)
public void duplicatevalidusername() {
	System.out.println("TestCase:Verify whether signup with duplicate username");
	sign_up=new SignupPage(driver);
	goToHomePage(soft);
	sign_up.goToSignup();
	sign_up.checkDuplicateUsernameSignup("koroth","devu",soft);
}
	@Test(priority = 4)
	public void emptyusername() {
		System.out.println("TestCase:Verify empty username");
		sign_up = new SignupPage(driver);
		goToHomePage(soft);
		sign_up.goToSignup();
		sign_up.checkEmptyUsername("", "76", soft);

	}
	@Test(priority = 5)
	public void emptypsw() {
		System.out.println("TestCase:Verify empty password");
		sign_up = new SignupPage(driver);
		goToHomePage(soft);
		sign_up.goToSignup();
		sign_up.checkEmptyPassword("devu", "", soft);
}
	@Test(priority = 6)
	public void weakpassword() {
		System.out.println("TestCase:Verify signup with weak password");
		sign_up = new SignupPage(driver);
		goToHomePage(soft);
		sign_up.goToSignup();
		sign_up.weakpassword("lklklklklkl", "a", soft);
}
	@Test(priority = 7)
	public void longusername() {
		System.out.println("TestCase:Verify signup with long username");
		sign_up = new SignupPage(driver);
		goToHomePage(soft);
		sign_up.goToSignup();
		sign_up.longUsername("lklklklklklojkjkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkk", "a", soft);
}
	@Test(priority = 8)
	public void closeSignup() {
		System.out.println("TestCase:Verify close");
		sign_up = new SignupPage(driver);
		goToHomePage(soft);
		sign_up.goToSignup();
		sign_up.closeSignupWindow(soft);
}

}

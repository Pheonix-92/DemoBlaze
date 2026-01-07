package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    LoginPage login;
    SoftAssert soft;
    @Test(priority = 1)
    public void verifyLoginWindow() {
        System.out.println("Test Case: Verify Login Window Opens");

        login = new LoginPage(driver);
        soft = new SoftAssert();

        goToHomePage(soft); // assuming BaseTest has this method
        login.goToLogin();  // fixed syntax
        soft.assertAll();
    }
    @Test(priority = 2)
    public void verifyvalidLoginWindow() {
        System.out.println("Test Case: Verify valid Login Window ");

        login = new LoginPage(driver);
        soft = new SoftAssert();

        goToHomePage(soft); // assuming BaseTest has this method
        login.goToLogin();  // fixed syntax
        login.validUsernamePasswordlogin("koroth","koroth",soft); // make sure this method accepts SoftAssert

        soft.assertAll();
    }
    @Test(priority = 3)
    public void verifyinvalidusernameLogin() {
        System.out.println("Test Case: Verify invalid login ");

        login = new LoginPage(driver);
        soft = new SoftAssert();

        goToHomePage(soft); // assuming BaseTest has this method
        login.goToLogin();  // fixed syntax
        login.invalidUsernamePasswordlogin("aaaaaaaa","aaaa",soft); // make sure this method accepts SoftAssert

        soft.assertAll();
    }
    @Test(priority = 4)
    public void emptyUsernamePasswordlogin() {
        System.out.println("Test Case: Verify empty username Window PopUp");

        login = new LoginPage(driver);
        soft = new SoftAssert();

        goToHomePage(soft); // assuming BaseTest has this method
        login.goToLogin();  // fixed syntax
        login.emptyUsernamePasswordlogin("","",soft); // make sure this method accepts SoftAssert

        soft.assertAll();
    }
    @Test(priority = 5)
    public void logoutAccount() {
        System.out.println("Test Case: Verify account logout");

        login = new LoginPage(driver);
        soft = new SoftAssert();

        goToHomePage(soft); // assuming BaseTest has this method
        login.goToLogin();  // fixed syntax
        login.validUsernamePasswordlogin("koroth","koroth",soft); // make sure this method accepts SoftAssert
        login.logout(soft); // make sure this method accepts SoftAssert

        soft.assertAll();
    }
}

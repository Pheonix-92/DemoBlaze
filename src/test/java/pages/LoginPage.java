package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;
	Actions action;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.action = new Actions(driver);
	}

	public void goToLogin() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='login2']"))).click();
			WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='login2']")));
			popup.isDisplayed();
			System.out.println("Login window Opened");

		} catch (Exception e) {
			System.out.println("Error Opening Login window");
		}
	}

	public void validUsernamePasswordlogin(String username, String password, SoftAssert soft) {
		try {
			System.out.println("User is going to enter the username");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(username);
			System.out.println("User successfully entered the username");

			System.out.println("User is going to enter the password");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword"))).sendKeys(password);
			System.out.println("User successfully entered the password");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Log in']")))
					.click();
			WebElement myAccountHeaderTitle = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
			String welcomeText = myAccountHeaderTitle.getText();
			System.out.println("Login result text: " + welcomeText);
		} catch (Exception e) {
			System.out.println("Test Failed: " + e.toString());
			soft.fail();
		}
	}

	public void invalidUsernamePasswordlogin(String username, String password, SoftAssert soft) {
		try {
			System.out.println("User is going to enter the username");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(username);
			System.out.println("User successfully entered the username");

			System.out.println("User is going to enter the password");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword"))).sendKeys(password);
			System.out.println("User successfully entered the password");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Log in']")))
					.click();
			// Wait for alert
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());

			// Switch to alert
			Alert alert = driver.switchTo().alert();

			// Capture text
			String alertText = alert.getText();
			System.out.println("Alert message: " + alertText);

			// Accept alert
			alert.accept();

			// Validate message
			Assert.assertTrue(alertText.contains("Wrong password."), "Wrong password.. but got: " + alertText);
			System.out.println("Test Passed:Alert is displayed");
		} catch (Exception e) {
			System.out.println("Test Failed: " + e.toString());
			soft.fail();
		}
	}

	public void emptyUsernamePasswordlogin(String username, String password, SoftAssert soft) {
		try {
			System.out.println("User is going to enter the username");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(username);
			System.out.println("User successfully entered the username");

			System.out.println("User is going to enter the password");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword"))).sendKeys(password);
			System.out.println("User successfully entered the password");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Log in']")))
					.click();
			// Wait for alert
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());

			// Switch to alert
			Alert alert = driver.switchTo().alert();

			// Capture text
			String alertText = alert.getText();
			System.out.println("Alert message: " + alertText);

			// Accept alert
			alert.accept();

			// Validate message
			Assert.assertTrue(alertText.contains("Please fill out Username and Password."),
					"Expected Please fill out Username and Password. but got: " + alertText);
			System.out.println("Test Passed:Alert is displayed");
		} catch (Exception e) {
			System.out.println("Test Failed: " + e.toString());
			soft.fail();
		}
	}

	public void logout(SoftAssert soft) {
	    try {
	        // Ensure login modal is closed
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("logInModal")));

	        // Click logout link
	        WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(By.id("logout2")));
	        logoutLink.click();

	        System.out.println("Successfully logged out");

	        // Verify login link reappears
	        WebElement loginLink = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login2")));
	        soft.assertTrue(loginLink.isDisplayed(), "Login link should be visible after logout");

	    } catch (Exception e) {
	        System.out.println("Logout failed: " + e.toString());
	        soft.fail("Logout action did not succeed");
	    }
	}

}

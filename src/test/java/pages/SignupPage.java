package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class SignupPage {
	WebDriver driver;
	WebDriverWait wait;
	Actions action;

	public SignupPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		// this.action = new Actions(driver);
	}

	public void goToSignup() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='signin2']"))).click();
			WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[@id='signInModal']//div[@class='modal-body']//div[1]")));
			popup.isDisplayed();
			System.out.println("SignUp window Opened");

		} catch (Exception e) {
			System.out.println("Error Opening SignUp window");
		}
	}

	public void validUsername(String user_name, String Psw, SoftAssert soft) {
		try {
			System.out.println("Verifying valid username and Valid password");
			WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
			username.clear();
			username.sendKeys(user_name);
			WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
			password.clear();
			password.sendKeys(Psw);

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign up']")))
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
			Assert.assertTrue(alertText.contains("Sign up successful."),
					"Expected Sign up successful. user but got: " + alertText);
			System.out.println("Test Passed:SignUp successful");
		} catch (Exception e) {
			System.out.println("Error verifying valid signup: " + e.toString());
			soft.fail("Expected alert did not appear");
			System.out.println("Test Failed:SignUp Unsuccessful");

		}
	}
	public void longUsername(String user_name, String Psw, SoftAssert soft) {
		try {
			System.out.println("Verifying long username and Valid password");
			WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
			username.clear();
			username.sendKeys(user_name);
			WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
			password.clear();
			password.sendKeys(Psw);

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign up']")))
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
			Assert.assertTrue(alertText.contains("Username is too long."),
					"Expected Username is too long. user but got: " + alertText);
			System.out.println("Test Passed:SignUp Unsuccessful");
		} catch (Exception e) {
			System.out.println("Error verifying Signup with long username: " + e.toString());
			soft.fail("Expected alert did not appear");
			System.out.println("Test Failed:SignUp successful");

		}
	}
	
	public void weakpassword(String user_name, String Psw, SoftAssert soft) {
		try {
			System.out.println("Verifying with long username and Valid password");
			WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
			username.clear();
			username.sendKeys(user_name);
			WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
			password.clear();
			password.sendKeys(Psw);

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign up']")))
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
			Assert.assertTrue(alertText.contains("Password Weak"),
					"Expected Weak Password. user but got: " + alertText);
			System.out.println("Test Passed:SignUp successful");
		} catch (Exception e) {
			System.out.println("Error verifying valid signup: " + e.toString());
			soft.fail("Expected alert did not appear");
			System.out.println("Test Failed:Signup was successful even with very weak password");

		}
	}

	public void checkDuplicateUsernameSignup(String user, String Pswd, SoftAssert soft) {
		try

		{
			System.out.println("Verifying duplicate username and  password");
			WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
			username.clear();
			username.sendKeys(user);
			WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
			password.clear();
			password.sendKeys(Pswd);

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign up']")))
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
			Assert.assertTrue(alertText.contains("This user already exist."),
					"Expected duplicate user alert but got: " + alertText);
			System.out.println("Test Passed:SignUp Unsuccessful");
		} catch (Exception e) {
			System.out.println("Error verifying duplicate signup: " + e.toString());
			soft.fail("Expected alert did not appear");
			System.out.println("Test failed:SignUp successful");
		}
	}

	public void checkEmptyUsername(String user, String Pswd, SoftAssert soft) {
			try

			{
				System.out.println("Verifying Empty username and  password");
				WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
				username.clear();
				username.sendKeys(user);
				WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
				password.clear();
				password.sendKeys(Pswd);

				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign up']")))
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
				System.out.println("Error verifying empty username: " + e.toString());
				soft.fail("Expected alert did not appear");
				System.out.println("Test failed:Alert didnot appear");
			}
	}

	public void checkEmptyPassword(String user, String Pswd, SoftAssert soft) {
		try

		{
			System.out.println("Verifying Empty username and  password");
			WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
			username.clear();
			username.sendKeys(user);
			WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
			password.clear();
			password.sendKeys(Pswd);

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Sign up']")))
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
			System.out.println("Error verifying empty username: " + e.toString());
			soft.fail("Expected alert did not appear");
			System.out.println("Test failed:Alert didnot appear");
		}

	}
	public void closeSignupWindow(SoftAssert soft) {
	    try {
	        // Wait until the signup modal is visible
	        WebElement signupModal = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(By.id("signInModal"))
	        );

	        // Locate the Close button inside the modal
	        WebElement closeButton = signupModal.findElement(
	            By.xpath(".//button[@type='button' and normalize-space()='Close']")
	        );

	        // Click the Close button
	        closeButton.click();

	        // Verify modal is closed (invisible)
	        wait.until(ExpectedConditions.invisibilityOf(signupModal));
	        System.out.println("Test Passed: Signup window closed successfully");

	    } catch (Exception e) {
	        System.out.println("Test Failed: Unable to close signup window - " + e.toString());
	        soft.fail("Signup window did not close properly");
	    }
	}

	

}

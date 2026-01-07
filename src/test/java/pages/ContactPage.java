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

public class ContactPage {
	WebDriver driver;
	WebDriverWait wait;
	Actions actions;
public ContactPage(WebDriver driver)
{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.actions = new Actions(driver);
	}
public void goToContact() {
	try {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Contact']"))).click();
		WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='exampleModal']//div[@class='modal-body']")));
		popup.isDisplayed();
		System.out.println("Contact window Opened");

	} catch (Exception e) {
		System.out.println("Error Opening Contact window");
	}
}
public void validEmailNameMessage(String Email, String Name,String Message, SoftAssert soft) {
	try {
		System.out.println("User is going to enter the email");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-email"))).sendKeys(Email);
		System.out.println("User successfully entered the email");

		System.out.println("User is going to enter the name");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-name"))).sendKeys(Name);
		System.out.println("User successfully entered the password");
		
		System.out.println("User is going to enter the Message");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='message-text']")))
				.sendKeys(Message);
		System.out.println("User successfully entered the message");
		
		WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//div[@id='exampleModal']//button[normalize-space()='Send message']"))); 
		sendButton.click();
		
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
		Assert.assertTrue(alertText.contains("Thanks for the message!!"), "Thanks for the message!!.. but got: " + alertText);
		System.out.println("Test Passed:Alert is displayed");
		} catch (Exception e) {
		System.out.println("Test Failed: " + e.toString());
		soft.fail();
				}
	
}	
public void EmptyEmail(String Email, String Name,String Message, SoftAssert soft) {
	try {
		System.out.println("User is going to enter the name");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-name"))).sendKeys(Name);
		System.out.println("User successfully entered the password");
		
		System.out.println("User is going to enter the Message");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='message-text']")))
				.sendKeys(Message);
		System.out.println("User successfully entered the message");
		
		WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//div[@id='exampleModal']//button[normalize-space()='Send message']"))); 
		sendButton.click();
		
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
		Assert.assertTrue(alertText.contains("Fill in email id"), "Please fill in email id !!.. but got: " + alertText);
		System.out.println("Test failed:Alert is displayed");
		} catch (Exception e) {
		System.out.println("Test Passed:Message couldnt be submiteed" + e.toString());
		soft.fail();
				}

}
public void InvalidEmail(String Email, String Name,String Message, SoftAssert soft) {
	try {
		System.out.println("User is going to enter the email");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-email"))).sendKeys(Email);
		System.out.println("User successfully entered the email");
		
		System.out.println("User is going to enter the name");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-name"))).sendKeys(Name);
		System.out.println("User successfully entered the password");
		
		System.out.println("User is going to enter the Message");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='message-text']")))
				.sendKeys(Message);
		System.out.println("User successfully entered the message");
		
		WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//div[@id='exampleModal']//button[normalize-space()='Send message']"))); 
		sendButton.click();
		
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
		Assert.assertTrue(alertText.contains("Fill in email id"), "Please fill in email id !!.. but got: " + alertText);
		System.out.println("Test failed:Alert is displayed");
		} catch (Exception e) {
		System.out.println("Test Passed:Message couldnt be submitted" + e.toString());
		soft.fail();
				}

}
public void EmptyEmailEmptyNameEmptyMessage(String Email, String Name,String Message, SoftAssert soft) {
	try {
		System.out.println("User is going to enter the email");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-email"))).sendKeys(Email);
		System.out.println("User successfully entered the email");
		
		System.out.println("User is going to enter the name");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-name"))).sendKeys(Name);
		System.out.println("User successfully entered the password");
		
		System.out.println("User is going to enter the Message");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='message-text']")))
				.sendKeys(Message);
		System.out.println("User successfully entered the message");
		
		WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//div[@id='exampleModal']//button[normalize-space()='Send message']"))); 
		sendButton.click();
		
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
		Assert.assertTrue(alertText.contains("Fill in email id,Name &Message "), "Please fill in fields !!.. but got: " + alertText);
		System.out.println("Test failed:Alert is displayed");
		} catch (Exception e) {
		System.out.println("Test : " + e.toString());
		soft.fail();
				}

}
public void closeContactWindow(SoftAssert soft) {
    try {
        // Wait until the Close button is clickable
        WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@id='exampleModal']//button[@type='button' and normalize-space()='Close']")));
        
        // Click the Close button
        closeButton.click();
        System.out.println("Pop up window closed");

        // Verify modal is closed (invisible)
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("exampleModal")));

    } catch (Exception e) {
        System.out.println("Test failed: Couldn't close popup - " + e.toString());
        soft.fail("Exception occurred while closing Contact window");
    }
}


}

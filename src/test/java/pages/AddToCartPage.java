package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class AddToCartPage {
	WebDriver driver;
	WebDriverWait wait;
	Actions actions;
	public AddToCartPage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.actions = new Actions(driver);
		}
	public void goToaddtocart(SoftAssert soft)
	{
	try
	{   
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='cartur']"))).click();
		WebElement empty_pricecart = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//th[normalize-space()='x']")));
		Assert.assertTrue(empty_pricecart.isDisplayed(), "User navigated to cart successfully and empty cart price is zero");
		System.out.println("Test Passed: User navigated to emptycart successfully");
		}
	catch (Exception e) {
		System.out.println("Test Failed:User navigated to emptycart successfully" + e.toString());
		soft.fail();
		}
	}
	public void addaproducttocart(SoftAssert soft)
	{
		try
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement product = driver.findElement(By.xpath("//a[text()=\"Sony vaio i5\"]"));
		    js.executeScript("arguments[0].click();",product);
		    
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Add to cart']"))).click();
		    

			// Wait for alert
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());

			// Switch to alert
			Alert alert = driver.switchTo().alert();

			// Capture text+
			String alertText = alert.getText();
			System.out.println("Alert message: " + alertText);

			// Accept alert
			alert.accept();

			// Validate message
			Assert.assertTrue(alertText.contains("Product added"),
					"Expected Product added. but got: " + alertText);
			System.out.println("Test Passed:Product successfuly added to cart");
		} catch (Exception e) {
			System.out.println("Error verifying add to cart" + e.toString());
			soft.fail("Expected alert did not appear");
			System.out.println("Test Failed:add to cart unsuccessful");

			
		}
	}
	public void addmultipleproducts(SoftAssert soft)
	{
		try
		{
			
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement product = driver.findElement(By.xpath("//a[text()=\"Nokia lumia 1520\"]"));
		    js.executeScript("arguments[0].click();",product);
		    
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Add to cart']"))).click();
		    
		    
		    // Wait for alert
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());

			// Switch to alert
			Alert alert = driver.switchTo().alert();

			// Capture text+
			String alertText = alert.getText();
			System.out.println("Alert message: " + alertText);

			// Accept alert
			alert.accept();

			// Validate message
			Assert.assertTrue(alertText.contains("Product added"),
					"Expected Product added. but got: " + alertText);
			System.out.println("Test Passed:Product successfuly added to cart");
		} catch (Exception e) {
			System.out.println("Error verifying add to cart" + e.toString());
			soft.fail("Expected alert did not appear");
			System.out.println("Test Failed:add to cart unsuccessful");

			
		}
	}
	   public void verifyEmptyCart(SoftAssert soft) {
		   try {
	        // Wait for cart table
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
	        // Check if any product rows exist
	        List<WebElement> cartItems = driver.findElements(By.xpath("//tr"));
	        
	        // The first row is usually the table header, so product rows should be 0
	        boolean isEmpty = cartItems.size() <= 1;

	        // Verify cart is empty
	        Assert.assertTrue(isEmpty, "Cart should be empty when no products are added");

	        // Verify total is 0
	        WebElement totalElement = driver.findElement(By.id("totalp"));
	        String totalText = totalElement.getText();
	        Assert.assertEquals(totalText, "0", "Cart total should be 0 when empty");
	    }
     catch(Exception e){
	 System.out.println("Error verifying empty cart" + e.toString());
	 soft.fail("Expected empty table ");
	 System.out.println("Test Failed:verifying empty cart unsuccessful");
}
	   }
	    
	
public void verifycartsum(SoftAssert soft) {
	try {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='cartur']"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("totalp")));
		 List<WebElement> cartItems = driver.findElements(By.xpath("//tr"));
		 

		 for (WebElement item : cartItems) {
		     System.out.println(item.getText());
		 }

		 WebElement totalElement = driver.findElement(By.id("totalp"));
	        String totalamount = totalElement.getText();
	        System.out.print("total="+totalamount);
	        Assert.assertEquals(totalamount, "2400", "Cart total should be 2400 when two sonyviaoi5 and nokialumina 1520 are added");
		
	}
	catch(Exception e){
		 System.out.println("Error verifying  cart total" + e.toString());
		 soft.fail("Expected table with sony viaoi5 and nokia lumina which adds upto 1610 ");
		 System.out.println("Test Failed:verifying cart sum unsuccessful");
	}
	
}
}

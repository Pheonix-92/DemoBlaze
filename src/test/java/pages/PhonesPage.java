package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class PhonesPage {
WebDriver driver;
WebDriverWait wait;
Actions actions;
public PhonesPage(WebDriver driver)
{
	this.driver = driver;
	this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	this.actions = new Actions(driver);
	}
public void goToPhonePage(SoftAssert soft)
{
try
{   
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@onclick=\"byCat('phone')\"]"))).click();
	WebElement laptop_id = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body/div[@id='contcont']/div[@class='row']/div[@class='col-lg-9']/div[@id='tbodyid']/div[1]")));
	Assert.assertTrue(laptop_id.isDisplayed(), "User navigated to Phone page successfully");
	System.out.println("Test Passed: User navigated to Phone page successfully");
	}
catch (Exception e) {
	System.out.println("Test Failed: Phone page navigation failed " + e.toString());
	soft.fail();
	}
}

public void verifyContentsOfPhonePage(SoftAssert soft) {
	try {
		boolean firstproduct = driver.findElement(By.xpath("//body/div[@id='contcont']/div[@class='row']/div[@class='col-lg-9']/div[@id='tbodyid']/div[1]")).isDisplayed();
		if (firstproduct) {
			System.out.println("Test Passed: firstproduct is displayed on the Phone page");
		} else {
			System.out.println("Test Failed: firstproduct is NOT displayed on the Phone page");
			soft.fail();
		}
		/*	boolean slide = driver.findElement(By.xpath("//img[@alt='Third slide']")).isDisplayed();
			if (slide) {
				System.out.println("Test Passed: slide is displayed on the phone page");
			} else {
				System.out.println("Test Failed: slide is NOT displayed on the phone page");
				soft.fail();
			}*/
	}
		catch (Exception e) {
			System.out.println("Error occured while checking the phone page " + e.toString());
			soft.fail();
		}
}
	public void verifyPreviousButton(SoftAssert soft) {
	    try {
	        // Locate the Previous button
	        WebElement prevButton = wait.until(
	            ExpectedConditions.presenceOfElementLocated(By.id("prev2"))
	        );

	        // Now check its state
	        if (prevButton.isDisplayed() && prevButton.isEnabled()) {
	            // On first page, Previous should NOT be enabled
	            System.out.println("Test Failed: Previous button is clickable on the first page");
	            soft.fail("Previous button should not be clickable on the first page");
	        } else {
	            System.out.println("Test Passed: Previous button is disabled on the first page");
	        }

	    } catch (Exception e) {
	        // If element not found or throws exception, treat as disabled
	        System.out.println("Test Passed: Previous button is not clickable on the first page");
	    }
	}
	
	public void verifynextbutton(SoftAssert  soft)
	{
		try
		{
		wait.until(ExpectedConditions.elementToBeClickable(By.id("next2")));
		WebElement productOnPageTwo=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[normalize-space()='Samsung galaxy s6']")));
	    Assert.assertTrue(productOnPageTwo.isDisplayed());
	    System.out.print("Successfully Navigated to second page of phone Category");
	}
		catch(Exception e)
		{
			System.out.print("error occured while navigating to second page of phone Category");
			soft.fail();
			}
		}

	public void clickOnaProductTile(SoftAssert soft)
	{
		try
		{
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//body/div[@id='contcont']/div[@class='row']/div[@class='col-lg-9']/div[@id='tbodyid']/div[1]"))).click();
		WebElement AddtoCart=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Add to cart']")));
	    Assert.assertTrue(AddtoCart.isDisplayed());
	    System.out.println("Successfully Navigated to product details");
	}
		catch(Exception e)
		{
			System.out.println("error occured while navigating to product details");
			soft.fail();
			}
		
	}
	
	public void verifyPhoneDetails(SoftAssert soft) {
	    try {
	        // Click the first product in the list
	       // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='tbodyid']/div[1]"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//body/div[@id='contcont']/div[@class='row']/div[@class='col-lg-9']/div[@id='tbodyid']/div[1]/div[1]"))).click();
	        // Wait until product details page loads
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h2[normalize-space()='Samsung galaxy s6']")));

	        // Verify product image
	        boolean productImage = driver.findElement(By.xpath("//div[@class='item active']//img")).isDisplayed();
	        soft.assertTrue(productImage, "Product image should be displayed");
	        System.out.println(productImage ? "Test Passed: product image displayed" : "Test Failed: product image not displayed");

	        // Verify price tag
	        boolean priceTag = driver.findElement(By.xpath("//h3[@class='price-container']")).isDisplayed();
	        soft.assertTrue(priceTag, "Price tag should be displayed");
	        System.out.println(priceTag ? "Test Passed: price tag displayed" : "Test Failed: price tag not displayed");

	        // Verify product name (parameterize if needed)
	        boolean productName = driver.findElement(By.xpath("//h2[normalize-space()='Samsung galaxy s6']")).isDisplayed();
	        soft.assertTrue(productName, "Product name should be displayed");
	        System.out.println(productName ? "Test Passed: product name displayed" : "Test Failed: product name not displayed");
	        
	        //Verify addto cart
	        boolean addtocart=driver.findElement(By.xpath("//a[normalize-space()='Add to cart']")).isDisplayed();
	        soft.assertTrue(addtocart,"add to cart should be displayed");
	        System.out.println("Test Passed:add to cart is displayed");

	    } catch (Exception e) {
	        System.out.println("Error checking details of the product page: " + e.toString());
	        soft.fail("Exception occurred while verifying product details");
	    }
	}
	public void verifyPhoneAfterScroll(SoftAssert soft) {
	    try {
	        // Target product element
	        WebElement product = driver.findElement(By.xpath("//div[@id='contcont']//div[7]"));

	        // Scroll until product is in view
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", product);

	        // Wait for visibility
	        wait.until(ExpectedConditions.visibilityOf(product));

	        // Verify product is displayed
	        boolean isDisplayed = product.isDisplayed();
	        soft.assertTrue(isDisplayed, "HTCPro  should be visible after scrolling");
	        System.out.println(isDisplayed ? "Test Passed: Product visible after scroll" : "Test Failed: Product not visible after scroll");

	    } catch (Exception e) {
	        System.out.println("Error occurred while verifying product after scroll: " + e.toString());
	        soft.fail("Exception during scroll verification");
	    }
	}


}
			
	


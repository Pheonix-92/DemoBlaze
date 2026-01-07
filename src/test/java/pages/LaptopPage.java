package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class LaptopPage {
WebDriver driver;
WebDriverWait wait;
Actions actions;
public LaptopPage(WebDriver driver)
{
	this.driver = driver;
	this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	this.actions = new Actions(driver);
	}
public void goToLaptopPage(SoftAssert soft)
{
try
{   
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@onclick=\"byCat('notebook')\"]"))).click();
	WebElement laptop_id = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='tbodyid']//a[text()='Sony vaio i5']")));
	Assert.assertTrue(laptop_id.isDisplayed(), "User navigated to Laptop page successfully");
	System.out.println("Test Passed: User navigated to Product-Laptop page successfully");
	}
catch (Exception e) {
	System.out.println("Test Failed: Product page navigation failed " + e.toString());
	soft.fail();
	}
}

public void verifyContentsOfLaptopPage(SoftAssert soft) {
	try {
		boolean firstproduct = driver.findElement(By.id("tbodyid")).isDisplayed();
		if (firstproduct) {
			System.out.println("Test Passed: firstproduct is displayed on the laptop page");
		} else {
			System.out.println("Test Failed: firstproduct is NOT displayed on the laptop page");
			soft.fail();
		}
			boolean slide = driver.findElement(By.id("carouselExampleIndicators")).isDisplayed();
			if (slide) {
				System.out.println("Test Passed: slide is displayed on the laptop page");
			} else {
				System.out.println("Test Failed: slide is NOT displayed on the laptop page");
				soft.fail();
			}
	}
		catch (Exception e) {
			System.out.println("Error occured while checking the product page " + e.toString());
			soft.fail();
		}
}
	
	    public void verifyPreviousButton(SoftAssert soft) {
	        try {
	            // Locate the Previous button
	            WebElement prevButton = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.id("prev2"))
	            );
	            System.out.println("Checking" +prevButton.isDisplayed());
	            // On the first page, the Previous button should NOT be enabled/clickable
	            if (prevButton.isDisplayed()){
	                System.out.println("Test Failed: Previous button is enabled and clickable on the first page");
	                soft.fail("Previous button should be disabled on the first page");
	            } else {
	                System.out.println("Test Passed: Previous button is disabled on the first page");
	                soft.assertTrue(true, "Previous button is correctly disabled on the first page");
	            }

	        } catch (Exception e) {
	            
	            System.out.println("Test Failed: Previous button not found");
	            soft.fail("Previous button element not found on the page");
	        }
	    }

	
	
	public void verifynextbutton(SoftAssert  soft)
	{
		try
		{
		wait.until(ExpectedConditions.elementToBeClickable(By.id("next2")));
		WebElement productOnPageTwo=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body/div[@id='contcont']/div[@class='row']/div[@class='col-lg-9']/div[@id='tbodyid']/div[1]")));
	    Assert.assertTrue(productOnPageTwo.isDisplayed());
	    System.out.print("Successfully Navigated to second page of Laptop Category");
	}
		catch(Exception e)
		{
			System.out.print("error occured while navigating to second page of laptop Category");
			soft.fail();
			}
		}

	public void clickOnaProductTile(SoftAssert soft)
	{
		try
		{
		wait.ignoring(StaleElementReferenceException.class).until(ExpectedConditions.elementToBeClickable(By.xpath("//body/div[@id='contcont']/div[@class='row']/div[@class='col-lg-9']/div[@id='tbodyid']/div[1]"))).click();
		WebElement AddtoCart=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Add to cart']")));
	    Assert.assertTrue(AddtoCart.isDisplayed());
	    System.out.println("Successfully Navigated to product details");
	}
		catch(Exception e)
		{
			System.out.println("Error occured while navigating to product details");
			soft.fail();
			}
		
	}
	
	public void verifyProductDetails(SoftAssert soft) {
	    try {
	        // Click the first product in the list
	       // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='tbodyid']/div[1]"))).click();
	        wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//div[@id='tbodyid']/div[1]"))).click();
	        // Wait until product details page loads
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//div[@class='item active']//img")));

	        // Verify product image
	        boolean productImage = driver.findElement(By.xpath("//div[@class='item active']//img")).isDisplayed();
	        soft.assertTrue(productImage, "Product image should be displayed");
	        System.out.println(productImage ? "Test Passed: product image displayed" : "Test Failed: product image not displayed");

	        // Verify price tag
	        boolean priceTag = driver.findElement(By.xpath("//h3[@class='price-container']")).isDisplayed();
	        soft.assertTrue(priceTag, "Price tag should be displayed");
	        System.out.println(priceTag ? "Test Passed: price tag displayed" : "Test Failed: price tag not displayed");

	        // Verify product name (parameterize if needed)
	        boolean productName = driver.findElement(By.xpath("//h2")).isDisplayed();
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
	public void verifyProductAfterScroll(SoftAssert soft) {
	    try {
	        // Target product element
	      ;
	        By productLocator = By.xpath("//div[@id='contcont']//div[6]");
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(productLocator));
	        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(productLocator));

	        // Scroll until product is in view
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", product);

	        // Wait for visibility
	        wait.until(ExpectedConditions.visibilityOf(product));

	        // Verify product is displayed
	        boolean isDisplayed = product.isDisplayed();
	        soft.assertTrue(isDisplayed, "MacBook Pro should be visible after scrolling");
	        System.out.println(isDisplayed ? "Test Passed: Product visible after scroll" : "Test Failed: Product not visible after scroll");

	    } catch (Exception e) {
	        System.out.println("Error occurred while verifying product after scroll: " + e.toString());
	        soft.fail("Exception during scroll verification");
	    }
	}


}
			
	


package base;

import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;


public class BaseTest {
	protected static WebDriver driver;
	
@BeforeSuite
	public void launchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	public void goToHomePage(SoftAssert soft)
	{
		try {
		driver.get("https://demoblaze.com/index.html");
		System.out.println("User Successfully Navigated tp DemoBlaze");
		}
		catch(Exception e)
		{
			System.out.println("Error Occured while loading Page-DemoBlaze"+ e.toString());
			soft.fail();
		}
		
		
	}
	@AfterSuite
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}
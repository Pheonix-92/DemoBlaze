package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AboutPage {
	WebDriver driver;
	WebDriverWait wait;
	Actions actions;
public AboutPage (WebDriver driver)
{
	this.driver = driver;
	this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	this.actions = new Actions(driver);
}
public void goToAbout()
{
	try {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='About us']"))).click();
		WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='vjs-poster']")));
		popup.isDisplayed();
		System.out.println("About window Opened");

	} catch (Exception e) {
		System.out.println("Error Opening About window");
	}
	
	}
public void testVideoPlayback() {
 

    try {
        // Wait for the video element to be present
        WebElement video = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//video[@id='example-video_html5_api']")));

        // Check if video is displayed
        if (video.isDisplayed()) {
            System.out.println(" Video element is present on the page.");

            // Try to play the video using JavaScript
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].play();", video);

            System.out.println(" Video playback triggered.");
        } else {
            System.out.println(" Video element is not visible.");
        }
    } catch (Exception e) {
        System.out.println("⚠️ Video test failed: " + e.getMessage());
    }
}
}

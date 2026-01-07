package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class HmTest {
    WebDriver driver;
    WebDriverWait wait;
    SoftAssert soft;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        soft = new SoftAssert();
        driver.manage().window().maximize();
        driver.get("https://demoblaze.com/index.html");
    }

    @Test(priority = 1)
    public void verifyHomePageLoad() {
        String title = driver.getTitle();
        soft.assertTrue(title.contains("STORE"), "Homepage title should contain STORE");
    }

    @Test(priority = 2)
    public void verifyNavBarLinks() {
        // Contact link
        WebElement contactLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Contact']")));
        soft.assertTrue(contactLink.isDisplayed(), "Contact link should be visible");

        // About us link
        WebElement aboutLink = driver.findElement(By.xpath("//a[text()='About us']"));
        soft.assertTrue(aboutLink.isDisplayed(), "About us link should be visible");

        // Cart link
        WebElement cartLink = driver.findElement(By.id("cartur"));
        soft.assertTrue(cartLink.isDisplayed(), "Cart link should be visible");

        // Login link
        WebElement loginLink = driver.findElement(By.id("login2"));
        soft.assertTrue(loginLink.isDisplayed(), "Login link should be visible");

        // Signup link
        WebElement signupLink = driver.findElement(By.id("signin2"));
        soft.assertTrue(signupLink.isDisplayed(), "Signup link should be visible");
    }

    @Test(priority = 3)
    public void verifyProductCategories() {
        // Phones category
        WebElement phones = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Phones']")));
        phones.click();
        soft.assertTrue(driver.findElement(By.id("tbodyid")).isDisplayed(), "Phones category should display products");

        // Laptops category
        WebElement laptops = driver.findElement(By.xpath("//a[text()='Laptops']"));
        laptops.click();
        soft.assertTrue(driver.findElement(By.id("tbodyid")).isDisplayed(), "Laptops category should display products");

        // Monitors category
        WebElement monitors = driver.findElement(By.xpath("//a[text()='Monitors']"));
        monitors.click();
        soft.assertTrue(driver.findElement(By.id("tbodyid")).isDisplayed(), "Monitors category should display products");
    }

    @Test(priority = 4)
    public void verifyContactModal() {
        WebElement contactLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Contact']")));
        contactLink.click();

        WebElement contactModal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleModal")));
        soft.assertTrue(contactModal.isDisplayed(), "Contact modal should be displayed");

        // Close modal
        WebElement closeBtn = driver.findElement(By.xpath("//div[@id='exampleModal']//button[text()='Close']"));
        closeBtn.click();
        wait.until(ExpectedConditions.invisibilityOf(contactModal));
    }

    @Test(priority = 5)
    public void verifyAboutModal() {
        WebElement aboutLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='About us']")));
        aboutLink.click();

        WebElement aboutModal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("videoModal")));
        soft.assertTrue(aboutModal.isDisplayed(), "About modal should be displayed");

        // Close modal
        WebElement closeBtn = driver.findElement(By.xpath("//div[@id='videoModal']//button[text()='Close']"));
        closeBtn.click();
        wait.until(ExpectedConditions.invisibilityOf(aboutModal));
    }

    @AfterClass
    public void tearDown() {
        soft.assertAll();
        driver.quit();
    }
}


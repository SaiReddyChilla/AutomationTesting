package handlingWindowAlertsFrame73;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MultipleWindowPra {

	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void multipleWindowTest() throws InterruptedException {
		String homeWindowId = driver.getWindowHandle();
		driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
		Thread.sleep(3000);
		windowHandleMethod("Not Found");

		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Selenium");
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@value='Search']")).click();
		driver.switchTo().window(homeWindowId);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//img[contains(@src,'ios-button')]")).click();
		Thread.sleep(3000);
		windowHandleMethod("TestFlight - Apple");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='Terms of Service']")).click();
		Thread.sleep(3000);
		windowHandleMethod("Legal - Apple Media Services - Apple");
		Thread.sleep(3000);

	}

	public void windowHandleMethod(String title) {
		Set<String> allWindowHandles = driver.getWindowHandles();
		Iterator<String> it = allWindowHandles.iterator();
		while (it.hasNext()) {
			driver.switchTo().window(it.next());
			if (driver.getTitle().equals(title)) {
				break;
			}
		}
	}

	@AfterMethod
	public void teardown() {
		driver.quit();
	}
}

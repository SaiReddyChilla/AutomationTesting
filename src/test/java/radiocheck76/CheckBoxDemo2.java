package radiocheck76;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckBoxDemo2 {

	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms09.htm");

		// driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void CheckBoxTest() {
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());

	}

	@Test
	public void CheckBoxTest2() throws InterruptedException, IOException {
		List<WebElement> allChecks = driver
				.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));

		JavascriptExecutor js = ((JavascriptExecutor) driver);

		for (int i = 0; i < allChecks.size(); i++) {
			if (!allChecks.get(i).isSelected()) {
				js.executeScript("arguments[0].click();", allChecks.get(i));
				Thread.sleep(3000);
			}
		}

		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
	}

	@Test
	public void CheckBoxTest3() throws InterruptedException {
		List<WebElement> allChecks = driver
				.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		for (int i = 0; i < allChecks.size(); i++) {
			if (allChecks.get(i).isSelected()) {
				js.executeScript("arguments[0].click();", allChecks.get(i));
				Thread.sleep(3000);
			}
		}
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}

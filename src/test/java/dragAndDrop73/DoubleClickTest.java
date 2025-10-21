package dragAndDrop73;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DoubleClickTest {

	WebDriver driver;
	
	@BeforeMethod
	public void setup() throws InterruptedException {
	  driver = new ChromeDriver();
	  driver.get("https://selenium-prd.firebaseapp.com/");
	  driver.manage().window().maximize();
	}
	
	@Test
	public void doubleClickTestDemo() throws InterruptedException
	{
//			driver.findElement(By.xpath("//input[@id='email_field']")).sendKeys("admin123@gmail.com");
//		driver.findElement(By.xpath("//input[@id='password_field']")).sendKeys("admin123");
//		driver.findElement(By.xpath("//button[text()='Login to Account']")).click();
//		Thread.sleep(3000);

		Alert alert = driver.switchTo().alert();
		
		System.out.println("Read the alert "+alert.getText());
		alert.accept();

		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//button[contains(text(),'Intractions')]/parent::div")))
		.doubleClick(driver.findElement(By.xpath("//a[text()='Double Click']")))
		.build()
		.perform();
	
	}
	@AfterMethod
	public  void teardown()
	{
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	//	driver.quit();
	}
	
}

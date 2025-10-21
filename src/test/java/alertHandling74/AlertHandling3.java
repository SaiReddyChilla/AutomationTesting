package alertHandling74;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import net.bytebuddy.build.Plugin.Factory.UsingReflection.Priority;

import org.openqa.selenium.Alert;


public class AlertHandling3 {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://letcode.in/alert");
		driver.manage().window().maximize();
	}
	
	
	@Test (priority=1)
	public void AlertHandlingTest() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
		
		Alert alert = driver.switchTo().alert();
		Assert.assertEquals(alert.getText(), "Hey! Welcome to LetCode");
		alert.accept();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[text()='Confirm Alert']")).click();
		
		 alert =driver.switchTo().alert();
		 System.out.println(alert.getText());
		// Assert.assertEquals(alert.getText(), "Are you happy with LetCode?");
		 Thread.sleep(3000);
		
		alert.dismiss();
		
		
	}
	
//	@Test (priority=2)
//	
//	public void AlertHandlingAcceptandDismiss() throws InterruptedException
//	{
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[text()='Confirm Alert']")).click();
//		
//		Alert alert =driver.switchTo().alert();
//		
//		alert.dismiss();
//		
//	}
	
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
}

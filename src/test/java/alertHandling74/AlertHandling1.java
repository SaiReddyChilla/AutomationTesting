package alertHandling74;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertHandling1 {

	WebDriver driver;
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
	}
	
	@Test
	public void AlertHandlingTest() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@name='proceed']")).click();
		
		Thread.sleep(3000);
		
		//Alert alert= driver.switchTo().alert();
		
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		
//		Assert.assertEquals(alert.getText(), "Please enter a valid user name");
//		
//		alert.accept();
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
}

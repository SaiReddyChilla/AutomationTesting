package practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertHandling1pra {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
	}
	
	@Test
	public void alertHandlingTes() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[text()='Log In']")).click();
		Alert alert=driver.switchTo().alert();
	
		Assert.assertEquals(alert.getText(),"Please enter a valid user name");
		
		alert.accept();
		Thread.sleep(3000);
		
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
}

package waits7576;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ImplictWaitDemo1 {
	
	WebDriver driver;
	@BeforeMethod
	public void setup() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@Test
	public void waitsDemo1() throws InterruptedException
	{
		driver.findElement(By.xpath("//p[text()='Forgot your password? ']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("saichilla");
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}

}

package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ImplicitWaitsDemo1 {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	public void implicitWaits() throws InterruptedException
	{
//		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("reyaz");
//		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("reyaz@123");
		driver.findElement(By.xpath("//p[text()='Forgot your password? ']/parent::div")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("reyaz123");
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}

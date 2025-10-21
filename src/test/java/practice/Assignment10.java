package practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment10 {

	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void checkingAlertTest() throws InterruptedException
	{
		//login=mngr634049
		//paswd=demabYv

		driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr634049");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("demabYv");
		driver.findElement(By.xpath("//input[@name='btnLogin']")).click();
		
		driver.findElement(By.xpath("//a[text()='Delete Customer']")).click();
		driver.findElement(By.xpath("//input[@name='cusid']")).sendKeys("9238934");
		driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();
		

		Alert alert=driver.switchTo().alert();
		alert.accept();
		Thread.sleep(3000);
		alert.accept();
		Thread.sleep(3000);
	
	}
	
	
	@AfterMethod
	public void tearDown()
	{
	//	driver.quit();
	}
	
}

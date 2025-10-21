package alertHandling74;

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
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void alertConceptTest() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr629853");
		driver.findElement(By.name("password")).sendKeys("qwe123!");
		driver.findElement(By.cssSelector("input[name='btnLogin']")).click();
		
		driver.findElement(By.xpath("//a[text()='Delete Account']")).click();
		driver.findElement(By.xpath("//input[@name='accountno']")).sendKeys("89348934");
		driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
	
	
}

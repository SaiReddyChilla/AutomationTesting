package frameHandling74;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FramesHandling2Pra {

	
	WebDriver driver;
	
	@BeforeMethod
	
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.angelfire.com/super/badwebs/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void framesHandlingTest() throws InterruptedException
	{
		
		driver.switchTo().frame("contents");
		driver.findElement(By.xpath("//font[contains(text(),'\"I Hate Frames\"')]")).click();
		Thread.sleep(3000);

		driver.switchTo().defaultContent();
		
		driver.switchTo().frame("contents");
		driver.findElement(By.xpath("//a[contains(@href,'monkeyspaw')]")).click();
		Thread.sleep(3000);
	}
	
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
	
	
	
	
}

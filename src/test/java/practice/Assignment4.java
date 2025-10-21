package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment4 {

	WebDriver driver;
	
	@BeforeMethod
	
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("  https://emicalculator.net/");
		driver.manage().window().maximize();
	
	}
	
	@Test
	public void dragAndDrop()
	{
		//driver.switchTo().frame(0);
	Actions action = new Actions(driver);	
	action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loanamountslider']/child::span")), 80, 0).pause(3000)
	.perform();
	
	action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loaninterestslider']/child::span")),40,0).pause(3000).perform();
	
	action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loantermslider']/child::span")),-170,0).pause(3000).
	perform();
	
	}
	
	
	
	@AfterMethod
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}
	
	
	
}

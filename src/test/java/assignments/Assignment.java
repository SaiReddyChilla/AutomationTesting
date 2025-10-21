package assignments;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment {

	WebDriver driver;
	@BeforeMethod
	public void setup()
	
	{
		driver = new ChromeDriver();
		driver.get("  https://emicalculator.net/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void emiCalculatorTest()
	{
		Actions action = new Actions(driver);
		

		action.dragAndDropBy(driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default']")), 80, 0)
		.pause(3000)	.build()
			.perform();
			
		action.dragAndDropBy(driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default']")), 150, 0)
		.pause(3000).build().perform();
		
		Actions action3= new Actions(driver);
		
		action3.dragAndDropBy(driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default' and @style='left: 50%;']")),50,0)
		.pause(3000)
		.build().perform();
		
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}

package dragAndDrop73;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RightClickPra {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
	}
	
//	@Test
//	public void rightClickTest()
//	{
//		Actions action = new Actions(driver);
//		action.contextClick().pause(3000).perform();
//		
//		
//		action.contextClick(driver.findElement(By.xpath("//span[text()='right click me']")))
//		.keyDown(Keys.ARROW_DOWN)
//		.pause(3000)
//		.keyDown(Keys.ARROW_DOWN)
//		.pause(3000)
//		.keyDown(Keys.ARROW_DOWN)
//		.pause(3000)
//		
//		.keyDown(Keys.ENTER)
//		.build()
//		.perform();
//	}
	
	
	@Test
	public void rightClickMethod()
	{
		Actions action = new Actions(driver);
		
		action.contextClick().pause(3000).perform();
		
		action.contextClick(driver.findElement(By.xpath("//span[text()='right click me']")))
		.pause(3000)
		.keyDown(Keys.ARROW_DOWN)
		.pause(3000)
		.keyDown(Keys.ARROW_DOWN)
		.pause(3000)
		.keyDown(Keys.ARROW_DOWN)
		.pause(3000)
		.keyDown(Keys.ARROW_DOWN)
		.pause(3000)
		.keyDown(Keys.ENTER)
		.pause(7000)
		.perform();
		
		
		
				
	}
	
	
	
	@AfterMethod
	public void teardown()
	{
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.quit();
	}
	
}

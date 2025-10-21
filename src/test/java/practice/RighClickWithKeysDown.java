package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RighClickWithKeysDown {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void rightClickDemo()
	{
		Actions action = new Actions(driver);
		
		action.contextClick(driver.findElement(By.xpath("//span[contains(text(),'right click me')]"))).pause(3000)
		.keyDown(Keys.ARROW_DOWN)
		.keyDown(Keys.ARROW_DOWN)
		.keyDown(Keys.ARROW_DOWN)
		.keyDown(Keys.ENTER)
		.perform();
		
		
		
		
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	
}

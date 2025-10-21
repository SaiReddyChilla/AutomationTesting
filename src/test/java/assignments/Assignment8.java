package assignments;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment8 {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		
		driver.get("https://selenium-prd.firebaseapp.com/double-click.html");
		driver.manage().window().maximize();
	
	}
	
	@Test
	public void doubleClickTest()
	{
		Actions action = new Actions(driver);
		
		action.moveToElement(driver.findElement(By.xpath("//button[text()='Login to Account']"))).build()
				.perform();
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}

}

package session72XpathMouseHover;

import java.awt.Desktop.Action;
import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseHover {

	WebDriver driver;
	
	@BeforeMethod 
	
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://www.kvb.co.in/");
		driver.manage().window().maximize();
	}
	
	
	@Test
	
	public void mouserHoverTest()
	{
		Actions action = new Actions(driver);
		
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Personal']")))
		.pause(3000).moveToElement(driver.findElement(By.xpath("//a[text()='Loans ']")))
		.click(driver.findElement(By.xpath("//a[text()='Vehicle Loans']"))).pause(5000)	
		.perform();
		
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
}

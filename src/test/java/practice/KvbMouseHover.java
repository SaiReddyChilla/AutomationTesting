package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class KvbMouseHover {


		WebDriver driver;
		
		@BeforeMethod
		
		public void setup()
		{
			driver= new ChromeDriver();
			driver.get("https://www.kvb.co.in/");
			driver.manage().window().maximize();
			
		}
		
		
		@Test
		public void mouseHoverElement()
		{
			Actions action= new Actions(driver);
			
			action.moveToElement(driver.findElement(By.xpath("//a[text()='Personal']"))).
			pause(3000)
			.moveToElement(driver.findElement(By.xpath("//a[text()='Deposits ']")))
			.pause(3000)
			.click(driver.findElement(By.xpath("//a[contains(text(),'KVB Money Mala Plus')]")))
			.perform();
			
			System.out.println(driver.getTitle());
			
			
			
		}
		
		@AfterMethod
		public void teardown()
		{
			driver.quit();
		}
		
		
	

}

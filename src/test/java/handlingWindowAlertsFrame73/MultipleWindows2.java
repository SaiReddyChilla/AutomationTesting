package handlingWindowAlertsFrame73;

import java.sql.Driver;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MultipleWindows2 {

		WebDriver driver;
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void MultipleWindowHandles() throws InterruptedException 
	{
		String homeWindowHandle = driver.getWindowHandle();
		driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
		Set<String> allWindowHandles = driver.getWindowHandles();
		Iterator<String> it = allWindowHandles.iterator();
		
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			
			if(driver.getTitle().equals("Not Found"))
					{
				break;
					}
		}
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Selenium");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		allWindowHandles = driver.getWindowHandles();
		it = allWindowHandles.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("selenium - Android Apps on Google Play"))
			{
				break;
			}
			
		}
		
		driver.switchTo().window(homeWindowHandle);
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//img[contains(@src,'ios-button')]")).click();
		
		allWindowHandles = driver.getWindowHandles();
		it = allWindowHandles.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("TestFlight - Apple"))
			{
				break;
			}
			
		}
		driver.findElement(By.xpath("//a[text()='Terms of Service']")).click();
		
		allWindowHandles = driver.getWindowHandles();
		it = allWindowHandles.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("Legal - Apple Media Services - Apple"))
			{
				break;
			}
		}
		driver.findElement(By.xpath("//a[text()='Choose your country/region']")).click();
		allWindowHandles = driver.getWindowHandles();
		it = allWindowHandles.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("Legal - Apple Media Services - Apple"))
			{
				break;
			}
		}
		
		
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}

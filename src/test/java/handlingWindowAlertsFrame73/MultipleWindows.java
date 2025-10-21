package handlingWindowAlertsFrame73;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleWindows {

	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();	
	}
	
	@Test
	public void multipleWindowTest() throws InterruptedException
	{
		String homeWindowID= driver.getWindowHandle();
		
		driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
		Thread.sleep(3000);
		
		Set<String> allWindowHandles = driver.getWindowHandles();
		
		Iterator<String> it = allWindowHandles.iterator();
		System.out.println(driver.getWindowHandles());
		System.out.println();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			
			if(driver.getTitle().equals("Not Found"))
			{
				break;
			}
		}
		
		
		   driver.findElement(By.xpath("//input[@name='q']")).sendKeys("selenium");
		   driver.findElement(By.xpath("//input[@value='Search']")).click();
		   
		   
		   Thread.sleep(3000);
		   
		   driver.switchTo().window(homeWindowID);
		   Thread.sleep(3000);
		   driver.findElement(By.xpath("//img[contains(@src,'ios-button')]")).click();
		   allWindowHandles = driver.getWindowHandles();
		  it= allWindowHandles.iterator();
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

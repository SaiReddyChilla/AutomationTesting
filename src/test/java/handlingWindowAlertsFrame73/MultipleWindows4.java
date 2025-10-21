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

public class MultipleWindows4{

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
		String homeWindowId=driver.getWindowHandle();
		driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
		switchToHandle("Not Found");
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("selenium");
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		
		driver.switchTo().window(homeWindowId);
		driver.findElement(By.xpath("//img[contains(@src,'ios-button')]")).click();
		
		switchToHandle("TestFlight - Apple");
		driver.findElement(By.xpath("//a[text()='Terms of Service']")).click();
		switchToHandle("Legal - Apple Media Services - Apple");
		driver.findElement(By.xpath("//a[text()='Choose your country/region']")).click();
		switchToHandle("//a[text()='Choose your country/region']");
		driver.findElement(By.xpath("//h2[text()='Choose your country/region']")).getText();
		
	}
	
	public void switchToHandle(String title)
	{
	Set<String> allWindowId=driver.getWindowHandles();	
	Iterator<String> it=allWindowId.iterator();
	while(it.hasNext())
	{
		driver.switchTo().window(it.next());
		if(driver.getTitle().equals(title))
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

package practice;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SwitchingToMultipleWindow {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void switchingDemo() throws InterruptedException
	{
		String homeWindowId= driver.getWindowHandle();
		
		WebElement block=driver.findElement(By.xpath("//p[text()='Partner With Us']/parent::div"));
		
		List<WebElement> allItems=block.findElements(By.tagName("div"));
		
		System.out.println(allItems.size());
		
		for(int i=0;i<allItems.size();i++)
		{
			WebElement items= allItems.get(i);
			System.out.println(items.getText());
			Thread.sleep(3000);
			items.click();
			Thread.sleep(3000);

			System.out.println(driver.getTitle());
			
		}
			Set<String> allWindows=driver.getWindowHandles();
			Iterator<String> it=allWindows.iterator();
			//driver.switchTo().window(driver.findElement(By.xpath(")))
		
			while(it.hasNext())
			{
				driver.switchTo().window(it.next());
				if(driver.getTitle().equals("Online Furniture Shopping Store: Shop Online in India for Furniture, Home Decor, Homeware Products @ Pepperfry\r\n"
						+ ""))
				{
					break;
				}
			}
			//Thread.sleep(3000);
			//driver.switchTo().window(homeWindowId);
		}
		
	
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
	
	////p[text()='Partner With Us']/parent::div
}

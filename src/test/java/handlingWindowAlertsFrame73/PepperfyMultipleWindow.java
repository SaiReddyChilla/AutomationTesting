package handlingWindowAlertsFrame73;

import java.time.Duration;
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

public class PepperfyMultipleWindow {

	WebDriver driver;
	
	@BeforeMethod
	
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	public void peperfryApp() throws InterruptedException
	{
		WebElement block=driver.findElement(By.xpath("//p[text()='Partner With Us']/parent::div"));
		List<WebElement> allItems=block.findElements(By.tagName("div"));
	System.out.println(allItems.size());
	
	for(int i=0;i<allItems.size();i++)
	{
	WebElement items=allItems.get(i);	
	System.out.println(items.getText());
	String homeWindowId=driver.getWindowHandle();
	items.click();
	Thread.sleep(3000);
	switchToMultipleWindow("Online Furniture Shopping Store: Shop Online in India for Furniture, Home Decor, Homeware Products @ Pepperfry\r\n"
			+ "  ");
	Thread.sleep(3000);
	driver.switchTo().window(homeWindowId);
	switchToMultipleWindow("Online Furniture Shopping Store: Shop Online in India for Furniture, Home Decor, Homeware Products @ Pepperfry\r\n"
			+ "");
	
	}
	
	}
	
	public void switchToMultipleWindow(String title)
	{
		Set<String> allWindows=driver.getWindowHandles();
		Iterator<String> it=allWindows.iterator();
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

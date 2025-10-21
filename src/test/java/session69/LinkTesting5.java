package session69;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;


public class LinkTesting5 {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void flipkartLink()
	{
		WebElement block = driver.findElement(By.xpath("//div[text()='CONSUMER POLICY']/parent::div"));
		List<WebElement> allLinks= block.findElements(By.tagName("a"));
		System.out.println(allLinks.size());
		
		for(int i=1;i<allLinks.size();i++)
		{
			WebElement links= allLinks.get(i);
			System.out.println(links.getText());
			links.click();
			driver.navigate().back();
			block=driver.findElement(By.xpath("//div[text()='CONSUMER POLICY']/parent::div"));
			allLinks=block.findElements(By.tagName("a"));
			
		}
	
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();

	}
	
	
}

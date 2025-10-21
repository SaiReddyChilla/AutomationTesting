package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScrollMultipleElementDemo {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new FirefoxDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void clickMultipleLinksTest() throws InterruptedException
	{
		
		//To scroll upto some index value
		
				//		((JavascriptExecutor)driver).executeScript("window.scrollBy(0,1000)");
				//		Thread.sleep(3000);
		
		//to scroll upto bottom
		
				//			((JavascriptExecutor)driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
				//			
				//			Thread.sleep(3000);
		
		//p[text()='Partner With Us']/parent::div/descendant::/div	
		
		
		//To Scroll upto particular element
		
//		WebElement element= driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']"));
//		
//		((JavascriptExecutor)driver).executeScript("arguments[0].click()",element);
//		Thread.sleep(3000);
		
		
		//clicking multipleElements in block
		
//		List<WebElement> allLinks= driver.findElements(By.xpath("//p[text()='Partner With Us']/parent::div/descendant::div"));
//		JavascriptExecutor js = ((JavascriptExecutor)driver);
//		WebElement element=null;
//		
//		for(int i=0;i<allLinks.size();i++)
//		{
//			element =allLinks.get(i);
//			js.executeScript("arguments[0].click();",element);
//			Thread.sleep(3000);
//			
//		}
		
		List<WebElement> allLinks=driver.findElements(By.xpath("//p[contains(text(),'Partner With Us')]/parent::div/descendant::div"));
	
		JavascriptExecutor js= ((JavascriptExecutor)driver);
		
		WebElement element=null;
		
		for(int i=0;i<allLinks.size();i++)
		{
			element=allLinks.get(i);
			js.executeScript("arguments[0].click()", element);
			Thread.sleep(3000);
		}
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
}

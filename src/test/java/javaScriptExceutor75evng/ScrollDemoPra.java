package javaScriptExceutor75evng;

import java.util.Iterator;
import java.util.List;
import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScrollDemoPra {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void scrollDownTest() throws InterruptedException
	{
//scroll upto someElement
		
		//((JavascriptExecutor)driver).executeScript("window.scrollBy(0,5000);");

		
//scroll upto bottomElement		
		
	//	((JavascriptExecutor)driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
	
//scroll upto particular element
		
//	WebElement element = driver.findElement(By.xpath("//div[text()='Become a Franchisee']"));
//	JavascriptExecutor js = ((JavascriptExecutor)driver);
//	js.executeScript("arguments[0].click();",element);
//	Thread.sleep(3000);
		
		
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		
		
//		
//		List<WebElement> allLinks =driver.findElements(By.xpath("//p[text()='Partner With Us']/parent::div/descendant::div"));
//		
//		JavascriptExecutor js = ((JavascriptExecutor)driver);
//		
//		for(int i=0;i<allLinks.size();i++)
//		{
//			WebElement element = allLinks.get(i);
//			js.executeScript("arguments[0].click();", element);
//			Thread.sleep(2000);
//		}
	
		
	}
	
	
	
	@AfterMethod
	public void teardown()
	{
		//driver.quit();
	}
	
}

package javaScriptExceutor75evng;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;


public class ScrollToElement {

	WebDriver driver;
	
	@BeforeMethod
	public void setUp() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@Test
	public void scrollTest() throws InterruptedException
	{
		
		//((JavascriptExecutor)driver).executeScript("window.scroll(0,1000)");
		
		//To scroll upto we are mentioned y-axis
		
//				JavascriptExecutor js =((JavascriptExecutor)driver);
//				
//				js.executeScript("window.scroll(0,1000);");
		
		
		//To scroll Upto bottom of the page
		
		//To find the total page of the pixel heigth( document.body.scrollHeigth)
		
		//((JavascriptExecutor)driver).executeScript("window.scrollBy(0,12642)");
		
		
		//Thread.sleep(3000);
		
	//	WebElement element = driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']"));
		
	//	((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
	//	driver.findElement(By.className("close-modal")).click();
	//	Thread.sleep(3000);
		
		//element.click();
		
	//	Thread.sleep(3000);
		
		
		
		///To-SCROLL UPTO MENTIONED INTERFFACE
		
		WebElement element = driver.findElement(By.xpath("//div[text()='Sell on Pepperfry']"));
		
		JavascriptExecutor js =((JavascriptExecutor)driver);
		
		js.executeScript("arguments[0].click();", element);
		
		Thread.sleep(3000);
		
		
		
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
		
	}
}

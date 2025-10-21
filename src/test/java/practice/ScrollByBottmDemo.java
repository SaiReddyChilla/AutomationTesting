package practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScrollByBottmDemo {

	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.pepperfry.com/");
		driver.manage().window().maximize();

	}

	@Test
	public void scrollBottomTest() throws InterruptedException
	{
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(3000);
	}
	
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	
}

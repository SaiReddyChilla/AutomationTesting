package javaScriptExceutor75evng;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;




public class ScrollToBottom {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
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
	public void teardown()
	{
		driver.quit();
	}
}

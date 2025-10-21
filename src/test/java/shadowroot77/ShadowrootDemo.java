package shadowroot77;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShadowrootDemo {

	WebDriver driver;
	
	@BeforeMethod
	
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("http://watir.com/examples/shadow_dom.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void shadowDomTest() throws InterruptedException
	{
		WebElement shadowHost1= driver.findElement(By.xpath("//div[@id='shadow_host']"));
		
		SearchContext shadowRoot = shadowHost1.getShadowRoot();
		
		WebElement element = shadowRoot.findElement(By.cssSelector("input[type='text']"));
		element.sendKeys("selenium");
		Thread.sleep(3000);
	
	
	
	}
	
	
	
	@AfterMethod
	
	public void teardown()
	{
		driver.quit();
	}
	
	
}




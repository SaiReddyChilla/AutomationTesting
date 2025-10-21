package assignments;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Assignment9 {

	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/guru99home/");
		//String homeWindowHandle = driver.getWindowHandle();
		driver.manage().window().maximize();
	}
	
	@Test
	public void alertHandlingAndFrameSwitchingTest() throws InterruptedException
	{
		driver.switchTo().frame("a077aa5e");
		driver.findElement(By.xpath("//img[contains(@src,'Jmeter720')]")).click();
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		Set<String> allWindowHandles = driver.getWindowHandles();
		Iterator<String> it = allWindowHandles.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("Selenium Live Project for Practice"))
			{
				break;
			}
			driver.findElement(By.xpath("//p[text()='Top Tutorials']/ancestor::div[contains(@class,'wp-block-kadence-column')][1]/descendant::span[@class='kt-blocks-info-box-title']")).getText();
		}
	}

@AfterMethod
public void tearDown()
{
	driver.quit();
}

}




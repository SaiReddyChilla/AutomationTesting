package frameHandling74;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FramesHandling1 {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void framesSwitching() throws InterruptedException
	{
		//switchTo() frame using index values 
		//driver.switchTo().frame(0);
		
		
		//switchTo() frame using String
		//driver.switchTo().frame("name or id attribute");
		
		//driver.switchTo().frame("demo-frame");		//o/p: error: No frame element found by name or id demo-frame
		
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src=\"/resources/demos/droppable/default.html\"]")));
		
		
	//	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@src,'droppable')]")));
		
		Actions action = new Actions(driver);
		
		action.dragAndDrop(driver.findElement(By.xpath("//div[@id='draggable']")), driver.findElement(By.xpath("//div[@id='droppable']")))
		.build().perform();
		Thread.sleep(3000);
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
}

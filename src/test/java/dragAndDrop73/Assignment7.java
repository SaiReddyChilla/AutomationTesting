package dragAndDrop73;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class Assignment7 {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("  https://emicalculator.net/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void emicalculatorDragTest()
	{

		Actions action = new Actions(driver);
		action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loanamountslider']/descendant::span")), 80, 0).pause(3000)
		.build().perform();
		
		
		action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loaninterestslider']/descendant::span")), 150, 0)
		.pause(3000).build().perform();
		
		action.dragAndDropBy(driver.findElement(By.xpath("//div[contains(@id,'loantermslider')]/descendant::span")), -100, 0)
		.pause(3000).build().perform();
		
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
}

package dragAndDrop73;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Assignment7Pra {

	WebDriver driver;
	
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://emicalculator.net/ ");
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void emiCalaculatroDragAndDrop()
	{
		Actions actions = new Actions(driver);
		
		actions.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loanamountslider']/descendant::span")),
				
				80, 0).pause(3000).perform();
	
		
//		actions.dragAndDropBy(driver.findElement(By.xpath("//div[@id='loanamountslider']/descendant::span")), 80, 0).pause(3000)
//		.build().perform();
		
		actions.contextClick(driver.findElement(By.xpath(null)))
	}
	
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
}

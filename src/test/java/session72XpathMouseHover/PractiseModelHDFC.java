package session72XpathMouseHover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PractiseModelHDFC {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
	driver= new ChromeDriver();	
	driver.get("https://www.kvb.co.in/");
	driver.manage().window().maximize();
	}
	
	@Test
	public void hdfcNetBankingMethod()
	{
		Actions actions= new Actions(driver);
		
		actions.moveToElement(driver.findElement(By.xpath("//a[text()='Business']")))
		.pause(3000)
		.moveToElement(driver.findElement(By.xpath("//a[text()='Services '][1]")))
		.pause(3000)
		.click(driver.findElement(By.xpath("//a[text()='General Insurance']")))
		.pause(3000)
		.build()
		.perform();
		
	}
	
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	
	
	
	
	
}

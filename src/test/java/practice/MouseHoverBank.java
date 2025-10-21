package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseHoverBank {
	
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();
	//	driver.get("//a[text()='Personal']");
		driver.get("https://www.kvb.co.in/ilogin/");
		driver.manage().window().maximize();	
	}
	
	
	@Test
	public void mouseHoverMethod() throws InterruptedException
	{
		Actions action = new Actions(driver);
	
		action.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Personal')]")))
		.pause(3000)
		.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Loans ')]")))
		.pause(3000)
		.click((driver.findElement(By.xpath("//a[contains(text(),'Personal Loan Corporate')]"))))
		.pause(3000)
		.build()
		.perform();
		
	}
	
	@Test(priority=1)
	public void mouseHover()
	{
		Actions action2=new Actions(driver);
		action2.moveToElement(driver.findElement(By.xpath("//a[text()='Personal']"))).pause(3000).
		moveToElement(driver.findElement(By.xpath("//a[text()='Cards ']"))).pause(3000).
		click(driver.findElement(By.xpath("//a[text()='Savings / Current']")));
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
		
	}
	

}

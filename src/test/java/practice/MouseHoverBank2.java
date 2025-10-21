package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MouseHoverBank2 {
	
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();
	//	driver.get("//a[text()='Personal']");
		driver.get("https://www.kvb.co.in/ilogin/");
		driver.manage().window().maximize();	
	}
	
	
//	@Test
//	public void mouseHoverMethod() throws InterruptedException
//	{
//		Actions action=new Actions(driver);
//		action.moveToElement(driver.findElement(By.xpath("//a[text()='Personal']"))).
//		pause(3000).moveToElement(driver.findElement(By.xpath("//a[text()='Loans ']"))).pause(3000)
//		.click(driver.findElement(By.xpath("//a[text()='Two Wheeler Loan']"))).perform();
//		
//		Thread.sleep(3000);
//		
//	
//		
//	}
	
	@Test(priority=1)
	public void mouseHover()
	{
		Actions action2=new Actions(driver);
		action2.moveToElement(driver.findElement(By.xpath("//a[text()='Personal']"))).pause(3000).
		moveToElement(driver.findElement(By.xpath("//a[text()='Cards ']"))).pause(3000).
		click(driver.findElement(By.xpath("//a[text()='Savings / Current']"))).perform();
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
		
	}
	

}

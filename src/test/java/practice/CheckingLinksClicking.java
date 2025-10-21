package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;

public class CheckingLinksClicking {

	
	WebDriver driver;
	
	@BeforeMethod
	public void setup() throws InterruptedException
	{
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	}
	
	
	@Test
	public void dropDownTesting() throws InterruptedException
	{
		WebElement block= driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		Select s1= new Select(block);
		s1.selectByIndex(12);
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("materials");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		Thread.sleep(3000);
		
//		new Select(driver.findElement(By.xpath("//select[@id='searchDropdownBox']"))).selectByContainsVisibleText("books");
//		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("materials");
//		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		
		new Select(driver.findElement(By.xpath("//select[@id='searchDropdownBox']"))).selectByValue("search-alias=jewelry");
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("materials");
		driver.findElement(By.xpath("///input[@id='nav-search-submit-button']")).click();
		
	}
	
	
	@AfterMethod
	
	public void teardown()
	{
		//driver.quit();
	}
	
}

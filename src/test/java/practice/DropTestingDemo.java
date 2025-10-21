package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DropTestingDemo {
	
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void dropTestingAmzn()
	{
	//	driver.findElement(By.id("searchDropdownBox")).sendKeys("book");
		
		WebElement drop= driver.findElement(By.id("searchDropdownBox"));
		Select s1= new Select(drop);
		//s1.selectByIndex(11);
	//	s1.selectByVisibleText("Books");
		s1.selectByValue("search-alias=stripbooks");
	//	new Select(driver.findElement(By.id("searchDropdownBox"))).selectByIndex(12);
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Harry Potters");
		driver.findElement(By.id("nav-search-submit-button")).click();
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}

}

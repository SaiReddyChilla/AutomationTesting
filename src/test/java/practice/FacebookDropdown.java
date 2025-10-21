package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FacebookDropdown {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();	
	}
	
	@Test
	public void flipkartDropDown()
	{
		driver.findElement(By.xpath("//a[contains(text(),'Create new account')]")).click();
		new Select(driver.findElement(By.xpath("//select[@name='birthday_day']"))).selectByVisibleText("28");
		new Select(driver.findElement(By.xpath("//Select[@name='birthday_month']"))).selectByVisibleText("Sep");
		new Select(driver.findElement(By.xpath("//select[@name='birthday_year']"))).selectByVisibleText("2025");
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	
	
	
	
}

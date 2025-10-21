package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ApplicationAdactinDropDown {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void dropdownApplication()
	{
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("reyaz0806");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("reyaz123");
		driver.findElement(By.xpath("//input[@class='login_button']")).click();
		
		
		WebElement drop= driver.findElement(By.xpath("//select[@class='search_combobox']"));
		
		List<WebElement> allDrops=drop.findElements(By.tagName("option"));
		System.out.println(allDrops.size());
		
		for(int i=0;i<allDrops.size();i++)
		{
			System.out.println(allDrops.get(i));
		}
		
		//to collect hotels dropdown elements
		drop=driver.findElement(By.xpath("//select[@id='hotels']"));
		allDrops=drop.findElements(By.tagName("option"));
		System.out.println(allDrops.size());
		
		for(WebElement x:allDrops)
		{
			System.out.println(x.getText());
		}
		
		//to collect RoomType
		
		drop=driver.findElement(By.xpath("//select[@id='room_type']"));
		allDrops=drop.findElements(By.tagName("option"));
		System.out.println(allDrops.size());
		
		for(WebElement items:allDrops)
		{
			System.out.println(items.getText());
		}
		
	}
	
	
	
	@AfterMethod
	public void tearDown()
	{
		//driver.quit();
	}

}

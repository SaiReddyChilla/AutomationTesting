package assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment5 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("username")).sendKeys("reyaz0806");
		
		driver.findElement(By.id("password")).sendKeys("reyaz123");
		
		driver.findElement(By.id("login")).click();
		
		WebElement block = driver.findElement(By.id("location"));
		
		List<WebElement> allItems = block.findElements(By.tagName("option"));
		
		System.out.println(allItems.size());
		
		for(WebElement items:allItems)
		{
			System.out.println(items.getText());
		}
		
		block = driver.findElement(By.id("hotels"));
		allItems = block.findElements(By.tagName("option"));
		
		System.out.println("No of items in HotelTestCase "+ allItems.size());
		
		for(int i=0;i<allItems.size();i++)
		{
			WebElement items = allItems.get(i);
			
			System.out.println(items.getText());
		}
		
		block = driver.findElement(By.id("room_type"));
		
		allItems = block.findElements(By.tagName("Option"));
		
		System.out.println("No of TestCase in RoomType"+allItems.size());
		
		for(WebElement items:allItems)
		{
			System.out.println(items.getText());
		}
		
		driver.quit();
		
		
	}

}

package session70;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropTesting4 {

	public static void main(String[] args) throws InterruptedException
	{


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		WebElement drop = driver.findElement(By.id("searchDropdownBox"));
		
		List<WebElement> allItems = drop.findElements(By.tagName("option"));
		
		System.out.println("No of Links "+allItems.size());
		
		for(int i=0;i<=allItems.size()-1;i++)
		{
			//System.out.println(allItems.get(i));
		WebElement items =	allItems.get(i);
		
		System.out.println(items.getText());
		
		}
		
		driver.quit();
	}

}

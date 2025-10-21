package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownTestingAmazon {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		WebElement drop= driver.findElement(By.id("searchDropdownBox"));
		
		List<WebElement> allLinks =driver.findElements(By.tagName("option"));
		
		System.out.println(allLinks.size());
		for(int i=0;i<allLinks.size();i++)
		{
			WebElement links=allLinks.get(i);
			System.out.println(links.getText());
		}
		driver.quit();
		
	}

}

package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckingLinksAreClickAble {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void chceckingLinks()
	{
	WebElement drop=driver.findElement(By.xpath("//div[contains(text(),'Make Money with Us')]/parent::div"));
	List<WebElement> allItems=drop.findElements(By.tagName("a"));
	System.out.println(allItems.size());
	
	for(int i=0;i<allItems.size();i++)
	{
		WebElement items= allItems.get(i);
		System.out.println(items.getText());
		items.click();
		System.out.println(driver.getTitle());
		driver.navigate().back();
		drop= driver.findElement(By.xpath("//div[contains(text(),'Make Money with Us')]/parent::div"));
		allItems=drop.findElements(By.tagName("a"));
	}
	
	
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}

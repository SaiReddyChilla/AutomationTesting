package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PrintingAllLinksInOneModule {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();	
	}
	
	@Test
	public void printingAmzonAllLinks()
	{
		//driver.findElement(By.xpath("//button[text()='Continue shopping']"));
	WebElement allItems=driver.findElement(By.xpath("//div[contains(text(),'Make Money with Us')]/parent::div"));
	List<WebElement> items=allItems.findElements(By.tagName("a"));
	System.out.println(items.size());
	
	for(int i=0;i<items.size();i++)
	{
		WebElement links=items.get(i);
		System.out.println(links.getText());
		//System.out.println(links.getAttribute("href"));
	}
	
	
	}
	
	
	
	@AfterMethod
	public void tearDown()
	{
		//driver.quit();
	}
	
}

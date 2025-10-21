package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class DropDownTestingTextValue {

	WebDriver driver;
	
	@BeforeMethod
	
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?ref_=nav_ya_signin&");
		driver.manage().window().maximize();
	}
	
//	@Test
//	public void dropDownTextValue()
//	{
//		try
//		{
//			driver.findElement(By.xpath("//button[contains(text(),'Continue shopping')]/parent::span")).click();
//		}
//		catch(Exception e)
//		{
//			System.out.println("No such element");
//		}
//		
//		
////		WebElement drop=driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
////		List<WebElement> allLinks = drop.findElements(By.tagName("option"));
////		
//////		for(WebElement element:allLinks)
//////		{
//////			System.out.println(element.getText());
//////		}
////		
////		for(int i=1;i<allLinks.size();i++)
////		{
////			WebElement element = allLinks.get(i);
////			System.out.println(element.getText());
////		}
////		
//		
//		WebElement element = driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
//		Select dropDown = new Select(element);
//		List<WebElement> alldropDownItems = dropDown.getOptions();
//		
//		for(WebElement dropdownItems:alldropDownItems)
//		{
//			System.out.println(dropdownItems.getText());
//		}
//		
//	}
	
	
	@Test
	
	public void dropDownTesting()
	{
		driver.navigate().to("https://adactinhotelapp.com/");
		driver.findElement(By.id("username")).sendKeys("deepaSri123");
		driver.findElement(By.id("password")).sendKeys("Sai@2021chilla");
		driver.findElement(By.id("login")).click();
		
		WebElement drop = driver.findElement(By.xpath("//select[@id='location']"));
		Select dropDown = new Select(drop);
		List<WebElement> allDropDownItems = dropDown.getOptions();
		
		for(int i=1;i<allDropDownItems.size();i++)
		{
			WebElement dropDownItem= allDropDownItems.get(i);
			
			System.out.println(dropDownItem.getText());
		}
		
		drop =driver.findElement(By.xpath("//select[@id='hotels']"));
		Select dropdown = new Select(drop);
		
		allDropDownItems =dropdown.getOptions();
		for(WebElement items:allDropDownItems)
		{
			System.out.println(items.getText());
		}
		
		
	}
	
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	
}

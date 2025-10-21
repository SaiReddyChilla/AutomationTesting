package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class WebDriverMethodPrac {

	WebDriver driver;
	
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}
	
	
//	@Test
//	public void webDriverMethodTest() throws InterruptedException
//	{
//		driver.findElement(By.xpath("//input[@id='login']")).click();
//		System.out.println(driver.findElement(By.id("username_span")).getText());
//		System.out.println(driver.findElement(By.name("password")).getAttribute("id"));
//		System.out.println(driver.findElement(By.name("password")).getCssValue("color"));
//		System.out.println(driver.findElement(By.name("password")).getCssValue("font-size"));
//		driver.navigate().refresh();
//		driver.findElement(By.id("username")).sendKeys("deepaSri123");
//		driver.findElement(By.id("password")).sendKeys("Sai@2021chilla");
//		driver.findElement(By.xpath("//input[@id='login']")).click();
//		driver.findElement(By.xpath("//input[@class='date_pick']")).clear();
//		driver.findElement(By.xpath("//input[@class='date_pick']")).sendKeys("06/10/2006");
//		
//		driver.navigate().back();
//		
//		System.out.println(driver.findElement(By.id("username")).getLocation().getX());
//		System.out.println(driver.findElement(By.id("username")).getLocation().getY());
//		System.out.println(driver.findElement(By.id("username")).getSize().getHeight());
//		System.out.println(driver.findElement(By.id("username")).getSize().getWidth() );
//		
//		
//		System.out.println(driver.findElement(By.id("password")).getRect().getX());
//		System.out.println(driver.findElement(By.id("password")).getRect().getY());
//		System.out.println(driver.findElement(By.id("password")).getRect().getHeight());
//		System.out.println(driver.findElement(By.id("password")).getRect().getWidth());
//		
//		Thread.sleep(3000);
//		
//	}
	
//	@Test
//	public void clickallLinks()
//	{
//		driver.navigate().to("https://www.amazon.in/?ref_=nav_ya_signin&");
//		
//		try
//		{
//		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
//		}
//		catch(Exception e)
//		{
//			System.out.println("Element intercepted");
//		}
//		
//		
//		
//	WebElement block= driver.findElement(By.xpath("//div[text()='Make Money with Us']/parent::div"));
//		List<WebElement> allLinks=block.findElements(By.tagName("a"));
//	System.out.println(allLinks.size());
//		
//	for(int i=0;i<allLinks.size();i++)
//	{
//		WebElement links= allLinks.get(i);
//		System.out.println(links.getText());
//		links.click();
//		driver.navigate().back();
//		block=driver.findElement(By.xpath("//div[text()='Make Money with Us']/parent::div"));
//		allLinks=block.findElements(By.tagName("a"));
//	}
//	
//	
//	}
	
//	@Test
//	
//	public void dropDownTesting() throws InterruptedException
//	{
//		driver.navigate().to("https://www.amazon.in/?ref_=nav_ya_signin&");
//		
//		try
//		{
//			driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
//		}
//		catch(Exception e)
//		{
//		System.out.println("Element is not clickable");	
//		}
//		
//		driver.findElement(By.xpath("//select[@class=\"nav-search-dropdown searchSelect nav-progressive-attrubute nav-progressive-search-dropdown\"]")).sendKeys("books");
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Harray Potters");
//		driver.findElement(By.id("nav-search-submit-button")).click();
//		
//		Thread.sleep(3000);
//	}
	
	
	
	@Test
	
	public void dropDownTestingUsingSelect()
	{
		driver.navigate().to("https://www.amazon.in/?ref_=nav_ya_signin&");
		
		try
		{
			driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		}
		catch(Exception e)
		{
		System.out.println("Element is not clickable");	
		}

//		WebElement drop= driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
//		Select s1= new Select(drop);
//		s1.selectByIndex(12);
		
//		WebElement drop= driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
//		Select s1 = new Select(drop);
//		
//		s1.selectByVisibleText("Books");
		
		
		
		new Select(driver.findElement(By.xpath("//select[@id='searchDropdownBox']"))).selectByValue("search-alias=stripbooks");
		
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("HarrayPotters");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		
	}
	
	@AfterMethod 
	public void teardown()
	{
		driver.close();
		driver.quit();
	}
	
}

package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckButtonsTest {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms09.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	public void checkBoxtest()
	{
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
	
	}
	@Test
	public void checkBoxtest2() throws InterruptedException
	{
		List<WebElement> allCheckBoxs=driver.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
		
		for(int i=0;i<allCheckBoxs.size();i++)
		{
			if(!allCheckBoxs.get(i).isSelected())
			{
				allCheckBoxs.get(i).click();
				Thread.sleep(3000);
			}
		}
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		
		
	}
	@Test
	public void checkBoxtest3() throws InterruptedException
	{
	List<WebElement> allCheckBoxs=driver.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
		
	for(int i=0;i<allCheckBoxs.size();i++)
	{
		if(allCheckBoxs.get(i).isSelected()) 
		{
			allCheckBoxs.get(i).click();
		Thread.sleep(3000);	
		}
	}
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
	Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
	
	
	}
	
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
		
	}
	
}

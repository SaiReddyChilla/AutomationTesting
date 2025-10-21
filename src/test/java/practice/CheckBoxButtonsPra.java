package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckBoxButtonsPra {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms09.htm");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void checkBoxtest()
	{
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
	}
	
	
	@Test
	public void checkBoxtest2() throws InterruptedException
	{
		List<WebElement> allCheckBox=driver.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
		JavascriptExecutor js= ((JavascriptExecutor)driver);
		for(int i=0;i<allCheckBox.size();i++)
		{
			if(!allCheckBox.get(i).isSelected()) 
			{
				//allCheckBox.get(i).click();
				js.executeScript("arguments[0].click();", allCheckBox.get(i));
				Thread.sleep(3000);
			}
		}
		
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
	
	}
	
	@Test
	
	public void checkBoxtest3() throws InterruptedException
	{
		List<WebElement> allCheckBox=driver.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
		JavascriptExecutor js= ((JavascriptExecutor)driver);
		for(int i=0;i<allCheckBox.size();i++)
		{
			if(allCheckBox.get(i).isSelected())
			{
				js.executeScript("arguments[0].click();",allCheckBox.get(i));
				Thread.sleep(3000);
			}
		}
		
		
	}
	
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	
	
}

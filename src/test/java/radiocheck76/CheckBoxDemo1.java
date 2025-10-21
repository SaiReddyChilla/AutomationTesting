  package radiocheck76;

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

public class CheckBoxDemo1 {
	
  WebDriver driver;
	  
	  @BeforeMethod public void setup() { driver = new ChromeDriver();
	  driver.get("https://echoecho.com/htmlforms10.htm");
	  driver.manage().window().maximize(); }
	  
	  
	  
	  @Test public void checkBoxTest()
	  {
	  
	  Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).
	  isSelected());
	  Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).
	  isSelected());
	  Assert.assertFalse(driver.findElement(By.xpath("//input[@Value='Cheese']")).
	  isSelected());
	  
	  
	  }
	  @Test public void checkBoxTest2() throws InterruptedException
	  {
	  
		  
//		 List<WebElement> allChecks = driver.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
//		  
//		 JavascriptExecutor js = ((JavascriptExecutor)driver);
//		 
//		 
//		 for(int i=0;i<allChecks.size();i++)
//		 {
//			 if(!allChecks.get(i).isSelected())
//			 {
//				 js.executeScript("arguments[0].click();",allChecks.get(i));
//				 Thread.sleep(3000);
//			 }
//		 }
		 List<WebElement> allChecks=driver.findElements(By.xpath("//td[@class='table5']/child::input[@type='checkbox']"));
			
			JavascriptExecutor js=((JavascriptExecutor)driver);
			
			for(int i=0;i<allChecks.size();i++)
			{
				if(!allChecks.get(i).isSelected())
				{
					//allChecks.get(i).click();
					js.executeScript("arguments[0].click();",allChecks.get(i));
					Thread.sleep(3000);
				}
			}
			
			Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
			Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
			Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
			
	  }
		 
//	//Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
//	  Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).isSelected());
//	  Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).isSelected());
//	  Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Cheese']")).isSelected());
	  
	  
	  //}
//	  @Test public void checkBoxTest3()
//	  {
//	  
//		  
//		  
//		  
//	  Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).
//	  isSelected());
//	  Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).
//	  isSelected());
//	  Assert.assertFalse(driver.findElement(By.xpath("//input[@Value='Cheese']")).
//	  isSelected());
//	  
//	  
//	  }
//	  
	 
	  
	  @AfterMethod public void tearDown() 
	  {
		  driver.quit();
	  

	  }
}

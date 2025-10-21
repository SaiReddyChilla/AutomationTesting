package radiocheck76;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RadioButtonDemo1 {

	
	  WebDriver driver;
	  
	  @BeforeMethod public void setup() { driver = new ChromeDriver();
	  driver.get("https://echoecho.com/htmlforms10.htm");
	  driver.manage().window().maximize(); }
	  
	  
	  
	  @Test public void radioButton()
	  {
	  
	  Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Milk']")).
	  isSelected());
	  Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Butter']")).
	  isSelected());
	  Assert.assertFalse(driver.findElement(By.xpath("//input[@Value='Cheese']")).
	  isSelected());
	  
	  
	  }
	  
	  @Test public void radioButtonTest2() throws InterruptedException 
	  {
		  
	  driver.findElement(By.xpath("//input[@value='Milk']")).click();
	  
	  Assert.assertTrue(driver.findElement(By.xpath("//input[@value='Milk']")).
	  isSelected());
	  Assert.assertFalse(driver.findElement(By.xpath("//input[@value='Butter']")).
	  isSelected());
	  Assert.assertFalse(driver.findElement(By.xpath("//input[@Value='Cheese']")).
	  isSelected());
	  
	  }
	  
	  
	  @AfterMethod public void tearDown() 
	  {
		  driver.quit();
	  
	  }
	
}

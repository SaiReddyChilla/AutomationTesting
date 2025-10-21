package dragAndDrop73;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RightClick {

		WebDriver driver;

////span[text()='right click me']
		
		@BeforeMethod
		public void setup()
		{
			driver = new ChromeDriver();
			driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
			driver.manage().window().maximize();
		}
		
		@Test
		
		public void rightClickTest()
		{
			Actions action= new Actions(driver);
			
			action.contextClick(driver.findElement(By.xpath("//span[text()='right click me']")))
			
			.pause(3000)
			.build()
			.perform();
			
			driver.findElement(By.xpath("//span[text()='Paste']")).click();
			
		}
		
		
		
		
		
		@AfterMethod
		public void teardown()
		{
			driver.quit();
		}
		
	

}

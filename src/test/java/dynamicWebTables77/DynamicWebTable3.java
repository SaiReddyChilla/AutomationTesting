package dynamicWebTables77;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DynamicWebTable3 {
	
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void webTablesTest()
	{
		WebElement table = driver.findElement(By.xpath("//table[@class=\"zebra fw tb-theme\"]/child::tbody"));
	
		List<WebElement> allrows=table.findElements(By.tagName("tr"));
	
		for(WebElement rows:allrows)
		{
			List<WebElement>allClmns=rows.findElements(By.tagName("td-"));
			for(WebElement clmns:allClmns)
			{
				System.out.print(clmns.getText()+"/t");
			}
			System.out.println();
		}
		
	}
	
	
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	

}

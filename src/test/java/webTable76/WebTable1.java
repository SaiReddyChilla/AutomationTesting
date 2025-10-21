package webTable76;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebTable1 {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void WebTableTest()
	{
		//Absolute xpath:
				// /html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[1]/td[1]/a
				// /html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[2]/td[1]/a
				//						""
				//						""
				//						""
				///html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[36]/td[1]/a
		
		//Relative Xpath:
				// 		//table/tbody/tr[1]/td[1]/a
				// 		//table/tbody/tr[2]/td[1]/a
				//						""
				//						""
				//						""
				// 		//table/tbody/tr[36]/td[1]/a
				
		
		String part1="//table/tbody/tr[";
		String part2="]/td[1]";
		
		for(int i=1;i<=36;i++)
		{
			System.out.println(driver.findElement(By.xpath(part1+i+part2)).getText());
		}
		

	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
}

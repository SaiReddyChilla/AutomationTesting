package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebTable1pra {

	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void webtableTest()
	{
	//  /html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[1]/td[1]/a 		//table/tbody/tr[1]/td[2]/a 	//table/tbody/tr[1]/td[8]
	// 
	//							''
	//							''
	// /html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[36]/td[1]/a
		
		
		String part1="//html/body/div[5]/section[1]/div/section/div[1]/div/table/tbody/tr[";
		String part2="]/td[";
		String part3="]";
		
		for(int i=1;i<36;i++)
		{
			for(int j=1;j<8;j++)
			{
				System.out.print(driver.findElement(By.xpath(part1+" "+i+" "+part2+" "+j+" "+part3)).getText());

			}
		}
		
			
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
}

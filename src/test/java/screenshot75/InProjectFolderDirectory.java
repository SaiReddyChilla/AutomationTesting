package screenshot75;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InProjectFolderDirectory {

	
	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}
	
	
	@Test
	public void screenshotTestInProjectFolder()
	{
		System.out.println(System.getProperty("user.dir"));
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
}

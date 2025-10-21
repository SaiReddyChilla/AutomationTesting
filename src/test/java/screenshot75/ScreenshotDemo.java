package screenshot75;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScreenshotDemo {
	
	WebDriver driver;

	@BeforeMethod
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void screenShotTest() throws IOException
	{
		File srcfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(srcfile, new File("D:\\SeleniumWS\\AutomationTesting\\Screenshot\\adactin1.png"));
		
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}

}

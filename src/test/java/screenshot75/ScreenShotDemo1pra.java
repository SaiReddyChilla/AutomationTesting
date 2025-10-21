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

public class ScreenShotDemo1pra {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screenshotApp() throws IOException
	{
//		File filesrc=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		
//		FileUtils.copyFile(filesrc, new File("D:\\Download\\DownloadsFILES\\adactiHotelAppScreenshot.png"));
	
//	File srcfile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//	FileUtils.copyFile(srcfile, new File("D:\\Download\\DownloadsFILES\\adactinHotelAppScreenshot.png"));
	
		
	//	System.out.println(System.getProperty("user.dir"));
		
		
//		File srcFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		
//		FileUtils.copyFile(srcFile, new File(System.getProperty("user.dir")+"\\adactionHotel.png"));
		
		
		
		
		
		
		
		
		
		
//	File src =	((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		
//	FileUtils.copyFile(src, new File("D:\\SeleniumWS\\amazon.png"));
//		
		
		
		
		
		
		
		
		
		
		
		
	File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);	
		
		FileUtils.copyFile(srcFile,new File(System.getProperty("user.dir")+"\\filpkart.png"));
		
		
		
		
		
		
	}
	
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	
	
}

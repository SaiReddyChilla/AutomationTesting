package fileHandling78;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreatingFilesInFolder3 {

	public static void main(String[] args) throws IOException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/shop/men");
		driver.manage().window().maximize();
		
		
		String projectFolder= System.getProperty("user.dir");
		
		System.out.println(projectFolder);
		
		File screenshotFolder = new File(projectFolder+"\\Screenshot");
		System.out.println(screenshotFolder.mkdir());
		
		String pattern = "yyyy-MM-dd HH-mm-ss";
		
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
		
		String date = simpleDateFormat.format(new Date());
		date = date.replace(":", "-");
		System.out.println(date);
		
		
		File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(srcFile, new File(screenshotFolder+"\\"+date+".png"));
		
		
		driver.quit();
		
	}
	
	
	
}

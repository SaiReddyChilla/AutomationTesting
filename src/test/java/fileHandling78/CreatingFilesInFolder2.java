package fileHandling78;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class CreatingFilesInFolder2 {

	
	public static void main(String[] args) throws IOException
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.myntra.com/shop/men");
		
		String projectFolder = System.getProperty("user.dir");
		
		System.out.println(projectFolder);
		
		File picturesFolder = new File(projectFolder+"\\Screenshot");
		System.out.println(picturesFolder.mkdir());
		
		File ss = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(ss,new File(picturesFolder+"\\myntraScreenshot3.png"));
		
		
		driver.quit();
	}
	
	
}

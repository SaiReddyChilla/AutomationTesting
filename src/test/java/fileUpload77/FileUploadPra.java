package fileUpload77;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPra {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
//		driver.findElement(By.xpath("//input[@id='filesToUpload']")).click();
//		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("D:\\PavanSelenium\\Xpath writing Techniques (1).png");
		
		driver.findElement(By.xpath("//a[text()='Multiple File Upload Input']")).click();
		
		
		Thread.sleep(3000);
	}
	
	
}

package fileUpload77;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FileUploadDemo1 {

	WebDriver driver;
	
	@BeforeMethod 
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://imgur.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
		
	@Test
	public void fileUploadTest() throws AWTException, InterruptedException
	{
		driver.findElement(By.xpath("//span[text()='New post']/preceding-sibling::img")).click();
		driver.findElement(By.xpath("//label[@class='PopUpActions-filePicker']/child::img")).click();
		
		String filepath= "C:\\Users\\Chilla Sai\\OneDrive\\Pictures";
		
		StringSelection selection = new StringSelection(filepath);
		
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		
		clipboard.setContents(selection,null);
		
		Robot rb = new Robot();
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_A);
		
		rb.keyRelease(KeyEvent.VK_A);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		
		Thread.sleep(3000);
		
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(3000);
	}
	
	
	@AfterMethod
	public void teardown()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.quit();
	}
}

package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://selenium-prd.firebaseapp.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='email_field']")).sendKeys("admin123@gmail.com");
		driver.findElement(By.xpath("//input[@id='password_field']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()='Login to Account']")).click();
		
		
		Actions action= new Actions(driver);
		
		action.moveToElement(driver.findElement(By.xpath(" //button[contains(text(),'Intractions')]"))).
		doubleClick(driver.findElement(By.xpath("//a[text()='Double Click']"))).perform();
		
		Thread.sleep(3000);
		
		driver.quit();
			
	}

}

package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2Adactin {

	public static void main(String[] args) throws InterruptedException
	{
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Forgot Password?")).click();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.findElement(By.className("login_title")).isDisplayed());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("New User Register Here")).click();

		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.findElement(By.className("login_title")).isDisplayed());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
	//	driver.findElement(By.linkText("Go to Build 2 ")).click();
		
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}

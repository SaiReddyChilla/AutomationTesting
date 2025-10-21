package session55;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods3Prac 
{

	public static void main(String[] args)throws InterruptedException
	{
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		System.out.println(driver.findElement(By.id("username")).getLocation().getX());
		System.out.println(driver.findElement(By.id("username")).getLocation().getY());
		System.out.println(driver.findElement(By.id("password")).getLocation().getX());
		System.out.println(driver.findElement(By.id("password")).getLocation().getY());
		
		System.out.println(driver.findElement(By.id("username")).getRect().getHeight());
		System.out.println(driver.findElement(By.id("username")).getRect().getWidth());
		System.out.println(driver.findElement(By.id("password")).getRect().getHeight());
		System.out.println(driver.findElement(By.id("password")).getRect().getWidth());
		
		
		System.out.println(driver.findElement(By.id("password")).getSize().getHeight());
		System.out.println(driver.findElement(By.id("password")).getSize().getWidth());
		
		
		
		
		
		
		
		
	}

}

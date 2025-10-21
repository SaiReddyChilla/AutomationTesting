package session54;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethod1Practise {

	public static void main(String[] args) throws InterruptedException 
	{

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("username")).sendKeys("reyaz0806");
		driver.findElement(By.name("password")).sendKeys("reyaz123");
		driver.findElement(By.id("login")).click();
		
		driver.findElement(By.className("date_pick")).clear();
		driver.findElement(By.className("date_pick")).sendKeys("28/09/2025");
		Thread.sleep(3000);
		driver.quit();
	}

}

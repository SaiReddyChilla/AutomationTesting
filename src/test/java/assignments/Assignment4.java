package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment4 {

	public static void main(String[] args) throws InterruptedException
	{
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.name("firstname")).sendKeys("Sai");
		
		driver.findElement(By.name("lastname")).sendKeys("reddy");
		
		driver.findElement(By.name("reg_email__")).sendKeys("910032826");
		
		driver.findElement(By.name("reg_passwd__")).sendKeys("Saidj@8429");
		
		driver.findElement(By.name("websubmit")).click();
		
		driver.findElement(By.id("day")).sendKeys("28");
		
		driver.findElement(By.id("month")).sendKeys("09");
		
		driver.findElement(By.id("year")).sendKeys("1999");
		
		
		
		Thread.sleep(3000);
		
		driver.quit();
	}

}

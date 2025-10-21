package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.openqa.selenium.Alert;

public class Assignment10 {

	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
	}

	@Test
	public void alertsTest() throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='uid']")).sendKeys("mngr627304");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("ygyzAtu");
		driver.findElement(By.xpath("//input[@name='btnLogin']")).click();

		driver.findElement(By.xpath("//a[text()='Delete Customer']")).click();
		driver.findElement(By.xpath("//input[@name='cusid']")).sendKeys("1295803");
		driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();

		Alert alert = driver.switchTo().alert();

		Assert.assertEquals(alert.getText(), "Do you really want to delete this Customer?");
		alert.accept();

		Thread.sleep(3000);

		Assert.assertEquals(alert.getText(), "Customer does not exist!!");
		alert.accept();

	}

	
	  @AfterMethod 
	  public void tearDown() 
	  {
		  driver.quit();
		  
	}
	 

}

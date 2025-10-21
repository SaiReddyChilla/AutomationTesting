package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidateAdactinHotelLogin {

	
	WebDriver driver ;
	
	
	@BeforeMethod
	public void setup() {

	driver= new ChromeDriver();
	driver.get("https://adactinhotelapp.com/");
	driver.manage().window().maximize();
	
	}
	
	
	@Test(priority=1)
	public void validCredentails()
	{
		driver.findElement(By.id("username")).sendKeys("reyaz0806");
		driver.findElement(By.id("password")).sendKeys("reyaz123");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
	}
	
	
	@Test(priority=2)
	public void validUserNameAndInValidPassword()
	{
		driver.findElement(By.id("username")).sendKeys("reyaz0806");
		driver.findElement(By.id("password")).sendKeys("jhdjk294");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
	}
	
	@Test(priority=3)
	public void invalidUserNameAndValidPassword()
	{
		driver.findElement(By.id("username")).sendKeys("sdjw0394");
		driver.findElement(By.id("password")).sendKeys("reyaz123");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(driver.getTitle(),"Adactin.com - Search Hotel");
		
	}
	
	@Test(priority=4)
	public void validCredentialsAndEmptyPassword()
	{
		System.out.println("4");
		WebElement element=driver.findElement(By.xpath("//span[text()='Enter Password']"));
		driver.findElement(By.id("username")).sendKeys("reyaz0806");
		driver.findElement(By.id("password")).sendKeys("");
		driver.findElement(By.id("login")).click();
		Assert.assertEquals(element.getText(), "Enter Password");
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.quit();
	}
	 
	
	
}

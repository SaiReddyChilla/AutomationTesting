package testNG71;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidateLogin {
	
	WebDriver driver;

	@BeforeMethod
	public void setup()
	{
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://adactinhotelapp.com/");
	}
	
	
//	@Test
//	public void validateLoginUsingValidCredentials()
//	{
//		driver.findElement(By.id("username")).sendKeys("reyaz0806");
//		driver.findElement(By.id("password")).sendKeys("reyaz123");
//		driver.findElement(By.id("login")).click();
//		
//		Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
//		System.out.println("8");
//		
//	}
	
	
   @Test(priority=1)
	public void validateLoginUsingValidCredentials() throws InterruptedException
	{
		driver.findElement(By.id("username")).sendKeys("DeepaSri123");
		driver.findElement(By.id("password")).sendKeys("Sai@2021");
		driver.findElement(By.id("login")).click();
		Thread.sleep(3000);	
		Assert.assertEquals(driver.getTitle(), "Adactin.com - Search Hotel");
		System.out.println("1");
	}
	
	
	
	
//	@Test(priority=2)
//	public void validateLoginUsingInvalidUserNameAndValidPassword()
//	{
//		driver.findElement(By.id("username")).sendKeys("rusidsl");
//		driver.findElement(By.id("password")).sendKeys("reyaz123");
//		driver.findElement(By.id("login")).click();
//		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
//		System.out.println("2");
//	}
//	
//	
//	
//	@Test(priority=3)
//	public void validLoginUsingValidUserNameAndInvalidPassword()
//	{
//		driver.findElement(By.id("username")).sendKeys("reyaz0806");
//		driver.findElement(By.id("password")).sendKeys("jdsnjdfs");
//		driver.findElement(By.id("login")).click();
//		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
//		System.out.println("3");
//		
//	}
//	
//	
//	
//	
//	@Test(priority=4)
//	public void validLoginUsingInvalidUserNameAndInvalidPassword()
//	{
//		driver.findElement(By.id("username")).sendKeys("reyaz");
//		driver.findElement(By.id("password")).sendKeys("reya");
//		driver.findElement(By.id("login")).click();
//		
//		Assert.assertEquals(driver.getTitle(),"Adactin.com - Hotel Reservation System");
//		System.out.println("4");
//	}
//	
//	
//	
//	
//	@Test(priority=5)
//	public void validLoginUsingEmptyUserNameAndValidPassword()
//	{
//		driver.findElement(By.id("username")).sendKeys("");
//		driver.findElement(By.id("password")).sendKeys("reya123");
//		driver.findElement(By.id("login")).click();
//		
//		Assert.assertEquals(driver.getTitle(), "Adactin.com - Hotel Reservation System");
//		System.out.println("5");
//	}
//	
//	
//	
//	@Test (priority=6)
//	public void validLoginUsingValidUserNameAndEmptyPassword()
//	{
//		driver.findElement(By.id("username")).sendKeys("reyaz0806");
//		driver.findElement(By.id("password")).sendKeys("");
//		driver.findElement(By.id("login")).click();
//		
//		Assert.assertEquals(driver.getTitle(),"Adactin.com - Hotel Reservation System");
//		System.out.println("6");
//	}
//	
//	
//	
//	@Test(priority=7)
//	public void validLoginUsingEmptyUserNameAndUserPassword()
//	{
//		driver.findElement(By.id("username")).sendKeys("");
//		driver.findElement(By.id("password")).sendKeys("");
//		driver.findElement(By.id("login")).click();
//		Assert.assertEquals(driver.getTitle(),"Adactin.com - Hotel Reservation System");
//		System.out.println("7");
//	}
//	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}

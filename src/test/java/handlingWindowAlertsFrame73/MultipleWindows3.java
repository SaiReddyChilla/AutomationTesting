package handlingWindowAlertsFrame73;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MultipleWindows3 {

	WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		
	}
	
	
	@Test

//	public void handlingAllWindows()
//	{
//		Set<String> allWindows= driver.getWindowHandles();
//		
//	    Iterator<String> it =allWindows.iterator();
//	    
//	    while(it.hasNext())
//	    {
//	    	driver.switchTo().window(it.next());
//	    	
//	    	if(driver.getTitle().equals("Not Found"))
//	    	{
//	    		break;
//	    	}
//	    }
//	}
	
	
	public void handlingWindows()
	{
		
		String homeWindowId=driver.getWindowHandle();
		
		driver.findElement(By.xpath("//img[contains(@src,'google-play')]")).click();
		
		Set<String> allWindows= driver.getWindowHandles();
		
	    Iterator<String> it =allWindows.iterator();
	    
	    while(it.hasNext())
	    {
	    	driver.switchTo().window(it.next());
	    	
	    	if(driver.getTitle().equals("Not Found"))
	    	{
	    		break;
	    	}
	    }
	    
	    
	    
		   driver.findElement(By.xpath("//input[@name='q']")).sendKeys("selenium");
		   driver.findElement(By.xpath("//input[@value='Search']")).click();
		   
		   
		   		allWindows= driver.getWindowHandles();
		  
				it=allWindows.iterator();
		 
		 while(it.hasNext())
		 {
			 driver.switchTo().window(it.next());
			 
			 if(driver.getTitle().equals("selenium - Android Apps on Google Play"))
			 {
				 break;
			 }
		 }
		  
		 driver.switchTo().window(homeWindowId);
		 
		 driver.findElement(By.xpath("//img[contains(@src,'ios-button')]"));
		 
		 Set<String> aLLWindows=driver.getWindowHandles();
		 Iterator<String> its= aLLWindows.iterator();
		 
		 while(its.hasNext())
		 {
			 driver.switchTo().window(its.next());
			 
			 if(driver.getTitle().equals("TestFlight - Apple"))
			 {
				 break;
			 }
		 }
		 driver.findElement(By.xpath("//a[contains(text(),'Terms of Service')]"));
		 
		 Set<String> alLWindows=driver.getWindowHandles();
		   Iterator<String> iTS=alLWindows.iterator();
		   while(iTS.hasNext())
		   {
			   driver.switchTo().window(iTS.next());
			   
			   if(driver.getTitle().equals("Legal - Apple Media Services - Apple"))
			   {
				   break;
			   }
		   }
		//   driver.findElement(By.xpath("//a[contains(text(),'Choose your country/region')]")).click();
		  driver.findElement(By.xpath("//a[text()='Choose your country/region']")).click();
		 
		   
		   
		   
		allWindows=driver.getWindowHandles();
		it=allWindows.iterator();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("Legal - Apple Media Services - Apple"))
			{
				break;
			}
		}
		
		Actions action= new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//*[@id=\"globalnav-list\"]/li[2]/div/div/div[4]/ul/li[1]/a/span[1]")))
		.click(driver.findElement(By.xpath("//a[contains(text(),'iPhone Accessories')]"))).perform();
		
	}
	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
}

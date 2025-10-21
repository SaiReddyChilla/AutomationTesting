package session56;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownTesting2 {

	public static void main(String[] args) throws InterruptedException
	{


		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/?ref_=nav_ya_signin&");
		
		//2) using Select class
		
//		WebElement drop = driver.findElement(By.id("searchDropdownBox"));
//		
//		Select s1 = new Select(drop);
//		
//		s1.selectByIndex(12);
		
			//1.	selectByIndex(int)  
		
	//	new Select(driver.findElement(By.id("searchDropdownBox"))).selectByIndex(11);
		
			//select by value
		
	//	new Select(driver.findElement(By.id("searchDropdownBox"))).selectByValue("search-alias=stripbooks");
		
		new Select(driver.findElement(By.id("searchDropdownBox"))).selectByVisibleText("Books");
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Harry poter");
		
		driver.findElement(By.id("nav-search-submit-button")).click(); 
		
		System.out.println(driver.getTitle());
		
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}

package session56;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownTesting1 {

	public static void main(String[] args) throws InterruptedException
	{


		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/?ref_=nav_ya_signin&");
		
		System.out.println(driver.findElement(By.id("searchDropdownBox")).getText());
		driver.findElement(By.id("searchDropdownBox")).sendKeys("books");
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Harry Potters");
		
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		System.out.println(driver.getTitle());
		
		Thread.sleep(3000);
		
		driver.quit();
		

		
	
		
	}

}

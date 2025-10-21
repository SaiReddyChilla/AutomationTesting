package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AmazonDropdown {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
	//	driver.findElement(By.id("searchDropdownBox")).sendKeys("books");
		
//		new Select(driver.findElement(By.id("searchDropdownBox"))).selectByIndex(11);
		
		new Select(driver.findElement(By.id("searchDropdownBox"))).selectByVisibleText("Books");
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Harry potters");
		driver.findElement(By.id("nav-search-submit-button")).click();
		
	}

}

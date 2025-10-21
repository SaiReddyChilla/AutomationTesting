package day21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
	
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		
		driver.findElement(By.name("search")).sendKeys("Macbook");
		
		

	}

}

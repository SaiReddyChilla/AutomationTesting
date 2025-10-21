package session69;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksTesting5 {

	public static void main(String[] args) {


//		To get the data of particular webPage
		
//		WebDriver driver = new ChromeDriver();
//		
//		driver.get("https://www.myntra.com/");
//		
//		driver.manage().window().maximize();
//		
//		List<WebElement> block = driver.findElements(By.xpath("//*[@id=\"web-footerMount\"]/div/footer/div/div[1]/div[1]"));
//		
//		System.out.println(block.size());
//		
//		for(int i=0;i<block.size();i++)
//		{
//			WebElement links = block.get(i);
//			
//			System.out.println(links.getAttribute("href"));
//			System.out.println(links.getText());
//		}
//		
//		driver.quit();
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.myntra.com/");
		
		driver.manage().window().maximize();
		
		WebElement block = driver.findElement(By.xpath("//*[@id=\"web-footerMount\"]/div/footer/div/div[1]/div[1]"));
		
		List<WebElement> allLinks = block.findElements(By.tagName("a"));
		
		System.out.println(allLinks.size());
		
		for(int i=0;i<allLinks.size();i++)
		{
			WebElement links = allLinks.get(i);
			
			System.out.println(links.getAttribute("href"));
			
			links.click();
			System.out.println(driver.getCurrentUrl());
			System.out.println(driver.getTitle());
			
			driver.navigate().back();
			
			block = driver.findElement(By.xpath("//*[@id=\"web-footerMount\"]/div/footer/div/div[1]/div[1]"));
			allLinks = block.findElements(By.tagName("a"));
			
		}
		
		driver.quit();
		
	}

}

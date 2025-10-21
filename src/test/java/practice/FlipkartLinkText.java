package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartLinkText {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		
		WebElement block= driver.findElement(By.xpath("//*[@id=\"web-footerMount\"]/div/footer/div/div[1]/div[1]"));
		
		List<WebElement> allLinks=block.findElements(By.tagName("a"));
		
		System.out.println(allLinks.size());
		
		for(int i=0;i<allLinks.size();i++)
		{
			WebElement links=allLinks.get(i);
			
			System.out.println(links.getAttribute("href"));
			System.out.println(links.getText());
			
			links.click();
			Thread.sleep(3000);
			System.out.println(driver.getCurrentUrl());
			System.out.println(driver.getTitle());
			
			driver.navigate().back();
			
			block =driver.findElement(By.xpath("//*[@id=\"web-footerMount\"]/div/footer/div/div[1]/div[1]"));
			allLinks=block.findElements(By.tagName("a"));
			
			
		}
		driver.quit();
	}

}

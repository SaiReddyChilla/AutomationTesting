package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTesting2Click {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/?ref_=nav_ya_signin&");
		driver.manage().window().maximize();
		
		WebElement block= driver.findElement(By.xpath("//div[@class='navFooterLinkCol navAccessibility'][3]"));
		
		List<WebElement> allLinks =driver.findElements(By.tagName("a"));
		System.out.println(allLinks.size());
		
		for(int i=0;i<=allLinks.size()-1;i++)
		{
			WebElement links= allLinks.get(i);
			System.out.println(links.getAttribute("href"));
			System.out.println(links.getText());
			
			links.click();
			System.out.println(driver.getCurrentUrl());
			System.out.println(driver.getTitle());
			driver.navigate().back();
		}
	}

}

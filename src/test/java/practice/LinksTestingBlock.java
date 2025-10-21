package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksTestingBlock {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		WebElement block= driver.findElement(By.xpath("//*[@id=\"navFooter\"]/div[1]/div/div[5]"));
		
		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
		
		System.out.println(allLinks.size());
		
		for(int i=0;i<allLinks.size();i++)
		{
			WebElement links=allLinks.get(i);
			
			links.click();
			
			driver.navigate().back();
			
			block= driver.findElement(By.xpath("//*[@id=\"navFooter\"]/div[1]/div/div[5]"));
			
			 allLinks=driver.findElements(By.tagName("a"));
		}
		driver.quit();
		
	}

}

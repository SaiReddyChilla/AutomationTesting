package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment3Amazon {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/?ref_=nav_ya_signin&");
		
		driver.manage().window().maximize();
		
		//driver.findElement(By.className("a-button-text")).click();
		
		driver.findElement(By.linkText("Sell on Amazon")).click();
		
		System.out.println(driver.getCurrentUrl()+"1");
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.findElement(By.linkText("Fresh")).isDisplayed());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("Sell under Amazon Accelerator")).click();
		
		System.out.println("2");
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		System.out.println(driver.findElement(By.linkText("MX Player")).isDisplayed());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("Protect and Build Your Brand")).click();
		
		System.out.println("3");
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("Amazon Global Selling")).click();
		System.out.println("4");
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("Supply to Amazon")).click();
		
		System.out.println("5");
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("Become an Affiliate")).click();
		
		System.out.println("6");

		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("Fulfilment by Amazon")).click();
		
		System.out.println("7");
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("Advertise Your Products")).click();
		
		System.out.println("8");
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.linkText("Amazon Pay on Merchants")).click();
		
		System.out.println("9");
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		System.out.println(driver.getTitle());
		
		System.out.println("10");
		
		driver.quit();
		
		
	}

}

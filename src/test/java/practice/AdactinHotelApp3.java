package practice;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AdactinHotelApp3 {

	
	@BeforeMethod(dependsOnGroups="smoke")
	
	public void setup()
	{
		System.out.println("Browser started");
		System.out.println("App lunched");
	}
	
	@AfterMethod(dependsOnGroups="smoke")
	public void teardown()
	{
		System.out.println("browser closed");
	}
	
	@Test(priority=2,groups="smoke")
	public void login()
	{
		System.out.println("2");
	Assert.assertTrue(false);

	System.out.println("login successfull");
		
	}
	
	@Test(priority=1,groups="smoke")
	public void registration()
	{
		System.out.println("1");
	 
		System.out.println("registration");
	}
	
	@Test(priority=3)
	public void forgotPassword()
	{
		System.out.println("3");

		System.out.println("forgotpassword successfull");
	}
	
	@Test(priority=4,dependsOnMethods="login")
	public void changepassword()
	{
		System.out.println("4");

		System.out.println("ChangePassword successfull");
	}
	
}

package practice;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class TestngFrameWorkPrac {

	@BeforeMethod(onlyForGroups="smoke")
	
	public void setup()
	{
		System.out.println("Browser started");
		System.out.println("AppLunched");
	}
	
	
	@Test(priority=2)
	
	public void validateLogin(String smoke)
	{
		Assert.assertTrue(false);
		System.out.println("Login Successfull");
		
	}
	
	
	@Test(priority=3)
	public void forgotPassword(String smoke)
	{
		System.out.println("Forgot Password Successfull");
		
	}
	
	@Test(priority=1)
	public void registration()
	{
		System.out.println("Registration successfull");
	}
	
	@Test (priority=4,dependsOnMethods ="validateLogin")
	public void changePassword()
	{
		System.out.println("Change Password Successfull");
	}
	
	@AfterMethod
	public void tearDown()
	{
		System.out.println("Browser closed");

	}
}

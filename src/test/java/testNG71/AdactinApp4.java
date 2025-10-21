package testNG71;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//login application
//Registration 
//forgot password




public class AdactinApp4 {

	
	@BeforeMethod(onlyForGroups ="Smoke")
	
	public void setup()
	{
		System.out.println("Browser Started");
		System.out.println("App Launched ");
	}
	
	@AfterMethod(onlyForGroups="Smoke")
	
	public void teardown()
	{
		System.out.println("Browser closed...");
	}
	
	@Test(priority =2,groups="Smoke")
	public void validLogin()
	{
		
		
		Assert.assertTrue(true);
		System.out.println("ValidLoginMethod ");
		
		System.out.println("Login successfull");
		System.out.println();
		
	}
	@Test(priority=1,groups="Smoke")
	public void registration()
	{
		System.out.println("RegistrationMethod ");
		System.out.println("Registration successfull");
		
	}
	
	@Test(priority =3)
	public void forgotPassword()
	{
		System.out.println("ForgotMethod ");
		System.out.println("Forgot password successfull");
		
	}
	@Test(priority =4,dependsOnMethods = "validLogin",groups="smoke")
	public void changePassword()
	{
		System.out.println("ChangeMethod ");
		System.out.println("change password successfull");
		
	}
	
}

package testNG71;

import org.testng.Assert;
import org.testng.annotations.Test;

//login application
//Registration 
//forgot password



public class AdactinApp2 {

	@Test(priority =2)
	public void validLogin()
	{
		System.out.println("Browser started");
		System.out.println("App Launched..");
		
		Assert.assertTrue(false);
		
		System.out.println("Login successfull");
		System.out.println("Browser closed");
		System.out.println();
		
	}
	
	@Test(priority=1)
	public void registration()
	{
		System.out.println("Browser Started");
		System.out.println("App Launched..");
		System.out.println("Registration successfull");
		System.out.println("Browser closed");
		System.out.println();
	}
	
	@Test(priority =3)
	public void forgotPassword()
	{
		System.out.println("Browser Started");
		System.out.println("App Launched..");
		System.out.println("Forgot password successfull");
		System.out.println("Browser closed");
		System.out.println();
	}
	
	
	@Test(priority =4,dependsOnMethods="validLogin")
	public void changePassword()
	{
		System.out.println("Browser Started");
		System.out.println("App Launched..");
		System.out.println("change password successfull");
		System.out.println("Browser closed");
		System.out.println();
	}
	
}

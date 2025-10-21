package testNG70;

import org.testng.annotations.Test;

//login application
//Registration 
//forgot password



public class AdactinApp {

	@Test
	public void validLogin()
	{
		System.out.println("Browser started");
		System.out.println("App Launched..");
		System.out.println("Login successfull");
		System.out.println("Browser closed");
		System.out.println();
		
	}
	@Test
	public void registration()
	{
		System.out.println("Browser Started");
		System.out.println("App Launched..");
		System.out.println("Registration successfull");
		System.out.println("Browser closed");
		System.out.println();
	}
	@Test
	public void forgotPassword()
	{
		System.out.println("Browser Started");
		System.out.println("App Launched..");
		System.out.println("Forgot password successfull");
		System.out.println("Browser closed");
		System.out.println();
	}
	
}

package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AdactinHotelApp2 {



		@Test(priority=2)
		public void login()
		{
			System.out.println("Browser start");
			System.out.println("App lunched");
			Assert.assertTrue(false);
			System.out.println("Login successfull");
			System.out.println("Browser closed");
			System.out.println();
			
		}
		
		@Test(priority=3)
		public void forgotPassword()
		{
			System.out.println("Browser started...");
			System.out.println("App lunched...");
			System.out.println("forgot password");
			System.out.println("Browser closed");
			System.out.println();

		}
		
		@Test(priority=1)
		public void registration()
		{
			System.out.println("Browser started..");
			System.out.println("App lunched...");
			System.out.println("registration successfull");
			System.out.println("Browser closed");
			System.out.println();

		}
	
		@Test(priority=4,dependsOnMethods="login")
		public void changePassword()
		{
			System.out.println("Browser Started...");
			System.out.println("App lunched");
			System.out.println("Change password");
			System.out.println("Browser closed");
		}

}

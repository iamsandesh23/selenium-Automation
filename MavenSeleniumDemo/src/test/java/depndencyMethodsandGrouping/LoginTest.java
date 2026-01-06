package depndencyMethodsandGrouping;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class LoginTest {
	// Smoke 
	
	@Test(priority = 1, groups = { "smoke" })
	void loginByEmail() {
		
		System.out.println("This is login by email");
		
	}
	@Test(priority = 2 ,  groups = { "smoke" })
	void loginByfacebook() {
		
		System.out.println("This is login by facebook");
	}
	@Test(priority = 3 ,  groups = { "smoke" })
	void loginBytwitter() {
		
		
		System.out.println("This is login by twitter");
		
	}

}

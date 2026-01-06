package depndencyMethodsandGrouping;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class SignUpTest {
	
	// Regression 
	@Test(priority = 1, groups = { "regression" })
	void signUpByEmail() {
		
		System.out.println("This is signup by email");
		
	}
	@Test(priority = 2, groups = { "regression" })
	void SignUpByfacebook() {
		
		System.out.println("This is signup by facebook");
	}
	
	
	@Test(priority = 3, groups = { "regression" })
	void SignUpBytwitter() {
		
		
		System.out.println("This is signup by twitter");
		
	}

}

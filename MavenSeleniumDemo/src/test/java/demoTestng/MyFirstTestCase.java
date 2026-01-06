package demoTestng;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

//Open app
//Login
//Logout

public class MyFirstTestCase {
	
	//@Test(priority=1)
	void openApp() {
		
		System.out.println("This is for opening the application ");
		
	}
	
	@Test(priority=1)
	void login() {
		
		System.out.println("This is for loggin into the application ");
		
	}

	//@Test(priority=2)
	void logout() {
		
		System.out.println("This is for logout of the application ");

	
	}
	

}

package depndencyMethodsandGrouping;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DependentMethods {
	
	
	
	@Test(priority = 1)
	void openApp() {
		
		AssertJUnit.assertTrue(true);
		
	}
	
	@Test(priority = 2, dependsOnMethods = {"openApp"})
	void login() {
		
		AssertJUnit.assertTrue(false);
	}
	
	@Test(priority = 3,  dependsOnMethods = {"login"})
	void search() {
		
		AssertJUnit.assertTrue(true);
	}
	
	@Test(priority = 4, dependsOnMethods = {"search", "login"})
	void advsearch() {
		
		AssertJUnit.assertTrue(true);
	}
	
	@Test(priority = 5)
	void logout() {
		
		AssertJUnit.assertTrue(true);
	}

}

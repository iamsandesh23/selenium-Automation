package suiteExplanation1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationDemo2 {
	
	
	@BeforeClass
	void login() {
		System.out.println("This is login");
	}
	
	@Test(priority=1)
	void search() {
		System.out.println("This is seaching ");
		
	}
	
	@Test(priority=2)
	void advancesearch() {
		System.out.println("This is advance seaching ");
		
	}
	
	@AfterClass
	void logout() {
		System.out.println("This is logout");
	}
	
	

}


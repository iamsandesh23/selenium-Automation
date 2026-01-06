package suiteExplanation1;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TestClass3 {
	
	
	
	@Test
	void methodFive() {
		
		System.out.println("This is from class 3 m5");
	}
	
	@Test
	void methodSix() {
		
		System.out.println("This is from class 3 m6");
	}
	
	
	
	@AfterSuite
	void afterSuite() {

		System.out.println("This is executing after suite ");
		
	}
	
	

}

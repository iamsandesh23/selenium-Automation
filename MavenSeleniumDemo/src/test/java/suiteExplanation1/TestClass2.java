package suiteExplanation1;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;

public class TestClass2 {
	
	@Test
	void methodThree() {
		
		System.out.println("This is from class m3 two ");
	}
	
	@Test
	void methodFour() {
		
		System.out.println("This is from class  m4two ");
	}
	
	
	@AfterTest
	void afterTestmethod() {
		
		System.out.println("This is aftertest method  ");

	}
	

	@BeforeSuite
	void beforeSuite() {

		System.out.println("This is executing before suite ");
		
	}
	

}

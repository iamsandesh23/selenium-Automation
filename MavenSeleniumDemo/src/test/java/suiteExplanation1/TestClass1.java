package suiteExplanation1;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

public class TestClass1 {
	
	
	@Test
	void methodOne() {
		
		System.out.println("This is from class m1 one ");
	}
	

	@Test
	void methodTwo() {
		
		System.out.println("This is from class  m2 one ");
	}
	
	@BeforeTest
	void beforeTestmethod() {
		
		System.out.println("This is beforetest method  ");

	}

}

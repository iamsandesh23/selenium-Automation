package assertionexplanation;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class UsageOfHardAssertion {
	
	
//	@Test
//	void hard_Assertion() {
//		
//		System.out.println("This is testing 1");
//		
//		System.out.println("This is testing 2");
//		
//		Assert.assertEquals(100, 101);//pass hard assertion
//		
//		System.out.println("This is testing 3");
//		
//		System.out.println("This is testing 4");
//		
//			
//		//Assert.assertEquals(100, 100);//pass	
//		
//	}
	@Test
	void soft_Assertion() {
		
		System.out.println("This is testing 1");
		
		System.out.println("This is testing 2");
		
		SoftAssert soft_assert = new SoftAssert();
		
		 AssertJUnit.assertEquals(100, 101);
		
		System.out.println("This is testing 3");
		
		System.out.println("This is testing 4");
		
		
		soft_assert.assertAll();// mandatory
						
		
	}
	
	

}

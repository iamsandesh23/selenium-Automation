package assertionexplanation;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

public class AssertionDemo {
	
	@Test
	void testingofTitle() {
		
		String expected_title = "KODNEST";
		
		String actual_title = "KODNEST123";
		
		
		if(expected_title.equals(actual_title)) {
			
			System.out.println("Test case passed");
		
		}else {
			
			System.out.println("Test case fail");
		}
		
		AssertJUnit.assertEquals(expected_title, actual_title);
		
		
		
		
	}
	
}

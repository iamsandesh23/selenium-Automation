package depndencyMethodsandGrouping;

import org.testng.annotations.Test;

public class PaymentsTest {
		 

	@Test(priority = 1, groups = { "smoke", "regression", "functional" })
	void paymentsinINR() {
	
	System.out.println("This is payments in INR ");
	
	}
	
	@Test(priority = 2, groups = { "regression", "smoke","functional" })
	void paymentsinUSD() {
	
	System.out.println("This is payments in USD ");
	}
	
	
	@Test(priority = 3, groups = { "regression" , "smoke" , "functional"})

	void paymentsinGBP() {
	
	
	System.out.println("This is payments in GBP ");
	
	}

}
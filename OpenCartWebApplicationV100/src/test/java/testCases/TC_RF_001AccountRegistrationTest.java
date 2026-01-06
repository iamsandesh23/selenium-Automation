package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_RF_001AccountRegistrationTest extends BaseClass {
	
	@Test
	void verify_account_Registration() {
		try {
		
		logger.info("*** Starting of test case *****");
		
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	logger.info("*** Clicked on My account");
	hp.clickRegister();
	
	logger.info("*** Clicked on Register");
	
	
	 AccountRegistrationPage arp = new AccountRegistrationPage(driver);
	 arp.setFirstName(randomString().toUpperCase());
	 arp.setLastName(randomString().toUpperCase());
	 arp.setEmail(randomString()+"@gmail.com");
	 arp.setTelephone(randomNumber());
	 
	 String pwd_conpwd = randomAlphaNumeric();
	  
	 arp.setPassword(pwd_conpwd);
	 arp.setConfirmPassword(pwd_conpwd);
	 arp.setPrivacyPolicy();
	 arp.clickContinue();
	 
	 String txtconfirmmsg = arp.getConfirmationMsg();
	 
	 Assert.assertEquals(txtconfirmmsg, "Your Account Has Been Created!");
		}
		catch(Exception e) 
		{
			
			logger.error("Test failed");
			Assert.fail();
		}
	}
		
		
		
		
	}













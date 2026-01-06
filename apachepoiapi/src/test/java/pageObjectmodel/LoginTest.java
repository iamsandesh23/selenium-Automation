package pageObjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {
	
	WebDriver driver;
	
	@BeforeClass
	void setUp() {
		
		 driver = new ChromeDriver();
		 
		 driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		 
		 driver.manage().window().maximize();
		 	 
	}
	
	//using PageFactory
//	@Test
//	void testLogin() {
//		
//		 LoginPageUsingPageFactory usingPageFactory = new LoginPageUsingPageFactory(driver);
//		 
//		 usingPageFactory.setEmailid("fortradingpurposeBN91@gmail.com");
//		 
//		 usingPageFactory.setPassword("Sandesh6630");
//		 
//		 usingPageFactory.clickOnLogin();
//	}
	
	//manual approach
	@Test
	void testLogin() {
		
		 LoginPage lp = new LoginPage(driver);
		 lp.setEmailid("fortradingpurposeBN91@gmail.com");
		 lp.setPassword("Sandesh6630");
		 lp.clickOnLogin();
	}
	
	
	@AfterClass
	void end() {
		driver.quit();
	}
	
	

}

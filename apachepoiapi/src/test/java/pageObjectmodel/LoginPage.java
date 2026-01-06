package pageObjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// manual approach 
// PageFactory-- PredefinedClass 

public class LoginPage {
	
	// constructors

	WebDriver driver;
	
	LoginPage(WebDriver driver)
	{
		
	this.driver = driver;
		
	}
	
	
	//Locators
	
		By txt_emailid =  By.xpath("//input[@id='input-email']");
	
		By txt_password =  By.xpath("//input[@id='input-password']");
		
		By button_login =  By.xpath("//input[@value='Login']");

	
	//Action methods 
		
		public void setEmailid(String emailid) {
			
			driver.findElement(txt_emailid).sendKeys(emailid);
		}
		
		public void setPassword(String password) {
			
			driver.findElement(txt_password ).sendKeys(password);
		}
		
		public void clickOnLogin() {
			
			driver.findElement(button_login).click();;
		}

}


package pageObjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageUsingPageFactory {
	
	WebDriver driver;
	
	// Constructor
	
	LoginPageUsingPageFactory(WebDriver driver){
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
				
	}
	
	//locators
	
	@FindBy(xpath = "//input[@id='input-email']") 
	WebElement txt_emailid;
	
	@FindBy(xpath = "//input[@id='input-password']") 
	WebElement txt_password;
	
	@FindBy(xpath = "//input[@value='Login']") 
	WebElement button_login;
	
	// Action methods 
	
	public void setEmailid(String emailid) {
		
		txt_emailid.sendKeys(emailid);
	}
	
	public void setPassword(String password) {
		
		txt_password.sendKeys(password);
	}
	
	public void clickOnLogin() {
		
		button_login.click();;
	}

}

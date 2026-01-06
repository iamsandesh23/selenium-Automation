package datadriventesting;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	
	WebDriver driver; 
	
	
	@BeforeClass
	void openApp() {
		
		
	driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
	}
	

	@Test(dataProvider="DP1")
	void login(String email ,String password) throws InterruptedException {
		
	driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
	driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
	
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	Thread.sleep(3);
	
	 boolean validationStatus = driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
	 
	 if(validationStatus = true) {
		 
		 driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
		 
		 driver.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']")).click();
		 
		 Assert.assertTrue(true);
		 	 
	 }else {
		 
		 Assert.fail();
	 }
	
		
	}
	
	
	@AfterClass
	void closingApp() {
		
		driver.close();
		
	}
	
	
	@DataProvider(name = "DP1", indices = {0,3,4})
	Object[][] loginData() {
		
		Object data[][]= {
				
				{"abc@gmail.com", "test123"},
				{"xyz@gmail.com", "test12"},
				{"kod@gmail.com", "kodtest123"},
				{"san@gmail.com", "123456"},
				{"fortradingpurposeBN91@gmail.com", "Sandesh6630"},
				{"abcedcf@gmail.com", "qazwsxedctest123"}
							
		};
		
		return data;
	}
	

}

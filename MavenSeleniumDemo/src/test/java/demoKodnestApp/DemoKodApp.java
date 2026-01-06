package demoKodnestApp;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoKodApp {
	
	WebDriver driver;
	
	
	@Test(priority=1)
	void openApp() {
		
		driver = new ChromeDriver();
		driver.get("https://app.kodnest.in/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
			
	}
	
	@Test(priority=2)
	void loginintoApp() {
		
		driver.findElement(By.xpath("//input[@id='email-input']")).sendKeys("uday+mt@kodnest.com");
		driver.findElement(By.xpath("//input[@id='password-input']")).sendKeys("Uday@123");
		driver.findElement(By.xpath("//button[@id='login-submit-button']")).click();
	}
	
	
	@Test(priority=3)
	void verify() {
		 boolean iskodnestDisplayed = driver.findElement(By.xpath("//img[@id='header-logo']")).isDisplayed();
		 System.out.println(iskodnestDisplayed);
	}
	
	
	@Test(priority=4)
	void logout() throws InterruptedException {
		
		driver.findElement(By.xpath("//div[@class='grid-cols-2 flex justify-start items-center']")).click();
		//Thread.sleep0(Duration.ofSeconds(3));
		driver.findElement(By.xpath("//span[normalize-space()='Log Out']")).click();

		
		
	}

}


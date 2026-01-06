package datadriventesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterDemo {
	
	WebDriver driver;
	
	
	@BeforeClass
	@Parameters({"browser"})
	void setUp(String diffbrowser) throws InterruptedException {
		
		switch(diffbrowser.toLowerCase())
		{
		case "chrome" : driver = new ChromeDriver(); break;
		
		case "edge" : driver = new EdgeDriver(); break;
		
		case "firefox" : driver = new FirefoxDriver(); break;
		
		case "safari" : driver = new SafariDriver(); break;

		default : System.out.println("This is invalid browser");
		
		return;
		 
		 
		}
		 
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 driver.get("https://iamsandesh23.github.io/selenium.github.io/");
		 
		 driver.manage().window().maximize();
		 
		 Thread.sleep(3);
			
	}
	
	@Test
	void testLogo() {
		
		 boolean islogopresent = driver.findElement(By.xpath("//img[@src='pic.png']")).isDisplayed();
		 
		 AssertJUnit.assertEquals(islogopresent, true);
		
	}
	
	@Test
	void testTitle() {
		
		
				AssertJUnit.assertEquals(driver.getTitle(), "Kodnest Selenium Demo");
		
		
	}
	
	
	@Test
	void testURL() {
		
		AssertJUnit.assertEquals(driver.getCurrentUrl(), "https://iamsandesh23.github.io/selenium.github.io/");
	}
	
	
	
	@AfterClass
	void closeApp() {
		
		driver.quit();
		
		
	}		

}

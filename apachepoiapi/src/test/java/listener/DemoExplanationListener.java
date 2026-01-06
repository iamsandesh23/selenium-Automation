package listener;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(listener.MyListenerClass.class)
public class DemoExplanationListener {
	
			WebDriver driver;
			
			
			
			@BeforeClass
			void openApp() throws InterruptedException {
				
			 driver =  new ChromeDriver();
			 
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
			 driver.get("https://iamsandesh23.github.io/selenium.github.io/");
			 
			 driver.manage().window().maximize();
			 
			 Thread.sleep(3);
				
		}
		
		@Test
		void testLogo() {
			
			 boolean islogopresent = driver.findElement(By.xpath("//img[@src='pic.png']")).isDisplayed();
			 
			 Assert.assertEquals(islogopresent, true);
			
		}
		
		@Test(dependsOnMethods = {"testURL"})
		void testTitle() {
			
			
					Assert.assertEquals(driver.getTitle(), "Kodnest App");
			
			
		}
		
		
		@Test
		void testURL() {
			
			Assert.assertEquals(driver.getCurrentUrl(),"https://testng.org/#_testng_xml");
		}
		
		
		
		@AfterClass
		void closeApp() {
			
			driver.quit();
			
			
		}		

	}
// Timestamp is missing 
//data should be retreived during the run time 
// by looking at the method can we say that this method belongs to so and so class 




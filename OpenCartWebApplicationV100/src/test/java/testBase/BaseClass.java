package testBase;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	
	public WebDriver driver;
	public Logger logger;// log4j
	
	@BeforeClass
	public void setup()
	{
		LogManager.getLogger(this.getClass());//log4j
		
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.manage().window().maximize();
	}
	
	@AfterClass
	void closeSetUp() {
		
		driver.quit();
	}
	
	public String randomString()
	{
					String randomaphabet = RandomStringUtils.randomAlphabetic(10);
					 return randomaphabet;
	}
	
	
	public String randomNumber()
	{
		String generatedNumber=RandomStringUtils.randomNumeric(9);
		return generatedNumber;
	}
	
	
	public String randomAlphaNumeric()
	{
		String str=RandomStringUtils.randomAlphabetic(5);
		String num=RandomStringUtils.randomNumeric(4);
		
		return (str+"$"+num);
	}

	

}

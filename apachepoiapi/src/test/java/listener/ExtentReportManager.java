package listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	
	 ExtentSparkReporter spark;// UI of the report
	 ExtentReports extent;//information about the project / report
	 ExtentTest test; // creating the test entries in to the report and update the status 
	 
	
	public void onStart(ITestContext context) {
		
		 spark = new ExtentSparkReporter("/Users/apple/Desktop/JavaPractice/apachepoiapi/reports/myreports.html");
		 spark.config().setDocumentTitle("Automation Test Report");
		 spark.config().setReportName("Functional testing");
		 spark.config().setTheme(Theme.DARK);
		 
		 
		 extent = new ExtentReports();
		 extent.attachReporter(spark);
		 
		 extent.setSystemInfo("Environment", "Stagging");
		 extent.setSystemInfo("Tester Name ", "Sathish");
		 extent.setSystemInfo("OS", "Mac");
		 extent.setSystemInfo("Browser", "chrome");
	    
	  }
	
	public void onTestSuccess(ITestResult result) {
		
			
		 test = extent.createTest(result.getName());// create a new entry in the report 
		 test.log(Status.PASS , "Test case PASSED is :" + result.getName());// update the status of the test 
	
	}
	
	public void onTestFailure(ITestResult result) {
		 test = extent.createTest(result.getName());// create a new entry in the report 
		 test.log(Status.FAIL , "Test case Failed  is :" + result.getName());// update the status of the test 

		
		}
	
	public  void onTestSkipped(ITestResult result) {
		
		 test = extent.createTest(result.getName());// create a new entry in the report 
		 test.log(Status.SKIP , "Test case Skipped   is :" + result.getName());// update the status of the test 

			  }
	
	public  void onFinish(ITestContext context) {
		
			extent.flush();
		
			  }
	
	

}

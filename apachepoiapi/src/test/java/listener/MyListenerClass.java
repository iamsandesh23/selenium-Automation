package listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListenerClass  implements ITestListener{
	
	
	public void onStart(ITestContext context) {
	    System.out.println("This is starting ");
	  }
	
	public void onTestStart(ITestResult result) {
		System.out.println("This is starting on each test ");	  }
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("This is on test success ");	  }
	
	public void onTestFailure(ITestResult result) {
		System.out.println("This is on test failure ");	  }
	
	public  void onTestSkipped(ITestResult result) {
		System.out.println("This is on test skip ");	  }
	
	public  void onFinish(ITestContext context) {
		System.out.println("This is on finish ");	  }

}

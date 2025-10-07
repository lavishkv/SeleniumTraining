package common;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import utilities.CaptureScreenshot;

public class ListenersDemo extends CaptureScreenshot implements ITestListener{
	 
	    public void onTestStart(ITestResult result) {
	    	System.setProperty("org.uncommons.reportng.title", "Report Generation using ReportNG");
	    	Reporter.log("Test started: "+result.getName());
	        System.out.println("Test started: " + result.getName());
	    }

	    public void onTestSuccess(ITestResult result) {
	    	Reporter.log("Test Result: "+result.getStatus());
	        System.out.println("Test passed: " + result.getName());
	    }

	    public void onTestFailure(ITestResult result) {
	        System.out.println("Test failed: " + result.getName());
	        try {
				getScreenshot();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        
	        Reporter.log("Test Result: "+result.getStatus());
	        System.setProperty("org.uncommons.reportng.escape-output", "false");
	        Reporter.log("<a href=\"C:\\Users\\lavis\\eclipse-workspace\\TestNGDemo\\screenshot\">TestResults</a>");
	    }

	    public void onTestSkipped(ITestResult result) {
	    	Reporter.log("Test Skipped: " +result.getTestName());
	        System.out.println("Test skipped: " + result.getName());
	    }
	
}

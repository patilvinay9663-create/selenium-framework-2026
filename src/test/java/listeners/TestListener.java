package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import base.BaseTest;
import org.openqa.selenium.WebDriver;
import utilities.ScreenshotUtility;
import java.io.IOException;
import reports.ExtentReportManager;

//Import ExtentTest to store and update individual test entries.
import com.aventstack.extentreports.ExtentTest;



public class TestListener implements ITestListener {

	
	// Store the current test's ExtentTest object.
		private static ExtentTest test;
		
		
	// Executes once before the TestNG test execution starts.
	@Override
	public void onStart(ITestContext context) {

	    // Initialize the Extent Reports configuration.
	    ExtentReportManager.setupReport();

	}
	
	
	
	// Executes whenever an individual test method starts.
	@Override
	public void onTestStart(ITestResult result) {

	    // Create an individual Extent Report entry using the test method name.
	    test=ExtentReportManager.createTest(result.getName());

	}
	
	@Override
	public void onTestSuccess(ITestResult result) {

	    test.pass("Test Passed");

	}
	
	@Override
	public void onTestFailure(ITestResult result)
	  {
		test.fail(result.getThrowable());
		
		System.out.println("Failed Test: " + result.getName());
		
		// Get the actual test class object from TestNG
		// Convert its reference type to BaseTest
		BaseTest baseTest = (BaseTest) result.getInstance();

		// Retrieve the existing WebDriver from BaseTest
	    WebDriver driver = baseTest.getDriver();

	    
	    try {
	        String screenshotPath = ScreenshotUtility.captureScreenshot(driver, result.getName());

	        test.addScreenCaptureFromPath(screenshotPath);
	    }
	    catch (IOException e) {
	        e.printStackTrace();
	    }

	}
	
	@Override
	public void onTestSkipped(ITestResult result) {

		if (result.getThrowable() != null) {
		    test.skip(result.getThrowable());
		} else {
		    test.skip("Test was skipped");
		}

	}
	
	@Override
	public void onFinish(ITestContext context) {

	    ExtentReportManager.flushReport();

	}
	
}

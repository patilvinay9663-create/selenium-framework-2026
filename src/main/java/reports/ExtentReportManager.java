package reports;
//Import ExtentReports class from the Extent Reports library.
import com.aventstack.extentreports.ExtentReports;
//Import the Spark Reporter to generate HTML reports.
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//Import ExtentTest to create individual test entries.
import com.aventstack.extentreports.ExtentTest;


public class ExtentReportManager {

	
	// 1) Declare a variable to manage the overall test report.
	private static ExtentReports extent;
	
	// 2) Declares a variable for generating the HTML report.
	private static ExtentSparkReporter sparkReporter;
	
	
	
	
	// Create an individual test entry in the Extent Report.
	public static void setupReport() {

	    // Create the Spark Reporter and specify the HTML report path.
	 sparkReporter = new ExtentSparkReporter("reports/SauceDemoReport.html");
	 
	 // Create the main Extent Reports object.
	 extent = new ExtentReports();
	 
	 // Attach the HTML reporter to the main report manager.
	 extent.attachReporter(sparkReporter);
	 
	// Add the project name to the report.
	 extent.setSystemInfo("Project Name", "SauceDemo");

	 // Add the tester name to the report.
	 extent.setSystemInfo("Tester", "QA Automation");

	}
	
	
	public static ExtentTest createTest(String testName) {

	    // Create and return the test entry using its name.
	    return extent.createTest(testName);
	}
	
	
	// Flush the report after all test cases have finished.
	public static void flushReport() {

	    // Write all collected test information to the HTML report.
	    extent.flush();

	}
	
}

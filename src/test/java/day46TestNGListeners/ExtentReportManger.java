package day46TestNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManger implements ITestListener
{
	//ExtentReportManger ITestListener listener class which will manage all the extent reports
	/*
	 Extent report provides 2 classes
	 1) ExtentSparkReporter
	 2) ExtentReporters
	 3) ExtenetTest
	 */
	
	public ExtentSparkReporter sparkReporter; //UI of the report
	public ExtentReports extent; //populate common info to the report
	public ExtentTest test; //creating test case entries in the report and update status of the test methods
	
	public void onStart(ITestContext context) //it will execute once before starting all the test
	{
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myReport.html"); //to locate the file path
		sparkReporter.config().setDocumentTitle("AutomationReport"); //set title of the report
		sparkReporter.config().setReportName("Functional Testing"); //set name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Computer name", "localhost");
		extent.setSystemInfo("Environmet", "QA");
		extent.setSystemInfo("Test name", "Anil");
		extent.setSystemInfo("Os", "window11");
		extent.setSystemInfo("Browser name", "Chrome");
	}
	
	public void onTestSuccess(ITestResult result) 
	{
		test = extent.createTest(result.getName()); //create a new entry in the report
		test.log(Status.PASS, "Test case PASSED is:"+ result.getName()); //update the status to pass/fail/skip
	}
}

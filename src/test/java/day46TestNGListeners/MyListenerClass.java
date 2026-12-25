package day46TestNGListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListenerClass implements ITestListener
{
	//listener class purpose is to generate Report
	//listener class can be implemented in 2 ways 
	/*1) class myListener implements ITestListener
	{
		
	}
	2) class myListener extends TestListenerAdapter
	{
	
	}
	
	we are copy the method names from ITestLister interface but it should be public instead of default
	*/
	public void onStart(ITestContext context) //it will execute once before starting all the test
	{
	    System.out.println("onStart Test execution is started...");
	}
	
	public void onTestStart(ITestResult result) //it will execute multiple time before each test
	{
		System.out.println("onTestStart Test started...");
	}

	public void onTestSuccess(ITestResult result) 
	{
		System.out.println("onTestSuccess Test passed...");
	}
	
	public void onTestFailure(ITestResult result) 
	{
		System.out.println("onTestFailure Test failed...");
	}


	public void onTestSkipped(ITestResult result) 
	{
		System.out.println("onTestSkipped Test skipped...");
	}
	
	public void onFinish(ITestContext context) 
	{
		System.out.println("onFinish Test finished...");
	}
}

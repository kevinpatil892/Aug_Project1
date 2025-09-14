package com.project.utilitypackage;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.project.testclass.Base_testclass;

public class Listener_class implements ITestListener
{
	public WebDriver driver;
    public ExtentSparkReporter sparkReporter;  // UI of the report
	public ExtentReports extent;  //populate common info on the report
	public ExtentTest test; // creating test case entries in the report and update status of the test methods
    
    public void onStart(ITestContext context)
    {
	    System.out.println("Test class Execution started");
	    sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+ "/Extentreport/myReport.html");//specify location of the report
	    sparkReporter.config().setDocumentTitle("Automation Report"); // TiTle of report
		sparkReporter.config().setReportName("Functional Testing"); // name of the report
		sparkReporter.config().setTheme(Theme.STANDARD);
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Computer Name","ACER");
		extent.setSystemInfo("Environment","QA");
		extent.setSystemInfo("Tester Name","Ketan");
		extent.setSystemInfo("os","Windows11");
		extent.setSystemInfo("Browser name","Chrome");
    }
	public void onTestSuccess(ITestResult Result)
	{
		test = extent.createTest(Result.getName()); // create a new entry in the report
		test.log(Status.PASS, "Test case PASSED is:" + Result.getName()); // update status p/f/s
		System.out.println("test case success ");
	}
	
	public void onTestSkipped(ITestResult Result)
	{
		test = extent.createTest(Result.getName());
		test.log(Status.SKIP, "Test case SKIPPED is:" + Result.getName());
		System.out.println("test case skipped");
	}
	
	public void onTestFailure(ITestResult Result)
	{
		test = extent.createTest(Result.getName());
		test.log(Status.FAIL, "Test case FAILED is:" + Result.getName());
		test.log(Status.FAIL, "Test Case FAILED cause is: " + Result.getThrowable());
		System.out.println("test case failed ");
		
		this.driver =((Base_testclass)Result.getInstance()).driver;
		try 
		{
			Utility_class.SS_method(driver);
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	public void onFinish(ITestContext context)
    {
		  extent.flush();
	      System.out.println("Test class execution finished");
    }
}

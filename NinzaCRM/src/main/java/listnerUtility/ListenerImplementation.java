package listnerUtility;


import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.Baseclass;


public class ListenerImplementation implements ITestListener,ISuiteListener{
 public ExtentSparkReporter spark;
 public ExtentReports report;
 public ExtentTest test;
 
 @Override
	public void onStart(ISuite suite) {
		Reporter.log("Report configuration", true);
		Date d= new Date();
		String newdate= d.toString().replace(" ", " ").replace(":", "_");
		spark=new ExtentSparkReporter("./AdvanceReports/report_"+newdate +".html");
		spark.config().setDocumentTitle("Ninza CRM Test Report");
		spark.config().setReportName("CRM report");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "window11");
		report.setSystemInfo("browser", "edge");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		Reporter.log("Report backup",true);
		report.flush();
		
	}
	@Override
	public void onTestStart(ITestResult result) {
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO,"====="+result.getMethod().getMethodName()+"Execution has started");
	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.INFO,"====="+result.getMethod().getMethodName()+"Execution successfully done");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		String testname=result.getMethod().getMethodName();
		Date d= new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		
		TakesScreenshot ts=(TakesScreenshot)Baseclass.sdriver;
		String src=ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(src,testname+newdate);
	}
		

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.INFO,"====="+result.getMethod().getMethodName()+"Execution is skipped");
	}

	
	
}

	
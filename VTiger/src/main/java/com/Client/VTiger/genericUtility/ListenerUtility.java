package com.Client.VTiger.genericUtility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerUtility implements ITestListener, ISuiteListener {

	ExtentReports report;
	ExtentTest test;
	public void onStart(ISuite suite) {
		System.out.println("on start");
		ExtentSparkReporter spark=new ExtentSparkReporter("./ProjectReport/VTigerReport.html");
		spark.config().setReportName("VTiger_Report");
		spark.config().setDocumentTitle("VTiger");
		spark.config().setTheme(Theme.STANDARD);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("OS", "windows 11");
		
	}

	
	public void onTestStart(ITestResult result) {
		System.out.println("On Test Start");
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "test case execution started;");
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("test passed");
		test.log(Status.PASS, "test case passed succcessfully;");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("failed");
		test.log(Status.FAIL, "test got failed;");
		test.log(Status.FAIL, result.getThrowable());
		
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		String filePath = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(filePath);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Skipped");
		test.log(Status.SKIP, "test got skipped;");
	}
	
	@Override
	public void onFinish(ISuite suite) {
		System.out.println("On Finish");
		report.flush();
	}
}

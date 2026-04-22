package com.crm.Listener_Utility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.BaseTest.BaseClassAnnotn;

public class ListenerImplementationClass implements ITestListener, ISuiteListener
{
	ExtentReports report ;
	ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		ISuiteListener.super.onStart(suite);
		System.out.println("Report Configuration");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suite Result");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		//Add Env information & create test
		 report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "CHROME-100");	
	}

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		System.out.println("======>"+result.getMethod().getMethodName()+"<=====START====");
		 test =report.createTest(result.getMethod().getMethodName());
		 test.log(Status.INFO, result.getMethod().getMethodName()+"===>Started<====+ ");

		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		System.out.println("======>"+result.getMethod().getMethodName()+"<====END=====");
		test.log(Status.PASS,result.getMethod().getMethodName()+"===>Completed<===+ ");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		String testname = result.getMethod().getMethodName();
		test.log(Status.FAIL,result.getMethod().getMethodName()+"===>Failed<===+ ");

		//TakesScreenshot driver = null;
//		TakesScreenshot ts= (TakesScreenshot)sdriver;
//		File srcfile = ts.getScreenshotAs(OutputType.FILE);
		
		TakesScreenshot ts = (TakesScreenshot) BaseClassAnnotn.sdriver;
		String scrnshot = ts.getScreenshotAs(OutputType.BASE64);
		
		String time =  new Date().toString().replace(" ","_").replace(":", "_");
		test.addScreenCaptureFromBase64String(scrnshot,testname);
		

		
		//File destfile = new File("./screenShots/"+testname+"+" +time+ ".png");

//		try {
//			FileHandler.copy(srcfile, destfile);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}
	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onFinish(suite);
		System.out.println("Report BackUp");

	}
	

}

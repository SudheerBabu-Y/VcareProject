package com.crm.Vcare.GenericLibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation extends BaseClass implements ITestListener {

	ExtentReports report;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
		test = report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		String methodname = result.getName();
		test.log(Status.PASS, methodname + "passed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		TakesScreenshot t = (TakesScreenshot) d;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/" + name + ".png");
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}
		test.log(Status.FAIL, name + "failed");

	}

	@Override
	public void onTestSkipped(ITestResult result) {

		String name = result.getName();
		test.log(Status.SKIP, name + "skipped");

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {

	}

	@Override
	public void onStart(ITestContext context) {

		JavaUtility jutil = new JavaUtility();
		String timeStamp = jutil.getDateAndTime("dd-MM-YYYY hh-mm-ss");
		ExtentSparkReporter Reporter = new ExtentSparkReporter("./ExtentReports/report" + timeStamp + ".html");
		Reporter.config().setDocumentTitle("Vcare Report");
		Reporter.config().setReportName("Execution Report");
		Reporter.config().setTheme(Theme.STANDARD);

		report = new ExtentReports();
		report.attachReporter(Reporter);

		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("os", "windows");
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("Test Engineer", "Sudheer");

	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();

	}

}

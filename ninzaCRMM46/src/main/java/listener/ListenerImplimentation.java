package listener;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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
import config.BaseClass;

public class ListenerImplimentation implements ITestListener , ISuiteListener{

	ExtentReports report;
	ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		Date d=new Date();
		String newdate=d.toString().replace(" ", " ").replace(":", "_");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/Ninzareport_"+newdate+".html");
		spark.config().setDocumentTitle("NinzaCRM");
		spark.config().setReportName("CRM");
		spark.config().setTheme(Theme.STANDARD);
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("os", "window11");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("execution started",true);
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "Execution Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("execution completed successfully",true);
		test.log(Status.PASS, "Execution Sucessfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testcasename = result.getMethod().getMethodName();
		test.log(Status.FAIL, "Execution failed");
		Date d=new Date();
		
		String newdate=d.toString().replace(" ", " ").replace(":", "_");
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		
		String src = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(src,testcasename+newdate);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "Execution skipped");
		Reporter.log("execution got skipped",true);
	}

	
}

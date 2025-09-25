package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
	
	public WebDriver driver;
	public ExtentHtmlReporter reporter;//create look and feel
	public ExtentTest test;//create new test
	public ExtentReports extent;// add new things
	

	@BeforeTest
	public void setup() {
		
	reporter= new ExtentHtmlReporter("./Report/exreport1.html");//to create folder and add report
	reporter.config().setDocumentTitle("Automation Report");//set document title
	reporter.config().setReportName("Functional testing");//set report name
	reporter.config().setTheme(Theme.DARK);
	
	extent= new ExtentReports();// add new things
	extent.attachReporter(reporter);// attach extentreports with extenthtmlreporter
	
	extent.setSystemInfo("Host name", "local host");
	extent.setSystemInfo("OS", "Windows10");
	extent.setSystemInfo("Tester name", "Balu");
	extent.setSystemInfo("Browser", "Chrome");
	
	
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://ecommerce-playground.lambdatest.io/index.php?route=account/register");
		driver.manage().window().maximize();// screen maximize
	}
	
	@AfterMethod
	public void browserclose(ITestResult result) {// ITestResult is an argument to check the test executed successfully
		
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, "Test failed"+result.getName());// get method name
			test.log(Status.FAIL, "Test failed"+result.getThrowable());// get reason for failure
			
		}
		else if(result.getStatus()==ITestResult.SKIP) {
			
				test.log(Status.SKIP, "Test Skipped"+result.getName());// get method name
				test.log(Status.SKIP, "Test skipped"+result.getThrowable());// get reason for failure
		}
		else if(result.getStatus()==ITestResult.SUCCESS) {
			
			test.log(Status.PASS, "Test Passed"+result.getName());// get method name
			
	}
		
	}
	@AfterTest
	public void After() {
		
		extent.flush();
		driver.close();
	}
	
}

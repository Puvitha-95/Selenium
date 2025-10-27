package utils;

import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class SampleReport {
	
	@Test
	public void reporting() {
		
		// start report
		ExtentReports report = new ExtentReports("./Results/Report.html",false);
		
		// start test
		ExtentTest test =  report.startTest("TC006", "To verify facebook sign up for the new user registration");
		
		test.assignAuthor("Puvitha");
		test.assignCategory("Regression");
		
		// log test steps
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		test.log(LogStatus.PASS, "The browser got launched with the url successfully");
		
		
		// end test
		report.endTest(test);
		
		// end report
		report.flush();
		
		
		
		
		
	}
	
	
	
	

}

package pom.irctc.testcasess;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pom.alerts.pages.SimpleAlertPage;
import wrappers.ProjectWrappers;

public class TC008  extends ProjectWrappers{
	
	@BeforeClass
	public void beforeClass() {
		testCaseName="TC008";
		testCaseDescription="To verify Simple Alert";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://www.w3schools.com/js/tryit.asp?filename=tryjs_alert";
	}
	
	
	
	@Test
	
	
	
	public void simpleAlert() {
		
		new SimpleAlertPage()
		.switchTOframe().clickOnTry()
		.getText().accept().switchwindown().clickOnhome();
		
	}

}

package pom.irctc.testcasess;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pom.alerts.pages.ConfirmAlertPage;


import wrappers.ProjectWrappers;

public class TC009 extends ProjectWrappers {
	
	@BeforeClass
	public  void beforeClass() {
		testCaseName="TC009";
		testCaseDescription="To verify the Confirm Alertpage ";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm";
		
	}
	@Test
	
public void confirmAlert() {
		
		new ConfirmAlertPage().switchToFrame1().clickOnTry()
		.getText().accept()
		.verifyText("You pressed OK!")
		.refreshPage()
		.switchToFrame2().clickTry()
		.getText1().dismiss()
		.verifyText1("You pressed Cancel!")
		.switchwindown().clickOnhome();
	}

}

package pom.irctc.testcasess;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pom.alerts.pages.PromptAlertPage;
import wrappers.ProjectWrappers;

public class TC010 extends ProjectWrappers {
	
	@BeforeClass
	public  void beforeClass() {
		testCaseName="TC010";
		testCaseDescription="To verify the Prompt Alertpage ";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://www.w3schools.com/js/tryit.asp?filename=tryjs_prompt";
		
	}
	@Test
	
	public void promptAlert() {
		
		new PromptAlertPage().switchToFrame1().clickOnTry()
		.sendText("Harriet")
		.getText().accept()
		.verifyText("Hello Harriet! How are you today?")
		.refreshPage()
		.switchToframe2().clickTry()
		.sendText1("Puvitha")
		.getText1().dismiss()
		.verifyText1("User cancelled the prompt.")
		.switchwindown().clickOnhome();
	}

}

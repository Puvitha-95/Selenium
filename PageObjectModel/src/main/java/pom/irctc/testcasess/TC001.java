package pom.irctc.testcasess;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pom.irctc.pages.HomePage;
import wrappers.ProjectWrappers;


public class TC001 extends ProjectWrappers{
	
	@BeforeClass
	public  void beforeClass() {
		testCaseName="TC001";
		testCaseDescription="To verify the IRCTC registration page ";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://www.irctc.co.in/nget/train-search";
		
	}
		
	
	@Test
	public void irctcRegistration() {
		
		new HomePage()
		.acceptOk()
		.waitTime()
		.clickOnRegister()
		.waitTime()
		.acceptOk()
		.waitTime()
		.enterUserName("Puvitha")
		.enterFullName("Puvitha")
		.enterPassword("Qwerty123")
		.enterComfirmPassworf("Qwerty123")
		.enterEmail("puvi@gmail.com")
		.selectstateCode("+91 - India")
		.enterMobileNumber("9597870518 ");			
			}

}




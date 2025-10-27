package pom.irctc.testcasess;

import org.testng.annotations.BeforeClass;

import org.testng.annotations.Test;


import pom.facebook.page.FacebookHomePage;
import wrappers.ProjectWrappers;

public class TC007 extends ProjectWrappers{
	
	
	
	
	@BeforeClass
	
	public void beforeClass() {
		//System.out.println("TC007 BeforeClass - setting variables");
		testCaseName="TC007";
		testCaseDescription="To verify facebook sign up for the new user registration";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://www.facebook.com";
		
	}
	
	@Test
	public void facebookSignUp() {
		
		new FacebookHomePage()
		
		.clickOnCreateAccount()
		.enterFirstName("Jairus")
		.enterLastName("Puvitha")
		.date("21")
		.month("Mar")
		.year("1993")
		.gender("Female")
		.enterEmail("harriet@gmail.com")
		.enterNewPassword("Qwerty123");
		
	}

}

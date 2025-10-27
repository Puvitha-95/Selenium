package pom.irctc.pages;

import wrappers.GenericWrappers;

public class FtrPage extends GenericWrappers{
	
	public FtrSignUpPage clickOnSignup() {
		
		clickByXpath("//a[text()='New User? Signup']");
		
		return new FtrSignUpPage();
	}

	public FtrPage switchWindow() {
		
		switchToLastWindow();
		
		return this;
	}
	
	
	

}

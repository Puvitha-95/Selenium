package pom.irctc.pages;

import wrappers.GenericWrappers;

public class RegistrationPage extends GenericWrappers{
	
	public  RegistrationPage waitTime() {
		
		waitProperty(2000);
		
		return this ;
		
		
	}
	
	public RegistrationPage acceptOk() {
		
        clickByXpath("//button[text()='OK']");
    
	return this;
	
}
	
	
	public RegistrationPage enterUserName(String data) {
		
		enterByXpath("//input[@id='userName']", data);
		
		return this; 
	}
	
	public RegistrationPage enterFullName(String data) {
		
		enterByXpath("//input[@id='fullName']", data);
		return this; 
	}
	
	public RegistrationPage enterPassword(String data) {
		
		enterByXpath("//input[@id='usrPwd']", data);
		
		return this; 
	}
	
	public RegistrationPage enterComfirmPassworf(String data) {
		
		enterByXpath("//input[@id='cnfUsrPwd']", data);
		
		return this; 
	}
	
	public RegistrationPage enterEmail(String data) {
		
		enterByXpath("//input[@id='email']", data);
		
		return this; 
	}
	
	public RegistrationPage selectstateCode(String data) {
		
		selectVisibileTextByXpath("//select[@type='text']", data);
		
		return this; 
	}
	
	public RegistrationPage enterMobileNumber(String data) {
		
		enterByXpath("//input[@id='mobile']", data);
		
		return this; 
	}
	
	
	

}

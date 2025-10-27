package pom.irctc.pages;

import wrappers.GenericWrappers;

public class OtpValidation extends GenericWrappers {
	
	public OtpValidation switchWindow() {
		
		switchToLastWindow();
		
		return this;
	}
	
	public OtpValidation clickOnBookHotels() {
		
		clickByXpath("//a[text()='Continue to Book']");
		
		return this ;
	}
	
	public OtpValidation clickCloseButton() {
		
		clickByXpath("//div[@id = 'LoginModal']");
		
		return this;
	}
	
    
    
    public OtpValidation selectTitle(String data) {
		
		selectVisibileTextByXpath("//select[@formcontrolname='title']//following::option[@value='2']", data);
		
		return this;
		
	}
    
    public OtpValidation enterFirstName(String data) {
		
		enterByXpath("//input[@placeholder='Enter First Name']", data);
		
		return this;
		
	}
    
    public OtpValidation enterLasttName(String data) {
		
		enterByXpath("//input[@placeholder='Enter Last Name']", data);
		
		return this;
		
	}
    
    public OtpValidation selectState(String data) {
		
		selectVisibileTextByXpath("//select[@formcontrolname='stateName']//following::option[text()='TAMIL NADU']", data);
		
		return this;
		
	}
    
    public OtpValidation enterMobileNo(String data) {
		
		enterByXpath("//input[@formcontrolname='mobileNo']", data);
		
		return this;
		
	}
    
    public OtpValidation enterEmailId(String data) {
		
		enterByXpath("//input[@placeholder='Email Id']", data);
		
		return this;
		
	}
    
    public OtpValidation selectGst(String data) {
		
		selectVisibileTextByXpath("//select[@formcontrolname='gst']//following::option[@value='No']", data);
		
		return this;
		
	}
    
    
    public OtpValidation clickOnMakePayment() {
		
		clickByXpath("//button[text()='Make Payment']");
		
		return this;
		
	}
    
    public OtpValidation clickOnVerifyOtp() {
		
		clickByXpath("");
		
		return this;
		
	}
    
    public OtpValidation verifyOtpText(String data) {
		
		verifyTextByXpath("//p[text() =\"OTP is required.\"]",data);
		
		return this;
		
	}
}

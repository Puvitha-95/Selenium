package pom.irctc.pages;

import wrappers.GenericWrappers;

public class GstValidation extends GenericWrappers {
	
    
    public GstValidation selectTitle(String data) {
		
		selectVisibileTextByXpath("//select[@formcontrolname='title']//following::option[@value='2']", data);
		
		return this;
		
	}
    
    public GstValidation enterFirstName(String data) {
		
		enterByXpath("//input[@placeholder='Enter First Name']", data);
		
		return this;
		
	}
    
    public GstValidation enterLasttName(String data) {
		
		enterByXpath("//input[@placeholder='Enter Last Name']", data);
		
		return this;
		
	}
    
    public GstValidation selectState(String data) {
		
		selectVisibileTextByXpath("//select[@formcontrolname='stateName']", data);
		
		return this;
		
	}
    
    public GstValidation enterMobileNo(String data) {
		
		enterByXpath("//input[@formcontrolname='mobileNo']", data);
		
		return this;
		
	}
    
    public GstValidation enterEmailId(String data) {
		
		enterByXpath("//input[@placeholder='Email Id]", data);
		
		return this;
		
	}
    
    public GstValidation selectGst(String data) {
		
		selectVisibileTextByXpath("//select[@formcontrolname='gst']", data);
		
		return this;
		
	}
    
    public GstValidation enterGstNum(String data) {
		
		enterByXpath("//input[@formcontrolname='gstNumber']", data);
		
		return this;
		
	}
    
    public GstValidation enterCompanyName(String data) {
		
		enterByXpath("//input[@formcontrolname='companyName']", data);
		
		return this;
		
	}
    
    public GstValidation enterCompanyAddress(String data) {
		
		enterByXpath("//input[@formcontrolname='companyAddress']", data);
		
		return this;
		
	}
    
    
    public GstValidation clickOnMakePayment() {
		
		clickByXpath("//button[text()='Make Payment']");
		
		return this;
		
	}
    
    public GstValidation verifyError(String data) {
		
		verifyTextByXpath("//div[text()='Please Enter Valid GST Number']",data);
		
		return this;
		
	}
    
    


}

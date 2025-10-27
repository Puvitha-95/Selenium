package pom.irctc.pages;

import wrappers.GenericWrappers;

public class EnquiryForm extends GenericWrappers{
	
public EnquiryForm enterName(String data) {
		
		enterByXpath("//input[@name='name']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterOrganization(String data) {
		
		enterByXpath("//input[@name='organization']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterAddress(String data) {
		
		enterByXpath("//input[@name='address']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterMobile(String data) {
		
		enterByXpath("//input[@name='mobile']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterEmail(String data) {
		
		enterByXpath("//input[@name='email']", data);
		
		return this;
		
	}
	
	public EnquiryForm requestFor(String data) {
		
		selectVisibileTextByXpath("//select[@name='requestFor']//following::option[text()='Saloon Charter']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterOriginStation(String data) {
		
		enterByXpath("//input[@name='originStation']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterDestination(String data) {
		
		enterByXpath("//input[@name='destnStation']", data);
		
		return this;
		
	}
	
//	public Charter checkInDate() {
//		
//		clickByXpath("//input[@name='checkInDate']");
//		
//		return this;
//		
//	}
	
	public EnquiryForm checkInnDate() {
		
		clickByXpath("//input[@name='checkInDate']//following::td//span[text()='21']");
		
		return this;
		
	}
	
//	public Charter checkOutDate() {
//		  
//		clickByXpath("//input[@name='checkOutDate']");
//		
//		return this;
//		
//	}
	
	public EnquiryForm checkOuttDate() {
		
		clickByXpath("//input[@name='checkOutDate']//following::td//span[text()='24']");
		
		return this;
		
	}
	
	public EnquiryForm enterDurationPeriod(String data) {
		
		enterByXpath("//input[@name='durationPeriod']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterCoachDetails(String data) {
		
		enterByXpath("//input[@name='coachDetails']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterNoOfPassengers(String data) {
		
		enterByXpath("//input[@name='numPassenger']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterCharterPurpose(String data) {
		
		enterByXpath("//textarea[@name='charterPurpose']", data);
		
		return this;
		
	}
	
	public EnquiryForm enterServices(String data) {
		
		enterByXpath("//textarea[@name='services']", data);
		
		return this;
		
	}
	
	public EnquiryForm clickButton() {
		
		clickByXpath("//button[@type='Submit']");
		
		return this;
		
	}
	
	public EnquiryForm verifyText(String text) {
    	
    	verifyTextByXpath("//*[@id=\\\"enquiry\\\"]/div/form/div/div[4]/span", text);
    	
    	return this;
    }

}

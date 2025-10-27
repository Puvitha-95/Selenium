package pom.irctc.pages;

import wrappers.GenericWrappers;

public class FtrSignUpPage extends GenericWrappers {

public FtrSignUpPage enterUserID(String data) {
		
		enterByXpath("//input[@id='userId']", data);
		
		return this;
	}
	
	public FtrSignUpPage enterPasssord(String data) {
		
		enterByXpath("//input[@id='password']", data);
		
		return this;
	}
	
	public FtrSignUpPage enterConfirmPassword(String data) {
		
		enterByXpath("//input[@id='cnfPassword']", data);
		
		return this;
	}
	
	public FtrSignUpPage securityQues(String data) {
		
		selectVisibileTextByXpath("//select[@id='secQstn']", data);
		
		return this;
	}
	
	public FtrSignUpPage enterSecAnswer(String data) {
		
		enterByXpath("//input[@id='secAnswer']", data);
		
		return this;
	}
	
	public FtrSignUpPage enterDob(String data) {
		
		enterByXpath("//input[@id='dateOfBirth']", data);
		
		return this;
	}
	
	public FtrSignUpPage clickOnDate() {
		
		clickByXpath("//a[text()='21']");
		
		return this;
		
	}
	
	public FtrSignUpPage clickOngender() {
		
		clickByXpath("//input[@id='gender1']");
		
		return this;
		
	}
	
	public FtrSignUpPage clickMaritalStatus() {
		
		clickByXpath("//input[@id='maritalStatus1']");
		
		return this;
		
	}
	
	public FtrSignUpPage enterEmail(String data) {
		
		enterByXpath("//input[@id='email']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage occupation(String data) {
		
		selectVisibileTextByXpath("//select[@id='occupation']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterFirstName(String data) {
		
		enterByXpath("//input[@id='fname']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterMiddleName(String data) {
		
		enterByXpath("//input[@id='mname']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterLastName(String data) {
		
		enterByXpath("//input[@id='lname']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage nationality(String data) {
		
		selectVisibileTextByXpath("//select[@id='natinality']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterFlatNo(String data) {
		
		enterByXpath("//input[@id='flatNo']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterStreetName(String data) {
		
		enterByXpath("//input[@id='street']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterArea(String data) {
		
		enterByXpath("//input[@id='area']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage country(String data) {
		
		selectVisibileTextByXpath("//select[@id='country']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterMobileNo(String data) {
		
		enterByXpath("//input[@id='mobile']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterPincode(String data) {
		
		enterByXpath("//input[@id='pincode']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterTab() {
		tab();
		return this;
	}
	
	public FtrSignUpPage city(String data) {
		
		selectVisibileTextByXpath("//select[@id='city']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage state(String data) {
		
		selectVisibileTextByXpath("//select[@id='state']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage postOffice(String data) {
		
		selectVisibileTextByXpath("//select[@id='postOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage scrollPageDown() {
		
		pageDown();
		
		return this;
	}
	
	public  FtrSignUpPage waitTime() {
		
		waitProperty(2000);
		return this ;
		
		
	}
	public FtrSignUpPage clickSameAddress() {
		
		clickByXpath("//input[@id='sameAddresses1']");
		
		return this;
		
	}
	
	public FtrSignUpPage enterOfficeFlatNo(String data) {
		
		enterByXpath("//input[@id='flatNoOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterOfficeStreetName(String data) {
		
		enterByXpath("//input[@id='streetOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterOfficeArea(String data) {
		
		enterByXpath("//input[@id='areaOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage officeCountry(String data) {
		
		selectVisibileTextByXpath("//select[@id='countryOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterOfficeMobileNo(String data) {
		
		enterByXpath("//input[@id='mobileOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage enterOfficePincode(String data) {
		
		enterByXpath("//input[@id='pincodeOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage officeCity(String data) {
		
		selectVisibileTextByXpath("//select[@id='cityOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage officeState(String data) {
		
		selectVisibileTextByXpath("//select[@id='stateOffice']", data);
		
		return this;
		
	}
	
	public FtrSignUpPage officePostOffice(String data) {
		
		selectVisibileTextByXpath("//select[@id='postOfficeOffice']", data);
		
		return this;
		
	}

	}



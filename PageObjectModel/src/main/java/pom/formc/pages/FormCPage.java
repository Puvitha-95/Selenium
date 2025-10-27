package pom.formc.pages;

import pom.irctc.pages.HomePage;
import wrappers.GenericWrappers;

public class FormCPage extends GenericWrappers{
	
	/*
	 * public FormCPage openBrowser(String browser, String url) {
	 * 
	 * invokeApp("chrome", "https://indianfrro.gov.in/frro/FormC/menuuserreg.jsp");
	 * 
	 * return this; }
	 */
	
	public FormCPage clickOnSignUp() {
		
		clickByXpath("//a[text()='Sign Up (Registration)']");
		
		return this;
		
	} 
	
	public FormCPage enterUserId(String data) {
		
		enterByXpath("//input[@id='u_id']", data);
		
		return this;
		
	}
	
	public FormCPage enterPassword(String data) {
		
		enterByXpath("//input[@id='u_pwd']", data);
		
		return this;
		
	}
	
	public FormCPage enterConfirmPassword(String data) {
		
		enterByXpath("//input[@id='u_repwd']", data);
		
		return this;
		
	}
	
	public FormCPage selectSecQues(String data) {
		
		selectVisibileTextByXpath("//select[@id='u_secques']", data);
		
		return this;
		
	}
	
	public FormCPage enterSecAnswer(String data) {
		
		enterByXpath("//input[@id='u_secans']", data);
		
		return this;
		
	}
	
	public FormCPage enterName(String data) {
		
		enterByXpath("//input[@id='u_name']", data);
		
		return this;
		
	}
	
	public FormCPage selectGender(String data) {
		
		selectVisibileTextByXpath("//select[@id='u_gender']", data);
		
		return this;
		
	}
	
	public FormCPage enterDOB(String data) {
		
		enterByXpath("//input[@id='u_dob']", data);
		
		return this;
		
	}
	
	public FormCPage enterDesignation(String data) {
		
		enterByXpath("//input[@id='u_designation']", data);
		
		return this;
		
	}
	
	public FormCPage enterEmail(String data) {
		
		enterByXpath("//input[@id='u_emailid']", data);
		
		return this;
		
	}
	
	public FormCPage enterMobile(String data) {
		
		enterByXpath("//input[@id='u_mobile']", data);
		
		return this;
		
	}
	
	public FormCPage enterPhone(String data) {
		
		enterByXpath("//input[@id='u_phone']", data);
		
		return this;
		
	}
	
	public FormCPage selectNationality(String data) {
		
		selectVisibileTextByXpath("//select[@id='u_nationality']", data);
		
		return this;
		
	}
	
	public FormCPage enterHouseName(String data) {
		
		enterByXpath("//input[@id='name']", data);
		
		return this;
		
	}
	
	public FormCPage enterCapacity(String data) {
		
		enterByXpath("//input[@id='capacity']", data);
		
		return this;
		
	}
	
	public FormCPage enterAddress(String data) {
		
		enterByXpath("//textarea[@id='address']", data);
		
		return this;
		
	}
	
	public FormCPage selectState(String data) {
		
		selectVisibileTextByXpath("//select[@id='state']", data);
		
		return this;
		
	}
	public  FormCPage waitTime() {
		
		waitProperty(2000);
		return this ;
		
		
	}
	
	public FormCPage selectCity(String data) {
		
		selectVisibileTextByXpath("//select[@id='city_distr']", data);
		
		return this;
		
	}
	
	
	
	public FormCPage selectFerrodata(String data) {
		
		selectVisibileTextByXpath("//select[@id='frrodata']", data);
		
		return this;
		
	}
	
	public FormCPage selectAccomodation(String data) {
		
		selectVisibileTextByXpath("//*[@id='acco_type']", data);
		
		return this;
		
	}
	
	public FormCPage selectGrade(String data) {
		
		selectVisibileTextByXpath("//select[@id='star_rat']", data);
		
		return this;
		
	}
	
	public FormCPage enterEmailId(String data) {
		
		enterByXpath("//input[@id='email']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuesthouseMobile(String data) {
		
		enterByXpath("//input[@id='mcontact']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuesthousePhone(String data) {
		
		enterByXpath("//input[@id='contact']", data);
		
		return this;
		
	}
	
	public FormCPage enterFirstGuestName(String data) {
		
		enterByXpath("//input[@name='name_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterFirstGuestAddress(String data) {
		
		enterByXpath("//input[@name='address_o']", data);
		
		return this;
		
	}
	
	public FormCPage selectFirstGuestState(String data) {
		
		selectVisibileTextByXpath("//select[@id='state_o']", data);
		
		return this;
		
	}
	
	public FormCPage selectFirstGuestCity(String data) {
		
		selectVisibileTextByXpath("//select[@id='citydistr_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterFirstGuestEmailID(String data) {
		
		enterByXpath("//input[@name='emailid_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterFirstGuestPhoneNo(String data) {
		
		enterByXpath("//input[@name='phoneno_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterFirstGuestMobile(String data) {
		
		enterByXpath("//input[@name='mobile_o']", data);
		
		return this;
		
	}
	
	public FormCPage clickOnAdd() {
		
		clickByXpath("//input[@name='add']");
		
		return this;
		
	} 
	
	public FormCPage enterGuestName2(String data) {
		
		enterByXpath("//input[@name='name_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuestAddress2(String data) {
		
		enterByXpath("//input[@name='address_o']", data);
		
		return this;
		
	}
	
	public FormCPage selectGuestState2(String data) {
		
		selectVisibileTextByXpath("//select[@id='state_o']", data);
		
		return this;
		
	}
	
	public FormCPage selectGuestCity2(String data) {
		
		selectVisibileTextByXpath("//select[@id='citydistr_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuestEmailID2(String data) {
		
		enterByXpath("//input[@name='emailid_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuestPhoneNo2(String data) {
		
		enterByXpath("//input[@name='phoneno_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuestMobile2(String data) {
		
		enterByXpath("//input[@name='mobile_o']", data);
		
		return this;
		
	}
	
	public FormCPage clickOnAdd1() {
		
		clickByXpath("//input[@name='add']");
		
		return this;
		
	} 
	
	public FormCPage enterGuestName3(String data) {
		
		enterByXpath("//input[@name='name_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuestAddress3(String data) {
		
		enterByXpath("//input[@name='address_o']", data);
		
		return this;
		
	}
	
	public FormCPage selectGuestState3(String data) {
		
		selectVisibileTextByXpath("//select[@id='state_o']", data);
		
		return this;
		
	}
	
	public FormCPage selectGuestCity3(String data) {
		
		selectVisibileTextByXpath("//select[@id='citydistr_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuestEmailID3(String data) {
		
		enterByXpath("//input[@name='emailid_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuestPhoneNo3(String data) {
		
		enterByXpath("//input[@name='phoneno_o']", data);
		
		return this;
		
	}
	
	public FormCPage enterGuestMobile3(String data) {
		
		enterByXpath("//input[@name='mobile_o']", data);
		
		return this;
		
	}
	
	public FormCPage clickOnAdd2() {
		
		clickByXpath("//input[@name='add']");
		
		return this;
		
	} 
	
	

}


package pom.irctc.testcasess;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pom.irctc.pages.HomePage;
import wrappers.ProjectWrappers;

public class TC002 extends ProjectWrappers{
	
	@BeforeClass
	public  void beforeClass() {
		testCaseName="TC002";
		testCaseDescription="To verify the IRCTC registration page ";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://www.irctc.co.in/nget/train-search";
	}
		
	
	@Test

	public void bookCoach() {
		
	 new HomePage()
	 .acceptOk()
	 .waitTime()
	.mouseHoverOnHolidays()
	.mouseHoverOnStays()
	.clickOnLounge()
	.switchWindow()
	.clickOnSidebar()
	.clickOnBookYrCoach()
	.switchWindow()
	.clickOnSignup()
	.enterUserID("Pavithra_234")
	.enterPasssord("Qwerty123")
	.enterConfirmPassword("Qwerty123")
	.securityQues("What was the name of your first school?")
	.enterSecAnswer("SSM")
	.enterDob("21/02/1995")
	.clickOnDate()
	.clickOngender()
	.clickMaritalStatus()
	.enterEmail("puvi@gmail.com")
	.occupation("Professional")
	.enterFirstName("Harriet")
	.enterMiddleName("Puvitha")
	.enterLastName("Edwin")
	.nationality("Indian")
	.enterFlatNo("234")
	.enterStreetName("Anna nagr")
	.enterArea("Krpalayam")
	.country("India")
	.enterMobileNo("9597870518")
	.enterPincode("638301")
	.enterTab()
	.city("Erode")
	.state("TAMIL NADU")
	.postOffice("Bhavani H.O")
	.scrollPageDown()
	.waitTime()
	.clickSameAddress()
	.enterOfficeFlatNo("34")
	.enterOfficeStreetName("Sakthi Nagar")
	.enterOfficeArea("RKV Road")
	.officeCountry("India")
	.enterOfficeMobileNo("7894561235")
	.enterOfficePincode("638001")
	.enterTab()
	.officeCity("Erode")
	.officeState("TAMIL NADU")
	.officePostOffice("Erode H.O");
		
	}

	
}

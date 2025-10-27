package pom.irctc.testcasess;


import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pom.irctc.pages.HomePage;
import wrappers.ProjectWrappers;

public class TC005 extends ProjectWrappers {
	
	@BeforeClass
	public  void beforeClass() {
		testCaseName="TC005";
		testCaseDescription="To verify the IRCTC registration page ";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://www.irctc.co.in/nget/train-search";
	}
		
	
	@Test
	
	public void gstValidation() {
		
		new HomePage()
		.acceptOk()
		.waitTime()
		.mouseHoverOnHolidays()
		.mouseHoverOnStays()
		.clickOnLounge()
		.switchWindow()
		.clickOnHotelsgst()
		.switchWindow()
		.clickOnLogin()
		.waitTime()
		.clickOnGuestUser()
		.waitTime()
		.enterEmail("puvi@gmail.com")
		.enterMobile("9586235645")
		.waitTime()
		.clickOnSignUp()
		.waitTime()
		.clickInputBox()
		.waitTime()
		.clickInput()
		.waitTime()
		.selectDestination()
		.selectCheckIn()
		.selectCheckOut()
		.selectRoom("1")
		.selectAdult("3")
		.clickOnDone()
		.clickOnSearch()
		.clickOnFirstHotel()
		.waitTime()
		.switchWindow()
		.clickOnBookHotels()
		.selectTitle("Mrs")
		.enterFirstName("Harriet")
		.enterLasttName("Puvitha")
		.selectState("TAMIL NADU")
		.enterMobileNo("9568235632")
		.enterEmailId("puvi@gmail.com")
		.selectGst("Yes")
		.enterGstNum("45689")
		.enterCompanyName("NuroPipes")
		.enterCompanyAddress("Coimbatore")
		.clickOnMakePayment()
		.verifyError("Please Enter Valid GST Number");
	}

}

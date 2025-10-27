package pom.irctc.testcasess;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import pom.irctc.pages.HomePage;
import wrappers.ProjectWrappers;


public class TC004 extends ProjectWrappers {
	
	@BeforeClass
	public  void beforeClass() {
		testCaseName="TC004";
		testCaseDescription="To verify the IRCTC OTP Validation ";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://www.irctc.co.in/nget/train-search";
	}
		
	
	@Test
	
	public void otpValidation() {
		
		new HomePage()
		.acceptOk()
		.waitTime()
		.mouseHoverOnHolidays()
		.mouseHoverOnStays()
		.clickOnLounge()
		.switchWindow()
		.clickOnHotels()
		.switchWindow()
		.clickOnLogin()
		.waitTime()
		.clickOnGuestUser()
		.waitTime()
		.enterEmail("puvi@gmail.com") 
		.enterMobile("8974561236")
		.waitTime()
		.clickOnLoginn()
		.waitTime()
		.ClickInputBox()
		.waitTime()
		.ClickInput()
		.waitTime()
		.selectDestination("Mumbai ")
		.waitTime()
		.selectCheckInDate()
		.selectCheckIn("October")
		.clickOnDate("11")
		.selectCheckOut("29")
		.clickOnOutDate()
		.selectRoom("1")
		.selectAdult("3")
		.clickOnDone()
		.clickOnSearch()
		.clickOnFirstHotel()
		//.switchWindow()
		.clickOnBookHotels()
		.clickCloseButton()
		.selectTitle("Mrs")
		.enterFirstName("Puvitha")
		.enterLasttName("Harriet")
		.selectState("TAMIL NADU")
		.enterMobileNo("7894561236")
		.enterEmailId("Harry@gmail.com") 
		.selectGst("No")
		.clickOnMakePayment()
		.clickOnVerifyOtp()
		.verifyOtpText("OTP is required.");
			
			
		}


	 
		
	}



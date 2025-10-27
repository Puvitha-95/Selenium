package pom.irctc.testcasess;

import pom.irctc.pages.HomePage;

public class TC003 {
	
	public void charter() {
		
		new HomePage()
		.mouseHoverOnHolidays().mouseHoverOnStays().clickOnLounge().clickOnSidebar().clickOnCharter().clickOnEnquiryTab()
		.enterName("")
		.enterOrganization("")
		.enterAddress("")
		.enterMobile("")
		.enterEmail("")
		.requestFor("")
		.enterOriginStation("")
		.enterDestination("")
		.checkInnDate()
		.checkOuttDate()
		.enterDurationPeriod("")
		.enterCoachDetails("")
		.enterNoOfPassengers("")
		.enterCharterPurpose("")
		.enterServices("")
		.clickButton();
		}

}

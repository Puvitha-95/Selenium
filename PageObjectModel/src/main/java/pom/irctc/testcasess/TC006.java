package pom.irctc.testcasess;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pom.formc.pages.FormCPage;
import wrappers.ProjectWrappers;

public class TC006 extends ProjectWrappers {
	
	
	
	@BeforeClass
	public  void beforeClass() {
		testCaseName="TC006";
		testCaseDescription="To verify the Form C page ";
		category="Functional";
		author="Puvitha";
		browserName="chrome";
		url="https://indianfrro.gov.in/frro/FormC/menuuserreg.jsp";
		
	}
	@Test
	public void formc() {
		
		new FormCPage()
		.clickOnSignUp()
		.enterUserId("Harriet21")
		.enterPassword("Qwerty12")
		.enterConfirmPassword("Qwerty12")
		.selectSecQues("What is the name of the street where you grew up?")
		.enterSecAnswer("SakthiNagar")
		.enterName("Harriet")
		.selectGender("Female")
		.enterDOB("21/02/1995")
		.enterDesignation("system engineer")
		.enterEmail("sherwin@gmail.com")
		.enterMobile("8596784512")
		.enterPhone("7845129632")
		.selectNationality("INDIA")
		.enterHouseName("EHP appartments")
		.enterCapacity("20")
		.enterAddress("56 A anna nagar chennai")
		.selectState("TAMIL NADU")  
		.waitTime()
		.selectCity("CHENNAI")
		.waitTime()
		.selectFerrodata("FRRO Chennai")
		.selectAccomodation("Service Apartment")
		.selectGrade("Three Star")
		.enterEmailId("ehp@gmail.com")
		.enterGuesthouseMobile("7545865412")
		.enterGuesthousePhone("8596457812")
		.enterFirstGuestName("Ram")
		.enterFirstGuestAddress("456 sakthi nagar, chennai")
		.selectFirstGuestState("TAMIL NADU")
		.waitTime()
		.selectFirstGuestCity("CHENNAI")
		.enterFirstGuestEmailID("ram@gmail.com")
		.enterFirstGuestPhoneNo("8545129656")
		.enterFirstGuestMobile("8596458562")
		.clickOnAdd()
		.waitTime().enterGuestName2("Kiran")
		.enterGuestAddress2("34/23 anna salai, Chennai")
		.selectGuestState2("TAMIL NADU")
		.waitTime()
		.selectGuestCity2("ERODE")
		.enterGuestEmailID2("kiran@gmail.com")
		.enterGuestPhoneNo2("9598653256")
		.enterGuestMobile2("9684785156")
		.clickOnAdd()
		.enterGuestName3("Sangeetha")
		.enterGuestAddress3("4567,Bharathi Nagar, Chennai")
		.selectGuestState3("TAMIL NADU")
		.waitTime()
		.selectGuestCity3("CHENNAI")
		.enterGuestEmailID3("sangeetha@gmail.com")
		.enterGuestPhoneNo3("8594865625")
		.enterGuestMobile3("7485965965")
		.clickOnAdd();
		
		
	}

}

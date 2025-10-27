package pom.irctc.pages;

import javax.xml.datatype.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import wrappers.GenericWrappers;

public class HotelPage extends GenericWrappers {
	
	public HotelPage clickOnLogin() {
		
		clickByXpath("//a[text()='Login ']");
		
		return this;
		
	}
	
	public HotelPage clickOnGuestUser() {
		
		clickByXpath("//a[@id='GuestUser-tab']");
		
		return this;
		
	}
	
	public HotelPage enterEmail(String data) {
		
		enterByXpath("//input[@placeholder='Enter Email']", data);
		
		return this;
		
	}
	
	public HotelPage enterMobile(String data) {
		
		enterByXpath("//input[@placeholder='Enter Mobile Number']", data);
		
		return this;
		
	}
	
	public HotelPage clickOnLoginn() {
		
		clickByXpath("(//button[text()='Login'])[2]");
		
		return this;
		
	}
	
	public HotelPage ClickInputBox() {
		
		clickByXpath("//input[@id='inputbox']");
		
		return this;
		
	}
	
	public HotelPage ClickInput() {
		
		clickByXpath("(//div[@id='autofillId']");
		
		return this;
	}
	
//	public HotelPage selectDestination() {
//		
//		clickByXpath("//ul//li//p[contains(text(), 'Delhi')]");
//		
//		return this;
//		
//	}
	
	public HotelPage selectDestination(String city) {
	    clickByXpath("//ul//li//a[.//p[contains(., '" + city + "')]]");
	    return this;
	}
	
	public HotelPage selectCheckInDate() {
		clickByXpath("//input[@placeholder='Check-in Date']");
		return this;
	}
	
	public HotelPage selectCheckIn(String month) {
	    clickByXpath("//table[@class='months']//td//span[text()='" + month + "']");
	    return this;
	}
	
//	public HotelPage selectCheckIn(String data) {
//		
//		enterByXpath("//input[@type='text']",data);
//		
//		return this;
//		
//	}
//	public HotelPage clickOnDate() {
//		
//		clickByXpath("//span[text()='24']");
//		
//		return this;
//		
//	}
	
	public HotelPage clickOnDate(String day) {
	    clickByXpath("//div[@class='bs-datepicker-body']//td//span[text()='" + day + "']");
	    return this;
	}
	
	public HotelPage selectCheckOut(String data) {
		
		enterByXpath("//input[@placeholder='Check-out Date']",data);
		
		return this;
		
	}
	public HotelPage clickOnOutDate() {
		
		clickByXpath("//span[text()='26']");
		
		return this;
		
	}
	
	public HotelPage selectRoom(String data) {
		
		selectVisibileTextByXpath("//input[@type='text']", data);
		
		return this;
		
	}
	
	public HotelPage selectAdult(String data) {
		
		selectVisibileTextByXpath("//input[@type='text']", data);
		
		return this;
		
	}
	
	public HotelPage clickOnDone() {
		
		clickByXpath("//button[text()='Done']");
		
		return this;
		
	}
	
	public HotelPage clickOnSearch() {
		
		clickByXpath("//button[text()='Search Hot elPage']");
		
		return this;
		
	}
	
	public OtpValidation clickOnFirstHotel() {
		
		clickByXpath("//div[@id='hotelContainer']//div[@class='HotelListBoxMain ng-star-inserted'][1]");
		
		return new OtpValidation();
		
	}
	
//    public OtpValidation clickOnBookHotels() {
//		
//		clickByXpath("//a[text()='Continue to Book']");
//		
//		return new OtpValidation() ;
//	}

	
	public HotelPage switchWindow() {
		switchToLastWindow();
		return this;
	}

	public HotelPage waitTime() {
		waitProperty(4000);
		
		return this;
	}
	
	
	
	
	
	
	
	
	
	
	
}

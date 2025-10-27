package pom.irctc.pages;

import wrappers.GenericWrappers;

public class BookHotelsGSt extends GenericWrappers {
	
	
		
		public BookHotelsGSt clickOnLogin() {
			
			clickByXpath("//a[text()='Login ']");
			
			return this;
			
		}
		
		public BookHotelsGSt clickOnGuestUser() {
			
			clickByXpath("//a[@id='GuestUser-tab']");
			
			return this;
			
		}
		
		public BookHotelsGSt enterEmail(String data) {
			
			enterByXpath("//input[@placeholder='Enter Email']", data);
			
			return this;
			
		}
		
		public BookHotelsGSt enterMobile(String data) {
			
			enterByXpath("//input[@placeholder='Enter Mobile Number']", data);
			
			return this;
			
		}
		
		public BookHotelsGSt clickOnSignUp() {
			
			clickByXpath("(//button[text()='Login'])[2]");
			
			return this;
			
		}
		
		public BookHotelsGSt clickInputBox() {
			
			clickByXpath("//input[@id='inputbox']");
			
			return this;
			
		}
		
		public BookHotelsGSt clickInput() {
			clickByXpath("//div[@id='autofillId']");
			return this;
		}
		
		public BookHotelsGSt selectDestination() {
			
			clickByXpath("//ul/li//p[contains(text(), 'Mumbai ')]");
			
			return this;
			
		}
		
		public BookHotelsGSt selectCheckIn() {
			
			clickByXpath("//input[@type='text']//following::span[text()='24']");
			
			return this;
			
		}
		
		public BookHotelsGSt selectCheckOut() {
			
			clickByXpath("//input[@placeholder='Check-out Date']//following::span[text()='26']");
			
			return this;
			
		}
		
		public BookHotelsGSt selectRoom(String data) {
			
			selectVisibileTextByXpath("//input[@type='text']//following::li[@class='Rooms']//select//option[@value='1']", data);
			
			return this;
			
		}
		
		public BookHotelsGSt selectAdult(String data) {
			
			selectVisibileTextByXpath("//input[@type='text']//following::li[@class='Adults']//select//option[@value='3']", data);
			
			return this;
			
		}
		
		public BookHotelsGSt clickOnDone() {
			
			clickByXpath("//button[text()='Done']");
			
			return this;
			
		}
		
		public BookHotelsGSt clickOnSearch() {
			
			clickByXpath("//button[text()='Search HotelPage']");
			
			return this;
			
		}
		
		public BookHotelsGSt clickOnFirstHotel() {
			
			clickByXpath("//div[@id='hotelContainer']//div[@class='HotelListBoxMain ng-star-inserted'][1]");
			
			return this;
			
		}
		
	    public GstValidation clickOnBookHotels() {
			
			clickByXpath("//a[text()='Continue to Book']");
			
			return new GstValidation() ;
		}

		public BookHotelsGSt switchWindow() {
			
			switchToLastWindow();
			
			return this;
		}
		
		public BookHotelsGSt waitTime() {
			waitProperty(3000);
			
			return this;
		}
		
		
	}


 

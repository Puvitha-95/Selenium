package pom.irctc.pages;

import wrappers.GenericWrappers;

public class AccommodationPage extends GenericWrappers{
	
	public  AccommodationPage waitTime() {
		
		waitProperty(4000);
		
		return this ;
		
		
	}
	
	public AccommodationPage clickOnSidebar() {
		
		System.out.println("Trying to click sidebar...");
	    waitTime(); // or WebDriverWait if available
	    clickByXpath("//li[a[@id='sidebarCollapse']]");
	    System.out.println("Clicked sidebar.");
		return this;
	}
	
	public FtrPage clickOnBookYrCoach() {
		
		clickByXpath("//a[text()='Book Your Coach/Train']");
		
		return new FtrPage();
		
	}
	
	public Charter clickOnCharter() {
		
		clickByXpath("//a[text()='Charter']");
		
		return new Charter();
		
	}
	
	public HotelPage clickOnHotels() {
		
		clickByXpath("//a[@target='_blank']//span[text()='Hotels']");
		
		return new HotelPage() ;
	}
	
	public BookHotelsGSt clickOnHotelsgst() {
		
		clickByXpath("//a[@target='_blank']//span[text()='Hotels']");
		
		return new BookHotelsGSt() ;
	}

	public AccommodationPage click() {
		
		return this;
	}

	public AccommodationPage switchWindow() {
		
		switchToLastWindow();
		
		return this;
	}
	
	

}

 package pom.irctc.pages;


import wrappers.GenericWrappers;

public class HomePage extends GenericWrappers{
	
	public HomePage openBroswer(String browser, String url) {
		
		invokeApp("chrome", "https://www.irctc.co.in/nget/train-search");
		
		return this;
	}
	
	public HomePage acceptOk() {
		
	        clickByXpath("//button[text()='OK']");
	    
		return this;
		
	}
	
	
	public RegistrationPage clickOnRegister() {
		
		clickByXpath("//a[text()=' REGISTER ']");
				
		
		return new RegistrationPage();
	}
	
	public  HomePage waitTime() {
		
		waitProperty(1000);
		return this ;
		
		
	}
	
	public HomePage mouseHoverOnHolidays() {
		
		mouseHoverByXpath("//a[text()=' HOLIDAYS ']");
		
		return this;
	}
	
	
	
	
	public HomePage mouseHoverOnStays() {
		
		//mouseHoverByXpath("//label[@class='toggle']//following::span[text()='Stays']");
		
		//mouseHoverByXpath("//label[@class='toggle']/following-sibling::span[text()='Stays']");
		
		//mouseHoverByXpath("//label[@class='toggle']//span[text()='Stays']");
		
		mouseHoverByXpath("//span[text()='Stays']");
		
		

		
		return this;
	}
	 
	public AccommodationPage clickOnLounge() {
		
		clickByXpath("//span[text()='Lounge']");
		
		return new AccommodationPage();
		
	}
	
//	public AccommodationPage switchWindow() {
//		
//		switchToLastWindow();
//		
//		return new AccommodationPage();
//	}

	
	

}

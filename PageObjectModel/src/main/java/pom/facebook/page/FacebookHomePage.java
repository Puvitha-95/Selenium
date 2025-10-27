package pom.facebook.page;

import pom.formc.pages.FormCPage;
import wrappers.GenericWrappers;

public class FacebookHomePage extends GenericWrappers {
	
	
 
	public CreateAccountPage clickOnCreateAccount() {
		
		clickByXpath("//a[text() = 'Create new account']");
		
		return new CreateAccountPage();
		
	}
	public  FacebookHomePage waitTime() {
		
		waitProperty(2000);
		return this ;
		
		
	}
}

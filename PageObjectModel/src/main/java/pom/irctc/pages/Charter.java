package pom.irctc.pages;

import wrappers.GenericWrappers;

public class Charter extends GenericWrappers  {
	
	public EnquiryForm clickOnEnquiryTab() {
		
		clickByXpath("//a[@id='enquiry-tab']");
		
		return new EnquiryForm();
		
	}
	
	

	
	
	
	

}

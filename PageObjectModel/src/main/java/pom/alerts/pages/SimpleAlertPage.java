package pom.alerts.pages;

import wrappers.GenericWrappers;

public class SimpleAlertPage extends GenericWrappers {
	
//	public SimpleAlertPage openBrowser(String browser , String url) {
//		
//		invokeApp("chrome", "https://www.w3schools.com/js/tryit.asp?filename=tryjs_alert");
//		
//		return this;
//	}
	
	public SimpleAlertPage switchTOframe() {
		
		switchToFrameByXpath("//iframe[@id ='iframeResult']");
		
		return this;
		
	}
	
	public SimpleAlertPage clickOnTry() {
		
		clickByXpath("//button[text() ='Try it']");
		
		return this;
	}
	
    public SimpleAlertPage getText() {
		
		getAlertText();
		
		return this;
	}
	
    public SimpleAlertPage accept() {
		
		acceptAlert();
		
		return this;
		
	}
    
    public SimpleAlertPage switchwindown() {
    	
    	switchToDefaultWindow();
    	
    	return this;
    
    }
    
    public HomeAlertPage clickOnhome() {
    	
    	clickByXpath("//a[@id = 'tryhome']");
    	
    	return new HomeAlertPage();
    	
    }

}

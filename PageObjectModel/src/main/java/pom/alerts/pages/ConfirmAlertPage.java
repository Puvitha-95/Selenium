package pom.alerts.pages;

import wrappers.GenericWrappers;

public class ConfirmAlertPage extends GenericWrappers{
	
public ConfirmAlertPage invoke(String browser, String url) {
		
		invokeApp("chrome", "https://www.w3schools.com/js/tryit.asp?filename=tryjs_confirm");
		
		return this;
	}
	
	public ConfirmAlertPage switchToFrame1() {
		
		switchToFrameByXpath("//iframe[@id ='iframeResult']");
		
		return this;
		
	}
	
	public ConfirmAlertPage clickOnTry() {
		
		clickByXpath("//button[text() ='Try it']");
		
		return this;
	}
	
	
    public ConfirmAlertPage getText() {
		
		getAlertText();
		
		return this;
	}
	
    public ConfirmAlertPage accept() {
		
		acceptAlert();
		
		return this;
		
	}
	
    public ConfirmAlertPage verifyText(String text) {
    	
    	verifyTextByXpath("//p[@id = 'demo']", text);
    	
    	return this;
    }
    
    public ConfirmAlertPage refreshPage() {
		
		refresh();
		
		return this;
		
	}
    public ConfirmAlertPage switchToFrame2() {
		
		switchToFrameByXpath("//iframe[@id ='iframeResult']");
		
		return this;
		
	}
    
   
	
	public ConfirmAlertPage clickTry() {
		
		clickByXpath("//button[text() ='Try it']");
		
		return this;
	}
	
	
    public ConfirmAlertPage getText1() {
		
		getAlertText();
		
		return this;
	}
    
    public ConfirmAlertPage dismiss() {
    	
    	dismissAlert();
    	
    	return this;
    }
    public ConfirmAlertPage verifyText1(String text) {
    	
    	verifyTextByXpath("//p[@id = 'demo']", text);
    	
    	return this;
    }
    
    
    public ConfirmAlertPage switchwindown() {
    	
    	switchToDefaultWindow();
    	
    	return this;
    
    }
    
    public HomeAlertPage clickOnhome() {
    	
    	clickByXpath("//a[@id = 'tryhome']");
    	
    	return new HomeAlertPage();
    	
    }

}

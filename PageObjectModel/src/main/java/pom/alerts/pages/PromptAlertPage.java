package pom.alerts.pages;

import wrappers.GenericWrappers;

public class PromptAlertPage extends GenericWrappers {
	
    public PromptAlertPage invoke(String browser, String url) {
		
		invokeApp("chrome", "https://www.w3schools.com/js/tryit.asp?filename=tryjs_prompt");
		
		return this;
	}
	
	public PromptAlertPage switchToFrame1() {
		
		switchToFrameByXpath("//iframe[@id ='iframeResult']");
		
		return this;
		
	}
	
	public PromptAlertPage clickOnTry() {
		
		clickByXpath("//button[text() ='Try it']");
		
		return this;
	}
	
	public PromptAlertPage sendText(String name) {
		
		sendTextToAlert(name);
		
		return this;
	}
	
    public PromptAlertPage getText() {
		
		getAlertText();
		
		return this;
	}
	
    public PromptAlertPage accept() {
		
		acceptAlert();
		
		return this;
		
	}
	
    public PromptAlertPage verifyText(String text) {
    	
    	verifyTextByXpath("//p[@id = 'demo']", text);
    	
    	return this;
    }
    
    public PromptAlertPage refreshPage() {
		
		refresh();
		
		return this;
		
	}
    
    public PromptAlertPage switchToframe2() {
		
		switchToFrameByXpath("//iframe[@id ='iframeResult']");
		
		return this;
		
	}
	
	public PromptAlertPage clickTry() {
		
		clickByXpath("//button[text() ='Try it']");
		
		return this;
	}
	
	public PromptAlertPage sendText1(String name1) {
		
		sendTextToAlert(name1);
		
		return this;
	}
	
    public PromptAlertPage getText1() {
		
		getAlertText();
		
		return this;
	}
    
    public PromptAlertPage dismiss() {
    	
    	dismissAlert();
    	
    	return this;
    }
    
    public PromptAlertPage verifyText1(String text1) {
    	
    	verifyTextByXpath("//p[@id = 'demo']", text1);
    	
    	return this;
    }
    
    public PromptAlertPage switchwindown() {
    	
    	switchToDefaultWindow();
    	
    	return this;
    
    }
    
    public HomeAlertPage clickOnhome() {
    	
    	clickByXpath("//a[@id = 'tryhome']");
    	
    	return new HomeAlertPage();
    	
    }

	
    
    
    

}

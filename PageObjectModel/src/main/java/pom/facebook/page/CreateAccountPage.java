package pom.facebook.page;

import wrappers.GenericWrappers;

public class CreateAccountPage extends GenericWrappers {
	
	 public CreateAccountPage enterFirstName(String data) {
		 //System.out.println("[DEBUG] First name received: " + data);
		 
		 enterByXpath("//input[@name = 'firstname']", data);
		 
		 return this;
	 }
	 
	 public CreateAccountPage enterLastName(String data) {
		 
		 enterByXpath("//input[@name = 'lastname']", data);
		 
		 return this;
		 
	 }
	 
	 public CreateAccountPage date(String value) {
		 
		 selectVisibileTextByXpath("//select[@id = 'day']", value);
		 
		return this; 
		 
	 }
	 
     public CreateAccountPage month(String value) {
		 
		 selectVisibileTextByXpath("//select[@id = 'month']", value);
		 
		return this; 
		 
	 }
     
     public CreateAccountPage year(String value) {
		 
		 selectVisibileTextByXpath("//select[@id = 'year']", value);
		 
		return this; 
		 
	 }
     
     public CreateAccountPage gender(String data) {
		 
		clickByXpath("//input[@id = 'sex'][1]");
		 
		return this; 
		 
	 }
     
    public CreateAccountPage enterEmail(String data) {
		 
		 enterByXpath("//input[@name= 'reg_email__']", data);
		 
		 return this;
		 
	 }
    
    public CreateAccountPage enterNewPassword(String data) {
		 
		 enterByXpath("//input[@name= 'reg_passwd__']", data);
		 
		 return this;
		 
	 }
  

}

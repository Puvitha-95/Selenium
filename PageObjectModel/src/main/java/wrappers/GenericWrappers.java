package wrappers;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.ElementNotSelectableException;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.SessionNotCreatedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

import utils.Reporting;

public class GenericWrappers extends Reporting implements Wrappers  {
	
	 public static RemoteWebDriver driver;
	private Keys tab;
	


	@Override
	public void invokeApp(String browser, String url) {
		// TODO Auto-generated method stub
		
		try {
			if(browser.equalsIgnoreCase("chrome")) {
				System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
				 driver = new ChromeDriver();
			}
			else if(browser.equalsIgnoreCase("Firefox")){
				System.setProperty("webdriver.gecko.driver","./drivers/geckodriver.exe");
				 driver = new FirefoxDriver();
			}
			else if(browser.equalsIgnoreCase("IE")) {
				System.setProperty("webdriver.ie.driver", "./drivers/IEDriverServer.exe");
				 driver = new InternetExplorerDriver();
			}
			
			driver.manage().window().maximize();
			
			driver.get(url);
			
			//System.out.println("The browser " +browser+ " is launched with the given url " +url +" successfully");
			
			reportStep("The browser " +browser+ " is launched with the given url " +url +" successfully", "pass");
			
		} catch (SessionNotCreatedException e) {
			
			//System.err.println("The browser " +browser+ "is not launched with the givern url due to session not created error");
			reportStep("The browser " +browser+ "is not launched with the givern url due to session not created error", "fail");
		}catch(InvalidArgumentException e) {
			//System.err.println("the browser " +browser+ " is not launched with the given url  "+url+" as it does not contain http/https");
			reportStep("The browser " +browser+ " is not launched with the given url  "+url+" as it does not contain http/https", "fail"); 
		}catch(WebDriverException e) {
			
			//System.err.println("The browser" +browser+ "is not launched with the given url "+url+"due to unknown error");
			reportStep("The browser" +browser+ "is not launched with the given url "+url+"due to unknown error", "fail");
		}
		
	}

	@Override
	public void enterById(String idValue, String data) {
		// TODO Auto-generated method stub
		
		try {
			driver.findElementById(idValue).sendKeys(data);
			
			//System.out.println("The ELement with id " +idValue+ " is entered with data "+data);
			reportStep("The ELement with id " +idValue+ " is entered with data "+data, "pass");
		}catch (NoSuchElementException e) {
			// TODO: handle exception
			//System.err.println("The eLement with id " +idValue+ " is not found in the DOM");
			reportStep("The eLement with id " +idValue+ " is not found in the DOM", "fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +idValue+ " is not visible in the alpplication");
			reportStep("The element with id " +idValue+ " is not visible in the alpplication", "fail");
		}catch (ElementNotInteractableException e) {
			// TODO: handle exception
			System.err.println("The Element with id " +idValue+ " is not interactable in the application");
			reportStep("The Element with id " +idValue+ " is not interactable in the application", "fail");
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +idValue+ " is not stable in the application");
			reportStep("The element with id " +idValue+ " is not stable in the application","fail");
		}catch(UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +idValue+ " is not entered with data" +data+ " due to unexpected alert");
			reportStep("The element with id " +idValue+ " is not entered with data" +data+ " due to unexpected alert", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +idValue+ " is not enetered with data" +data+ " due to unknown error");
			reportStep("The element with id " +idValue+ " is not enetered with data" +data+ " due to unknown error", "fail");
		} 
		
		
		
	}

	@Override
	public void enterByName(String nameValue, String data) {
		// TODO Auto-generated method stub
		try {
			driver.findElementByName(nameValue).sendKeys(data);
			
			//System.out.println("The ELement with name "+nameValue+ " is entered with data " +data);
			reportStep("The ELement with name "+nameValue+ " is entered with data " +data,"pass");
		}catch (NoSuchElementException e) {
			// TODO: handle exception
			//System.err.println("The Element with name " +nameValue+ " is not found in the DOM");
			reportStep("The Element with name " +nameValue+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with name " +nameValue+ " is not visibe in the application");
			reportStep("The Element with name " +nameValue+ " is not visibe in the application","fail");
		}catch(ElementNotInteractableException e) {
			//System.err.println("The Element with name " +nameValue+ " is not interectable in the application");
			reportStep("The Element with name " +nameValue+ " is not interectable in the application","fail");
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The Element with name "+nameValue+" is not stable in the application");
			reportStep("The Element with name "+nameValue+" is not stable in the application","fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The Element with name " +nameValue+ " is not entered with data " +data+ " due to unexpected alert");
			reportStep("The Element with name " +nameValue+ " is not entered with data " +data+ " due to unexpected alert","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The Element with name " +nameValue+ " is not enetered with data " +data+ " due to unknown error");
			reportStep("The Element with name " +nameValue+ " is not enetered with data " +data+ " due to unknown error","fail");
		}
	}
	

	@Override
	public void enterByXpath(String xpathValue, String data) {
		// TODO Auto-generated method stub
		
			try {
				driver.findElementByXPath(xpathValue).sendKeys(data);
				//System.out.println("The Element with xpath " +xpathValue+ " is entered with data " +data);
				reportStep("The Element with xpath " +xpathValue+ " is entered with data " +data,"pass");
			} catch (ElementNotVisibleException e) {
				// TODO Auto-generated catch block
				//System.err.println("The Element with xpathValue " +xpathValue+ " is not visibe in the application");
				reportStep("The Element with xpathValue " +xpathValue+ " is not visibe in the application","fail");
			}catch (ElementNotInteractableException e) {
				// TODO: handle exception
				//System.err.println("The Element with xpathVlaue " +xpathValue+ " is not interactable in the appplication");
				reportStep("The Element with xpathVlaue " +xpathValue+ " is not interactable in the appplication", "fail");
			}catch (NoSuchElementException e) {
				// TODO: handle exception
				//System.err.println("The Element with xpathValue " +xpathValue+ " is not found in the DOM");
				reportStep("The Element with xpathValue " +xpathValue+ " is not found in the DOM","fail");
			}catch (StaleElementReferenceException e) {
				// TODO: handle exception
				//System.err.println("The Element with the xpathValue " +xpathValue+ " is not stable in the application");
				reportStep("The Element with the xpathValue " +xpathValue+ " is not stable in the application","fail");
			}catch (UnhandledAlertException e) {
				// TODO: handle exception
				//System.err.println("The Element with the xpathValue " +xpathValue+" is not entered with data " +data+ " due to unexpected alert");
				reportStep("The Element with the xpathValue " +xpathValue+" is not entered with data " +data+ " due to unexpected alert","fail");
			}catch (WebDriverException e) {
				// TODO: handle exception
				//System.err.println("The Element with the xpathValue " +xpathValue+ " is not entered with data " +data+ " due to unknown error");
				reportStep("The Element with the xpathValue " +xpathValue+ " is not entered with data " +data+ " due to unknown error","fail");
			}
			
	}

	@Override
	public void verifyTitle(String title) {
		// TODO Auto-generated method stub
		try {
			String actualTitle= driver.getTitle();
			if(actualTitle.equals(title)) {
				//System.out.println("The title of the page actual title " +actualTitle+ " is matched with the expected title " +title);
				reportStep("The title of the page actual title " +actualTitle+ " is matched with the expected title " +title,"pass");
			}else {
				//System.out.println("The title of the page actual title " +actualTitle+ " is not matched with the expected title " +title);
				reportStep("The title of the page actual title " +actualTitle+ " is not matched with the expected title " +title,"fail");
			}
		} catch (WebDriverException e) {
			// TODO Auto-generated catch block
			//System.err.println("The title of the page " +title+ " is not verified due to unknown error");
			
			reportStep("The title of the page " +title+ " is not verified due to unknown error","fail");
		}
	}

	@Override
	public void verifyTextById(String id, String text) {
		// TODO Auto-generated method stub
		try {
			String actualText = driver.findElementById(id).getText();
			//System.out.println(actualText);
			reportStep(actualText, "pass");
			if(actualText.equals(text)) {
				//System.out.println("The actual text " +actualText+ " is matched with the expected text " +text);
				reportStep("The actual text " +actualText+ " is matched with the expected text " +text,"pass");
			}else {
				//System.out.println("The actual text " +actualText+ " is not matched with the expected text " +text);
				reportStep("The actual text " +actualText+ " is not matched with the expected text " +text,"fail");
			}
		} catch (NoSuchElementException e) {
			// TODO: handle exception
			//System.err.println("The Element with id " +id+ " is not found in the DOM");
			reportStep("The Element with id " +id+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with id " +id+ " is not visible in the appplication");
			reportStep("The Element with id " +id+ " is not visible in the appplication","fail");
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +id+ " is not stable in the application");
			reportStep("The element with id " +id+ " is not stable in the application","fail");
		}
		catch (WebDriverException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element with id " +id+ " is not verified due to unknown error");
			reportStep("The elemenet with id " +id+ " is not verified due to unknown error","fail");
		}
	}

	@Override
	public void verifyTextByXpath(String xpath, String text) {
		// TODO Auto-generated method stub
		try {
			String actualText = driver.findElementByXPath(xpath).getText();
			System.out.println(actualText);
			
			if(actualText.equals(text)) {
				//System.out.println("The actual text " +actualText+ " is matched with the expected text " +text);
				reportStep("The actual text " +actualText+ " is matched with the expected text " +text,"pass");
			}else {
				//System.out.println("The actual text " +actualText+ " is not mathched with the expected text " +text);
				reportStep("The actual text " +actualText+ " is not mathched with the expected text " +text,"fail");
			}
		}catch (NoSuchElementException e) {
			// TODO: handle exception
			//System.err.println("The element with xpath " +xpath+ " is not found in the DOM");
			reportStep("The ellement with xpath " +xpath+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element with xpath " +xpath+ " is not vissible in the application");
			reportStep("The element with xpath " +xpath+ " is not vissible in the application","fail");
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The element with xpath " +xpath+ " is not stable in the application");
			reportStep("The element with xpath " +xpath+ " is not stable in the application", "fail");
		}
		catch (WebDriverException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element with xpath " +text+ " in the page is not verified due to unknown error");
			reportStep("The element with xpath " +text+ " in the page is not verified due to unknown error","fail");
		}
	}

	@Override
	public void verifyTextContainsByXpath(String xpath, String text) {
		// TODO Auto-generated method stub
		try {
			String textContains = driver.findElementByXPath(xpath).getText();
			if(textContains.contains(text)) {
				//System.out.println("The text " +textContains+ " that contains in an expected text " +text);
				reportStep("The text " +textContains+ " that contains in an expected text " +text,"pass");
			}else {
				//System.out.println("The text " +textContains+ " that does not found as in expected text " +text);
				reportStep("The text " +textContains+ " that does not found as in expected text " +text,"fail");
			}
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The text element with xpath " +xpath+ " is not found in the DOM");
			reportStep("The text element with xpath " +xpath+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element with the xpath " +xpath+ " is not found in the appplication");
			reportStep("The element with the xpath " +xpath+ " is not found in the appplication","fail");
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The element with xpath " +xpath+ " is not stable in the application");
			reportStep("The element with xpath " +xpath+ " is not stable in the application","fail");
		}
		catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element with xpath " +xpath+ " in the page is not verified due to unknown error");
			reportStep("The element with xpath " +xpath+ " in the page is not verified due to unknown error","fail");
		}
	}

	@Override
	public void clickById(String id) {
		// TODO Auto-generated method stub
		try {
			driver.findElementById(id).click();
			//System.out.println("The Element with id " +id+ " is clicked");
			reportStep("The Element with id " +id+ " is clicked","pass");
		} catch (ElementClickInterceptedException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +id+ " is not clickable");
			reportStep("The element with id " +id+ " is not clickable","fail");
		}catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			///System.err.println("The element with id "+id+" is not found in the DOM");
			reportStep("The wlement with id "+id+" is not found in the DOM", "fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with id " +id+ " is not visible in the application");
			reportStep("The Element with id " +id+ " is not visible in the application","fail");
		}catch (ElementNotInteractableException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +id+ " is not intereacted with the application");
			reportStep("The element with id " +id+ " is not intereacted with the application","fail");
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +id+ " is not stable in the application");	
			reportStep("The element with id " +id+ " is not stable in the application","fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The element with the id " +id +" is not clicked due to unexpected alert");
			reportStep("The element with the id " +id +" is not clicked due to unexpected alert","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element with the id " +id+ " is not clicked due to unknown error");
			reportStep("The element with the id " +id+ " is not clicked due to unknown error","fail");
		}
	}

	@Override
	public void clickByClassName(String classVal) {
		// TODO Auto-generated method stub
		try {
			driver.findElementByClassName(classVal).click();
			//System.out.println("The Element with className " +classVal+ " is clicked");
			reportStep("The Eement with className " +classVal+ " is clicked","pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The Element with className " +classVal+ " is not found in the DOm");
			reportStep("The Element with className " +classVal+ " is not found in the DOm","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with className " +classVal+ " is not vissible in the application");
			reportStep("The Element with className " +classVal+ " is not vissible in the application","fail");
		}catch (ElementClickInterceptedException e) {
			// TODO: handle exception
			//System.err.println("The Element with className " +classVal+ " is not clickable in the application");
			reportStep("The Element with className " +classVal+ " is not clickable in the application","fail");
		}catch (ElementNotInteractableException e) {
			// TODO: handle exception
			//System.err.println("The Element with className " +classVal+ " is not interacted with the application");
			reportStep("The Element with className " +classVal+ " is not interacted with the application","fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The Element with the className " +classVal+ " is not clicked due to unexpected alert");
			reportStep("The Element with the className " +classVal+ " is not clicked due to unexpected alert","fail");
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The Element with className " +classVal+ " is not stable in the application");
			reportStep("The Eement with className " +classVal+ " is not stable in the application","fail");
		}
		catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The Element with the className " +classVal+ " is not clicked due to unknown error");
			reportStep("The Element with the className " +classVal+ " is not clicked due to unknown error","fail");
		}
	}

	@Override
	public void clickByName(String name) {
		// TODO Auto-generated method stub
		try {
			driver.findElementByName(name).click();
			//System.out.println("The Element with name " +name+ " is clicked");
			reportStep("The Element with name " +name+ " is clicked","pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The Element with name " +name+ " is not found in the DOM");
			
			reportStep("The Element with name " +name+ " is not found in the DOM","fail");
		}catch (ElementClickInterceptedException e) {
			// TODO: handle exception
			//System.err.println("The Element with name " +name+ " is not clickable in the application");
			reportStep("The Element with name " +name+ " is not clickable in the application","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with name " +name+ " is not vissible in the application");
			reportStep("The Element with name " +name+ " is not vissible in the application","fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The Element with name " +name+ " is not clicked due to unexpected alert");
			reportStep("The Element with name " +name+ " is not clicked due to unexpected alert","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The Element with the name " +name+ " is not clicked due to unknown error");
			reportStep("The Element with the name " +name+ " is not clicked due to unknown error","fail");
		}
	}

	@Override
	public void clickByLink(String name) {
		// TODO Auto-generated method stub
		try {
			driver.findElementByLinkText(name).click();
			//System.out.println("The Element with linkText " +name+ " is clicked");
			reportStep("The Element with linkText " +name+ " is clicked","pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The Element with the linkText " +name+ " is not in the DOM");
			reportStep("The Element with the linkText " +name+ " is not in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with linkText "+name+" is not visible in the application");
			reportStep("The Element with linkText "+name+" is not vissible in the application","fail");
		}catch (ElementClickInterceptedException e) {
			// TODO: handle exception
			//System.err.println("The Element with linktext " +name+ " is not clicked in the application");
			reportStep("The Element with linktext " +name+ " is not clicked in the application","fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The Element with linktext" +name+ " is not clicked due to unexpected alert");
			reportStep("The Element with linktext" +name+ " is not clicked due to unexpected alert","fail");
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The element with linktext " +name+ " is not stable in the application");
			reportStep("The element with linktext " +name+ " is not stable in the application","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The Element with linkText " +name+ "is not clicked due to unknown error");
			
			reportStep("The Element with linkText " +name+ "is not clicked due to unknown error","fail");
		}
		
	}

	@Override
	public void clickByLinkNoSnap(String name) {
		// TODO Auto-generated method stub
		try {
			driver.findElementByLinkText(name).click();
			//System.out.println("The Element with linkText " +name+ " is clicked");
			
			reportStep("The Element with linkText " +name+ " is clicked","pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The Element with the linkText " +name+ " is not found in the DOM");
			reportStep("The Element with the linkText " +name+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with the linkText "+name+" is not vissible in the application");
			reportStep("The Element with the linkText "+name+" is not vissible in the application","fail");
		}catch (ElementClickInterceptedException e) {
			// TODO: handle exception
			//System.err.println("The Element with the linktext " +name+ " is not clicked in the application");
			reportStep("The Element with the linktext " +name+ " is not clicked in the application","fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The Element with linkText " +name+ " is not clicked due to unexpected alert");
			reportStep("The Element with linkText " +name+ " is not clicked due to unexpected alert","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The Element with linkText " +name+ " is not clicked due to unknown error");
			reportStep("The Element with linkText " +name+ " is not clicked due to unknown error","fail");
		}
	}

	@Override
	public void clickByXpath(String xpathVal) {
		// TODO Auto-generated method stub
		try {
			driver.findElementByXPath(xpathVal).click();
			//System.out.println("The Element with Xpath " +xpathVal+ " is clicked");
			reportStep("The Element with Xpath " +xpathVal+ " is clicked","pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The Element with Xpath " +xpathVal+ " is not found in the DOM");
			reportStep("The Element with Xpath " +xpathVal+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpathVal+ " is not vissible in the application");
			reportStep("Element with Xpath " +xpathVal+ " is not vissible in the application","fail");
		}catch (ElementClickInterceptedException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpathVal+ " is not clicked in the application");
			
			reportStep("The Element with Xpath " +xpathVal+ " is not clicked in the application","fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpathVal+ " is not clicked due to unexpected alert");
			reportStep("The Element with Xpath " +xpathVal+ " is not clicked due to unexpected alert","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpathVal+ " is not clicked due to unknown error");
			reportStep("The Element with Xpath " +xpathVal+ " is not clicked due to unknown error","fail");
		}
		
	}
	
	
	
	

	@Override
	public void clickByXpathNoSnap(String xpathVal) {
		// TODO Auto-generated method stub
		try {
			driver.findElementByXPath(xpathVal).click();
			//System.out.println("The Element with Xpath " +xpathVal+ " is clicked");
			reportStep("The Element with Xpath " +xpathVal+ " is clicked","pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The Element with Xpath " +xpathVal+ " in the DOM");
			reportStep("The Element with Xpath " +xpathVal+ " in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpathVal+ " is not visible in the application");
			reportStep("The Element with Xpath " +xpathVal+ " is not vissible in the application", "fail");
		}catch (ElementClickInterceptedException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpathVal+ " is not clicked in the application");
			reportStep("The Element with Xpath " +xpathVal+ " is not clicked in the application","fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpathVal+ " is not clicked due to unexpected alert");
			reportStep("The Element with Xpath " +xpathVal+ " is not clicked due to unexpected alert", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpathVal+ " is not clicked due to unknown error");
			reportStep("The Element with Xpath " +xpathVal+ " is not clicked due to unknown error","fail");
		}
		
	}

	@Override
	public String getTextById(String idVal) {
		// TODO Auto-generated method stub
		String text = driver.findElementById(idVal).getText();
		try {
			//System.out.println("The text with id " +idVal+ " is printed");
			reportStep("The text with id " +idVal+ " is printed","pass");
			
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element with id " +idVal+ " is not found in the DOM");
			reportStep("The element with id " +idVal+ " is not found in the DOM", "fail");
			
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +idVal+ " is not visible in the application");
			reportStep("The element with id " +idVal+ " is not vissible in the application","fail");
			
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +idVal+ " in not stable in the application");
			reportStep("The element with id " +idVal+ " in not stable in the application","fail");
			
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element with id " +idVal+ " is not found due to unknown error");
			reportStep("The element with id " +idVal+ " is not found due to unknown error","fail");
			
		}
		return idVal;
		
	}

	@Override
	public String getTextByXpath(String xpathVal) {
		// TODO Auto-generated method stub
		String text = driver.findElementByXPath(xpathVal).getText();
		try {
			//System.out.println("The element with xpath value " +xpathVal+ " is printed with text "+text);
			reportStep("The element with xpath value " +xpathVal+ " is printed with text "+text,"pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element with xpath " +xpathVal+ " is not found in the DOM");
			reportStep("The element with xpath " +xpathVal+ " is not found in the DOM","fail");
			
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element with xpath " +xpathVal+ " is not vissible in the application");
			reportStep("The element with xpath " +xpathVal+ " is not vissible in the application", "fail");
			
		}catch (StaleElementReferenceException e) {
			// TODO: handle exception
			//System.err.println("The element with xpath " +xpathVal+ " in not stable in the application");
			reportStep("The element with xpath " +xpathVal+ " in not stable in the application","fail");
			
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element with xpath " +xpathVal+ " is not found due to unknown error");
			
			reportStep("The element with xpath " +xpathVal+ " is not found due to unknown error","fail");
			
		}
		
		return text;
	}

	@Override
	public void selectVisibileTextById(String id, String value) {
		// TODO Auto-generated method stub
		try {
			WebElement selText = driver.findElementById(id);
			Select visibleText = new Select(selText);
			visibleText.selectByVisibleText(value);
			//System.out.println("The element with selected id "+id+" is selected with value "+value);
			reportStep("The element with selected id "+id+" is selected with value "+value, "pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element with visible text id " +id+ " is not found in the DOM");
			reportStep("The element with visible text id " +id+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element with visibletext element id " +id+ " is not visible in the application");
			reportStep("The element with visibletext element id " +id+ " is not vissible in the application","fail");
		}catch (ElementNotSelectableException e) {
			// TODO: handle exception
			//System.err.println("The element with  visibletext element id " +id+ " is not selected in the application");
			reportStep("The element with  visibletext elementid " +id+ " is not selected in the application", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element with visibletext element id " +id+ " is not selected due to unknown error");
			reportStep("The element with visibletext element id " +id+ " is not selected due to unknown error","fail");
		}
	}
 
	@Override
	public void selectIndexById(String id, String value) {
		// TODO Auto-generated method stub
		try {
			WebElement selVal = driver.findElementById(id);
			Select indexVal = new Select(selVal);
			indexVal.selectByValue(value);
			//System.out.println("The element with selected id "+id+" is selected with value "+value);
			reportStep("The element with selected id "+id+" is selected with value "+value, "pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element index with id " +id+ " is not found in the DOM");
			reportStep("The element index with id " +id+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The Element index with id " +id+ " is not vissible in the application");
			reportStep("The Element index with id " +id+ " is not vissible in the application","fail");
		}catch (ElementNotSelectableException e) {
			// TODO: handle exception
			//System.err.println("The element index with  id " +id+ " is not selected in the application");
			reportStep("The element index with  id " +id+ " is not selected in the application", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element index with " +id+ " is not selected due to unknown error");
			reportStep("The element index with " +id+ " is not selected due to unknown error","fail");
		}
	}

	@Override
	public void switchToParentWindow() {
		// TODO Auto-generated method stub
		try {
			Set <String >parentWindow = driver.getWindowHandles();
			//System.out.println("Switched to parent windown successfully with "+parentWindow);
			reportStep("Switched to parent windown successfully with "+parentWindow, "pass");
			
			for(String currentWindow : parentWindow) {
				driver.switchTo().window(currentWindow);
				break;	
				}							
			
		} catch (NoSuchWindowException e) {
			// TODO Auto-generated catch block
			//System.err.println("No window is found to switch");
			reportStep("No window is found to switch","fail");
		}catch (ElementNotInteractableException e) {
			// TODO: handle exception
			//System.err.println("The window is not interacted with the application");
			reportStep("The window is not interacted with the application","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The window is not switched due to unknown error");
			reportStep("The window is not switched due to unknown error","fail");
		}
		
		
	}

	@Override
	public void switchToLastWindow() {
		// TODO Auto-generated method stub
		try {
			Set <String >lastWindow = driver.getWindowHandles();
			//System.out.println("Switched to last window successfully with "+lastWindow);
			reportStep("Switched to last window successfully with "+lastWindow, "pass");
			
			for(String currentWindow : lastWindow) {
				driver.switchTo().window(currentWindow);
					
				}							
			
		} catch (NoSuchWindowException e) {
			// TODO Auto-generated catch block
			//System.err.println("No window is found to switch");
			reportStep("No window is found to switch","fail");
		}catch (ElementNotInteractableException e) {
			// TODO: handle exception
			//System.err.println("The window is not interacted with the application");
			reportStep("The window is not interacted with the application","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The window is not switched due to unknown error");
			reportStep("The window is not switched due to unknown error","fail");
		}
		
		
	}

	@Override
	public void acceptAlert() {
		// TODO Auto-generated method stub
		try {
			driver.switchTo().alert().accept();
			//System.out.println("Alert accepted");
			reportStep("Alert accepted", "pass");
		} catch (NoAlertPresentException e) {
			// TODO Auto-generated catch block
			//System.err.println("The alert closed automatically");
			reportStep("The alert closed automatically", "fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("unhandled alert exception");
			reportStep("Unhandled alert exception","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("Alert not accepted due to unknown error");
			reportStep("Alert not accepted due to unknown error", "fail");
		}
	}

	@Override
	public void dismissAlert() {
		// TODO Auto-generated method stub
		try {
			driver.switchTo().alert().dismiss();
			//System.out.println("Alert dismissed");
			reportStep("Alert dismissed", "pass");
		} catch (NoAlertPresentException e) {
			// TODO Auto-generated catch block
			//System.err.println("The alert closed automatically ");
			reportStep("The alert closed automatically ", "fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("unhandled alert exception");
			reportStep("Unhandled alert exception", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("Alert not dismissed due to unknown error");
			reportStep("Alert not dismissed due to unknown error","fail");
		}
		
	}

	@Override
	public String getAlertText() {
		// TODO Auto-generated method stub
	
	String alertText = "";
		try {
			alertText = driver.switchTo().alert().getText();
			
			//System.out.println(alertText);
			reportStep(alertText, "pass");
			
		} catch (NoAlertPresentException e) {
			// TODO Auto-generated catch block
			//System.err.println("The alert closed automatically ");
			reportStep("The alert closed automatically ", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The alert text is not printed due to unknown error");
			reportStep("The alert text is not printed due to unknown error", "fail");
		}
		return alertText;
	}
		
	@Override
	public void takeSnap() {
		
			try {
				File screenShot =driver.getScreenshotAs(OutputType.FILE);
				File temp = new File("./screenshots/Snap1.png");
				FileUtils.copyFile(screenShot, temp);
				//System.out.println("Screenshot taken successfully");
				reportStep("Screenshot taken successfully", "pass");
			} catch (WebDriverException e) {
				// TODO Auto-generated catch block
				//System.err.println("Unable to take screenshots due to unknown error");
				reportStep("Screenshot taken successfully", "fail");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				//System.err.println("error in taking screenshots");
				reportStep("Error in taking screenshots", "fail");
			}
		
		// TODO Auto-generated method stub
		
	}

	@Override
	public void closeBrowser() {
		// TODO Auto-generated method stub
		try {
			driver.close();
			//System.out.println("Browser closed successfully");
			reportStep("Browser closed successfully", "pass");
		} catch (WebDriverException e) {
			// TODO Auto-generated catch block
			//System.err.println("Error in closing browser");
			reportStep("Error in closing browser", "fail");
		}
		
	}

 	@Override
	public void closeAllBrowsers() {
		// TODO Auto-generated method stub
		try {
			driver.quit();
			//System.out.println("All the browsers closed successfully");
			reportStep("All the browsers closed successfully", "pass");
		} catch (WebDriverException e) {
			// TODO Auto-generated catch block
			///System.err.println("Error in closing all browsers");
			reportStep("Error in closing all browsers", "fail");
		}
	}

	@Override
	public void waitProperty(long time) {
		// TODO Auto-generated method stub
		try {
			Thread.sleep(time);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Override
	public void selectVisibileTextByXpath(String Xpath, String value) {
		// TODO Auto-generated method stub
		try {
			WebElement selText = driver.findElementByXPath(Xpath);
			Select visibleText = new Select(selText);
			visibleText.selectByVisibleText(value);
			//System.out.println("The element visible text by xpath with value "+value+" is selected");
			reportStep("The element visible text by xpath with value "+value+" is selected", "pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element visible text with xpath " +Xpath+ " is not found in the DOM");
			reportStep("The element visible text with xpath " +Xpath+ " is not found in the DOM", "fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element visible text with xpath " +Xpath+ " is not vissible in the application");
			reportStep("The element visible text with xpath " +Xpath+ " is not vissible in the application","fail");
		}catch (ElementNotSelectableException e) {
			// TODO: handle exception
			//System.err.println("The element visible text with xpath " +Xpath+ " is not selected in the application");
			reportStep("The element visible text with xpath " +Xpath+ " is not selected in the application", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element visible text with xpath " +Xpath+ " is not selected due to unknown error");
			reportStep("The element visible text with xpath " +Xpath+ " is not selected due to unknown error", "fail");
		}
	}
	
	@Override
	
	public void tab() {
		
		driver.findElementByXPath("//html/body").sendKeys(Keys.TAB);
			
	}
	
	@Override
	
	public void pageDown() {
		
		driver.findElementByXPath("//html/body").sendKeys(Keys.PAGE_DOWN);
		//System.out.println("The page scrolled down successfully");
		reportStep("The page scrolled down successfully", "pass");
	}
	
	@Override
	
	public void pageUp() {
		driver.findElementByXPath("//html/body").sendKeys(Keys.PAGE_UP);
		
		//System.out.println("The page scrolled up succesfully");
		reportStep("The page scrolled up succesfully","pass" );
	}
	
	@Override
	
	public void dismissById(String id) {
		
		driver.findElementById(id).click();
	}
	
	@Override
	public void selectVisibileTextByName(String name, String value) {
		// TODO Auto-generated method stub
		try {
			WebElement selText = driver.findElementByName(name);
			Select visibleText = new Select(selText);
			visibleText.selectByVisibleText(value);
			//System.out.println("The element visible text by name "+name+" is selected");
			reportStep("The element visible text by name "+name+" is selected", "pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element visible text with name " +name+ " is not found in the DOM");
			reportStep("The element visible text with name " +name+ " is not found in the DOM", "fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element visible text with name " +name+ " is not visible in the application");
			reportStep("The element visible text with name " +name+ " is not vissible in the application", "fail");
		}catch (ElementNotSelectableException e) {
			// TODO: handle exception
			//System.err.println("The element with visible text name " +name+ " is not selected in the application");
			reportStep("The element with visible text name " +name+ " is not selected in the application","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element visible text with name " +name+ " is not selected due to unknown error");
			reportStep("The element visible text with name " +name+ " is not selected due to unknown error", "fail");
		}
	}
	
	@Override
	
	public void switchToFrameByXpath(String xpath) {
		
    try {
		WebElement frame = driver.findElementByXPath(xpath);
			
			driver.switchTo().frame(frame);
			
			//System.out.println("The element with xpath "+xpath+" is switched to the frame");
			reportStep("The element with xpath "+xpath+" is switched to the frame", "pass");
	} catch (NoSuchFrameException e) {
		// TODO Auto-generated catch block
		//System.err.println("The element with Xpath " +xpath+ " is not found in the DOM");
		reportStep("The element with Xpath " +xpath+ " is not found in the DOM", "fail");
	}catch (ElementNotInteractableException e) {
		// TODO: handle exception
		
		//System.err.println("The element with xptah "+xpath+ " is not interacted with the application");
		reportStep("The element with xptah "+xpath+ " is not interacted with the application", "fail");
	}catch (WebDriverException e) {
		// TODO: handle exception
		
		//System.err.println("The element with xpath "+xpath+ " is not switched to the frame due to unknown error");
		reportStep("The element with xpath "+xpath+ " is not switched to the frame due to unknown error", "fail");
	}

	}
	
	@Override
	
	public void switchToFrameById(String id) {
		
	    try {
			WebElement frame = driver.findElementByXPath(id);
				
				driver.switchTo().frame(frame);
				//System.out.println("The element with id "+id+" is switched to the frame");
				reportStep("The element with id "+id+" is switched to the frame", "pass");
		} catch (NoSuchFrameException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element with id " +id+ " is not found in the DOM");
			reportStep("The element with id " +id+ " is not found in the DOM", "fail");
		}catch (ElementNotInteractableException e) {
			// TODO: handle exception
			
			//System.err.println("The element with id "+id+ " is not interacted with the application");
			reportStep("The element with id "+id+ " is not interacted with the application","fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			
			//System.err.println("The element with id "+id+ " is not switched to the frame due to unknown error");
			reportStep("The element with id "+id+ " is not switched to the frame due to unknown error","fail");
		}

		}
	
	@Override
	
	public void switchToDefaultWindow() {
		
		try {
			driver.switchTo().defaultContent();
			//System.out.println("Switched to the default window successfully.");
			reportStep("Switched to the default window successfully.", "pass");
		} catch (NoSuchWindowException e) {
			// TODO: handle exception 
			//System.err.println("Window is not switched due to no such window is found");
			reportStep("Window is not switched due to no such window is found", "fail");
		} catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("Window is not switched due to unknown error");
			reportStep("Window is not switched due to unknown error","fail");
		} 
	}
	
	@Override
	public void sendTextToAlert(String data) {
		// TODO Auto-generated method stub
	
		try {
			
			 driver.switchTo().alert().sendKeys(data);
			
			//System.out.println("The element with data "+data+" is passed to the alertBox");
			reportStep("The element with data "+data+" is passed to the alertBox", "pass");
			
		} catch (NoAlertPresentException e) {
			// TODO Auto-generated catch block
			//System.err.println("The alert closed automatically ");
			reportStep("The alert closed automatically ", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The The element with data " +data+"  is not printed due to unknown error");
			reportStep("The The element with data " +data+"  is not printed due to unknown error", "fail");
		}
		
	}
	
	@Override
	public String getAlertTextNoSnap() {
		// TODO Auto-generated method stub
	
	String alertText = "";
		try {
			alertText = driver.switchTo().alert().getText();
			
			System.out.println(alertText);
			reportStep(alertText, "pass");
			
		} catch (NoAlertPresentException e) {
			// TODO Auto-generated catch block
			System.err.println("The alert closed automatically ");
			reportStep("The alert closed automatically ", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			System.err.println("The alert text is not printed due to unknown error");
			reportStep("The alert text is not printed due to unknown error", "fail");
		}
		return alertText;
	}
	
	@Override
	
	public void refresh() {
		
		try {
			driver.navigate().refresh();
			//System.out.println("The page got refreshed");
			reportStep("The page got refreshed", "pass");
		} catch (WebDriverException e) {
			// TODO Auto-generated catch block
			//System.err.println("The page is not refreshed due to unknown error");
			reportStep("The page is not refreshed due to unknown error", "fail");
		}
	}

	@Override
	public void selectIndexById(String id, int value) {
		// TODO Auto-generated method stub
		try {
			WebElement selText = driver.findElementById(id);
			Select visibleText = new Select(selText);
			visibleText.selectByIndex(value);
			//System.out.println("The element with selected id "+id+" is selected with value "+value);
			reportStep("The element with selected id "+id+" is selected with value ", "pass");
			
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			//System.err.println("The element with visible text id " +id+ " is not found in the DOM");
			reportStep("The element with visible text id " +id+ " is not found in the DOM", "fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("The element with visibletext element id " +id+ " is not vissible in the application");
			reportStep("The element with visibletext element id " +id+ " is not vissible in the application","fail");
		}catch (ElementNotSelectableException e) {
			// TODO: handle exception
			//System.err.println("The element with  visibletext elementid " +id+ " is not selected in the application");
			reportStep("The element with  visibletext elementid " +id+ " is not selected in the application", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The element with visibletext element id " +id+ " is not selected due to unknown error");
			reportStep("The element with visibletext element id " +id+ " is not selected due to unknown error", "fail");
		}
	}
	@Override
	public void mouseHoverByXpath(String xpath) {
		// TODO Auto-generated method stub
		
		try {
			WebElement element = driver.findElementByXPath(xpath);
			Actions actions = new Actions(driver);
			actions.moveToElement(element).perform();
			actions.clickAndHold(element)
			.clickAndHold(element)
			.clickAndHold(element).click(element).build().perform();
			reportStep("The Element with Xpath " +xpath+ " is clicked","pass");
		} catch (NoSuchElementException e) {
			// TODO Auto-generated catch block
			///System.err.println("The Element with Xpath " +xpath+ " is not found in the DOM");
			reportStep("The Element with Xpath " +xpath+ " is not found in the DOM","fail");
		}catch (ElementNotVisibleException e) {
			// TODO: handle exception
			//System.err.println("Element with Xpath " +xpath+ " is not vissible in the application");
			reportStep("Element with Xpath " +xpath+ " is not vissible in the application", "fail");
		}catch (ElementClickInterceptedException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpath+ " is not clicked in the application");
			reportStep("The Element with Xpath " +xpath+ " is not clicked in the application", "fail");
		}catch (UnhandledAlertException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpath+ " is not clicked due to unexpected alert");
			reportStep("The Element with Xpath " +xpath+ " is not clicked due to unexpected alert", "fail");
		}catch (WebDriverException e) {
			// TODO: handle exception
			//System.err.println("The Element with Xpath " +xpath+ " is not clicked due to unknown error");
			reportStep("The Element with Xpath " +xpath+ " is not clicked due to unknown error","fail");
		
	
		
	
	}
	

}

	
	
}
		



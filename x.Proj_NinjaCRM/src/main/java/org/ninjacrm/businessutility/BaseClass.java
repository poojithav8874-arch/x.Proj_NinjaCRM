package org.ninjacrm.businessutility;

import org.ninjacrm.genericutility.FileUtility;
import org.ninjacrm.genericutility.JavaUtility;
import org.ninjacrm.genericutility.WebDriverUtility;
import org.ninjacrm.objectrepository.CompaignsPage;
import org.ninjacrm.objectrepository.ContactPage;
import org.ninjacrm.objectrepository.CreateCampaignPage;
import org.ninjacrm.objectrepository.CreateContactPage;
import org.ninjacrm.objectrepository.DashBoardPage;
import org.ninjacrm.objectrepository.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WrapsDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	
	public WebDriver driver = null;
	

	//create object for GenericUtility classes
	protected FileUtility futil = new FileUtility();
	protected WebDriverUtility wutil = new WebDriverUtility();
	protected JavaUtility jutil = new JavaUtility();
	
	
	//Declare Pom classes
	
	 public CompaignsPage campaginspage;
	 public ContactPage contactpage;
	 public CreateCampaignPage createcampainpage;
	 public CreateContactPage createcontactpage;
	 public DashBoardPage dashboardpage;
	 public LoginPage loginpage;


	 private WebDriver sdriver;
	 
	 
	 
	@BeforeMethod
	public void beforeMethod() throws InterruptedException {
		
		Reporter.log("@beforeMethod - Login to application",true);
		
		String USERNAME = futil.ReadDataFromPropertiesFile("username");
		String PASSWORD1 = futil.ReadDataFromPropertiesFile("password");
		
		//hard wait
		Thread.sleep(1000);
		
		
		//Login 
	
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.login(USERNAME, PASSWORD1);
		
	}
	
	@AfterMethod
	
	public void afterMethod() throws InterruptedException {
		
		Reporter.log("@afterMethod-logout from application", true);
		DashBoardPage dashboardpage = new DashBoardPage(driver);
		dashboardpage.gettoMessageCloseIcon().click();
		
		Thread.sleep(500);
		wutil.toMoveToElement(driver, dashboardpage.getProfileButtonLink());
		dashboardpage.getLogutLink().click();
		
	}
	
	@BeforeClass
	public void beforeClass() throws InterruptedException {
		
		Reporter.log("@beforeClass - Launch");
		
		//read data from external resource file
		String BROWSER = futil.readDataFromPropertiesFile("BROWSER");
		
		if(BROWSER.equals("chrome")) {
			
			driver = new ChromeDriver();
		}else if (BROWSER.equals("edge")) {
			
			driver = new EdgeDriver();
		}else if (BROWSER.equals("firefox")) {
			
			driver = new FirefoxDriver();
			
		}
		
		//create object for edge driver
		
//		driver = new EdgeDriver();
		
		//sign driver to sdriver
		sdriver = driver;
				
		//maximize browser
		wutil.toMaximize(driver);
				
		//implicitwait
		wutil.toImplicitlyWait(driver,10);
		
		//hard wait
		Thread.sleep(1000);
				
		//navigate URL
		driver.get(BROWSER);
	}
	
	@AfterClass
	
	public void afterClass() {
		Reporter.log("@afterClass - close the browser", true);
		//close browser
		driver.quit();
	}
	
	@BeforeTest
	
	public void beforeTest() {
		Reporter.log("@beforeTest - starting the reports", true);
		
		Reporter.log("start reports", true);
	}
	
	@AfterTest
	public void afterTest() {
		Reporter.log("@afterTest - backup the report",true);
		Reporter.log("backup the report",true);
	}
	
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("@beforeSuite - establishing database connection",true);
		
		Reporter.log("establishing database connection",true);
	} 
	
	@AfterSuite
	public void afterSuite() {
		Reporter.log("@afterSuite - terminating database connection",true);
		Reporter.log("terminating database connection",true);
	}
}

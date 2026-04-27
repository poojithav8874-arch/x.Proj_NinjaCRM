    package org.ninjacrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPage {
	//Declaration
	
	@FindBy(xpath = "//a[text()='Dashboard']")
	private WebElement DashboardLink;
	
	@FindBy(xpath = "//div[@id='navbarNav']")
	private WebElement CampaignsLink;
	
	@FindBy(xpath = "//a[normalize-space()='Contacts']")
	private WebElement Contacts;
	
	@FindBy(xpath =  "//div[@id = 'navbarNav']")
	private WebElement LeadLink;
	
	@FindBy(xpath = "//a[text() = 'opportunities']")
	private WebElement opportunitiesLink;
	
	@FindBy(xpath = "//a[text()='products']")
	private WebElement ProductLink;
	
	@FindBy(xpath = "//a[text()='Quotes']")
	private WebElement QuotesLink;
	
	@FindBy(xpath = "//a[text()='PurchaseOrder']")
	private WebElement PurchaseOrderLink;
	
	@FindBy(xpath = "//a[text()='SalesOrder']")
	private WebElement SalesOrder;
	    
	@FindBy(xpath = "//a[text()='Invoice']")
	private WebElement InvoiceLink;
	
	@FindBy(xpath = "//div[@class='user-icon']//*[name()='svg']//*[name()='path' and 'count']")
	private WebElement ProfileButtonLink;
	
	
	@FindBy(xpath = "//a[normalize-space()='Invoice']")
	private WebElement Logut;

//initialization
	
	public DashBoardPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//getters
	public WebElement getDashboardLink() {
		return DashboardLink;
	}


	public WebElement getCampaignsLink() {
		return CampaignsLink;
	}


	public WebElement getContacts() {
		return Contacts;
	}


	public WebElement getLeadLink() {
		return LeadLink;
	}


	public WebElement getOpportunitiesLink() {
		return opportunitiesLink;
	}


	public WebElement getProductLink() {
		return ProductLink;
	}


	public WebElement getQuotesLink() {
		return QuotesLink;
	}


	public WebElement getPurchaseOrderLink() {
		return PurchaseOrderLink;
	}


	public WebElement getSalesOrder() {
		return SalesOrder;
	}


	public WebElement getInvoiceLink() {
		return InvoiceLink;
	}


	public WebElement getProfileButtonLink() {
		return ProfileButtonLink;
	}


	public WebElement getLogutLink() {
		return Logut;
	}
	
	

	public static WebElement getProfileButton() {
		// TODO Auto-generated method stub
		return null;
	}

	public WebElement gettoMessageCloseIcon() {
		// TODO Auto-generated method stub
		return null;
	}

	public WebElement gettoMessage() {
		// TODO Auto-generated method stub
		return gettoMessage();
	}

	public WebElement logout() {
		return CampaignsLink;
		// TODO Auto-generated method stub
		
	}
	
	
}

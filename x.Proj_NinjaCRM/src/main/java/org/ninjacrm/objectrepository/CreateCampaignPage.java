package org.ninjacrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage<campaignName> {

	//declaration
	
	@FindBy(xpath = "//input[@name='campaignId']")
	private WebElement campaignId;
	
	@FindBy(xpath = "//input[@name='campaignName']")
	private WebElement campaignName;
	
	@FindBy(xpath = "//input[@name='campaignStatus']")
	private WebElement campaignStatus;
	
	@FindBy(xpath = "//input[@name='targetSize']")
	private WebElement targetSize;
	
	@FindBy(xpath = "//input[@name='expectedCloseDate']")
	private WebElement expectedCloseDate;
	
	@FindBy(xpath = "//input[@name='C']")
	private WebElement c;
	
	@FindBy(xpath = "//textarea[@name='description']")
	private WebElement description;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement submit;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement createPageButton;
	
	@FindBy(xpath = "your_xpath_here")
	private WebElement toMessageCloseIcon;
	
	@FindBy(xpath = "your_xpath_here")
	private WebElement toMessage;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement CreateCompaignsButton;
	
	//initialization
	
	public CreateCampaignPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	
	//getters
	
	
	public WebElement getCampaignId() {
		return campaignId;
	}


	public WebElement getCampaignName() {
		return campaignName;
	}


	public WebElement getCampaignStatus() {
		return campaignStatus;
	}


	public WebElement getTargetSize() {
		return targetSize;
	}


	public WebElement getExpectedCloseDate() {
		return expectedCloseDate;
	}


	public WebElement getC() {
		return c;
	}


	public WebElement getcreatePageButton() {
		return createPageButton; 
		
	}
	
	public WebElement gettoMessageCloseIcon() {
		return toMessageCloseIcon;
	}
	
	public WebElement gettoMessage() {
		return toMessage;
	}
	
	public void campaignWithMandatoryFields(String campaignName, String targetSize) {
	    this.campaignName.sendKeys(campaignName);
	    this.targetSize.sendKeys(targetSize);
	    createPageButton.click();
	}


	public WebElement getCampaignNameTextField() {
		return c;
		// TODO Auto-generated method stub
		
	}
	public CreateCampaignPage() {
		// TODO Auto-generated constructor stub
	}


	public WebElement getTargetSizeTextField() {
		return c;
		// TODO Auto-generated method stub
		
	}


	public WebElement getCreateCompaignsButton() {
		return CreateCompaignsButton;
		// TODO Auto-generated method stub
		
	}


	public static WebElement getCreateCampaigns() {
		// TODO Auto-generated method stub
		return null;
	}


	public void withAllFields(String cAMPAIGNNAME2, String cAMPAIGNSTATUS2, String tARGETSIZE2, String eXPECTEDCLOSEDATE2, String dESCRIPTION2) {
		// TODO Auto-generated method stub
		
	}
}

package org.ninjacrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CompaignsPage {
	
	//declaration
	
	@FindBy(xpath = "//select[@class='form-control']")
	private WebElement CampaignsSearch;
	
	@FindBy(xpath = "//input[@class='form-control']" )
	private WebElement CampaignsId;
	
	@FindBy(xpath = "//button[.//span='Create Campaign']")
	private WebElement CreateCampaigns;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement CreateCompaignsButton;
	
	//inistialization
	
	public CompaignsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	//getters
	
	public WebElement getCampaignsSearch() {
		return CampaignsSearch;
	}

	public WebElement getCampaignsId() {
		return CampaignsId;
	}

	public WebElement getCreateCampaigns() {
		return CreateCampaigns;
	}


	public WebElement getCreateCompaignsButton() {
		return CreateCompaignsButton;
		// TODO Auto-generated method stub
		
		
	}


	public WebElement getTargetSizeTextField() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	

}

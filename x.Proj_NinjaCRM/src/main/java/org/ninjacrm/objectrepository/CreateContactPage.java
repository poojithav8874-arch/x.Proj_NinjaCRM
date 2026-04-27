package org.ninjacrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {
	
	//declaration
	@FindBy(xpath = "//input[@name='contactId']")
	private WebElement TargetContactIdGenerated;
	
	@FindBy(xpath = "//input[@name='contactName']")
	private WebElement TargetContactNameTextField;
	
	@FindBy(xpath = "//input[@name='organizationName']")
	private WebElement TargetOrganizationTextField;
	
	@FindBy(xpath = "//input[@name='mobile']")
	private WebElement TargetMobileTextFieldr;
	
	@FindBy(xpath = "//input[@name='title']")
	private WebElement TargetTitleTextField;
	
	@FindBy(xpath = "//input[@name='email']")
	private WebElement TargetemailTextField;
	
	@FindBy(xpath = "//input[@name='department']")
	private WebElement TargerdepartmentTextField;
	
	@FindBy(xpath = "//input[@name='officePhone']")
	private WebElement TargetOfficePhoneTextFiled;
	
	@FindBy(xpath = "//input[@type='text']")
	private WebElement TargetCompaignTextField;
	
	@FindBy(xpath = "//button[@fdprocessesid='90p87']")
	private WebElement TargetCampaign;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement TargetCreatContactButton;
	
	//Initialization
	
	
	public CreateContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//getters
	

	public WebElement getTargetContactIdGenerated() {
		return TargetContactIdGenerated;
	}

	public WebElement getTargetContactNameTextField() {
		return TargetContactNameTextField;
	}

	public WebElement getTargetOrganizationTextField() {
		return TargetOrganizationTextField;
	}

	public WebElement getTargetMobileTextFieldr() {
		return TargetMobileTextFieldr;
	}

	public WebElement getTargetTitleTextField() {
		return TargetTitleTextField;
	}

	public WebElement getTargetemailTextField() {
		return TargetemailTextField;
	}

	public WebElement getTargerdepartmentTextField() {
		return TargerdepartmentTextField;
	}

	public WebElement getTargetOfficePhoneTextFiled() {
		return TargetOfficePhoneTextFiled;
	}

	public WebElement getTargetCompaignTextField() {
		return TargetCompaignTextField;
	}

	public WebElement getTargetCampaign() {
		return TargetCampaign;
	}

	public WebElement getTargetCreatContactButton() {
		return TargetCreatContactButton;
	}
	
	
}

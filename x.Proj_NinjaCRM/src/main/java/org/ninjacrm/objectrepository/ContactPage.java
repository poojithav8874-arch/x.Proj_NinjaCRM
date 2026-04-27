package org.ninjacrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	
	//declaration
	
	@FindBy(xpath = "//select[@class='form-control'] ")
	private WebElement TargetContactSearch;
	
	@FindBy(xpath = "//input[@type='text']")
	private WebElement TargetContactIDSearch;
	
	@FindBy(xpath = "//button[@class='btn btn-info']")
	private WebElement TargetCreateContactButton;
	
	//intialization
	
	public ContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	//getters
	
	
	public WebElement getTargetContactSearch() {
		return TargetContactSearch;
	}

	public WebElement getTargetContactIDSearch() {
		return TargetContactIDSearch;
	}

	public WebElement getTargetCreateContactButton() {
		return TargetCreateContactButton;
	}
	
}

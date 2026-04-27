package org.ninjacrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(xpath = "//input[@id='username']")
	private WebElement usernameTextField;
	
	@FindBy(xpath = "//input[@id='inputpassword']")
	private WebElement passwordTextField;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement SignInButton;
	
	//Initialization
	
	public LoginPage (WebDriver driver, int a) {
		
		PageFactory.initElements(driver, this);
	}
	
	
	//getters
	

	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}


	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getSignInButton() {
		return SignInButton;
	}
	
	//methods for scenarios
	
	public void login(String username, String password) {
		
		usernameTextField.sendKeys(username);
		passwordTextField.sendKeys(password);
		SignInButton.click();
	}
	DashBoardPage dashboardpage = new DashBoardPage(null);

}

package main.java.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import test.java.base.BasePage;

public class LoginPage extends BasePage {


	public LoginPage(WebDriver driver) {
		super(driver);
	}


	public String getUsername() {
	    return getText(By.xpath("//div[contains(@class,'orangehrm-demo-credentials')]//p[1]"))
	            .replace("Username :", "")
	            .trim();
	    
	}
	

	public String getPassword() {
	    return getText(By.xpath("//div[contains(@class,'orangehrm-demo-credentials')]//p[2]"))
	            .replace("Password :", "")
	            .trim();
	}
	
	// -------------------------------------------------------------------------
	// Existing element locators
	// -------------------------------------------------------------------------
	By loginButton      = By.xpath("//button[contains(@class,'orangehrm-login-button')]");
	By usernameTextBox  = By.xpath("//input[@name=\"username\"]");
	By passwordTextBox  = By.xpath("//input[@type=\"password\"]");
	By dashBoardPage    = By.xpath("//h6[text()='Dashboard']");

	// -------------------------------------------------------------------------
	// NEW element locators for error / validation messages
	// -------------------------------------------------------------------------
	// Generic login error (e.g., “Invalid credentials”)
	By loginErrorMessage = By.xpath("//p[contains(@class,'oxd-text oxd-text--p error-message')]");
	// Username field required validation (HTML5 “required” messages may appear)
	By usernameRequired   = By.xpath("//input[@name='username'][@required]/following-sibling::span");
	// Password field required validation
	By passwordRequired   = By.xpath("//input[@type='password'][@required]/following-sibling::span");
	
	public void enterUsername(String username) {
		type(usernameTextBox, username);
	}

	public void enterPassword(String password) {
	    type(passwordTextBox, password);
	}

	public void clickLogin() {

		click(loginButton);
	}
	public void dashboard() {
		waitForVisible(dashBoardPage);
	}
	public DashboardPage  login() {

	    enterUsername(getUsername());
	    enterPassword(getPassword());
	    clickLogin();
	    return new DashboardPage(driver);
	    

	}


}

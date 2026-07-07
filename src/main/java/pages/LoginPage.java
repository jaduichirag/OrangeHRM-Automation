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
	
	By loginButton = By.xpath("//button[contains(@class,'orangehrm-login-button')]");
	By usernameTextBox = By.xpath("//input[@name=\"username\"]");
	By passwordTextBox = By.xpath("//input[@type=\"password\"]");
	By dashBoardPage= By.xpath("//h6[text()='Dashboard']");
	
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

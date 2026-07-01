package main.java.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import main.java.base.BasePage;

public class AdminPage extends BasePage {

	public AdminPage(WebDriver driver) {
		super(driver);
	}

	private By systemUsersHeader = By.xpath("//h5[text()='System Users']");
	private By secondRowDeleteButton = By.xpath("//div[@role='rowgroup'][2]/div[3]//button[1]");
	private By confirmDeleteButton = By.xpath("//button[normalize-space()='Yes, Delete']");
	private By secondRowUsername = By.xpath("//div[@role='rowgroup'][2]/div[3]//div[2]");
	//private By searchbox=By.xpath("//label[text()=\"Username\"]/following::div[1]");
	private By searchbox=By.xpath("//label[text()=\"Username\"]/../following-sibling::div//input");
	private By searchButton=By.xpath("//button[normalize-space()='Search']");
	private By userResult=By.xpath("//div[@class=\"orangehrm-horizontal-padding orangehrm-vertical-padding\"]");
	private By successMessage = By.xpath("//p[normalize-space()='Successfully Deleted']");
	
	public boolean isAdminPageDisplayed() {
		return waitForVisible(systemUsersHeader).isDisplayed();
	}
	
	public void deleteSecondRecord() {
	    click(secondRowDeleteButton);
	    click(confirmDeleteButton);
	}


	public String getSecondRowUsername() {
	    return getText(secondRowUsername);
	}
	
	public void clickSerchButton() {
		
	}
	
	public void searchUser(String username) {
	    type(searchbox, username);
	    click(searchButton);
	}
	public String verifyUser() {
		return getText(userResult);
	}
	public boolean isDeleteSuccessful() {
	    return waitForVisible(successMessage).isDisplayed();
	}

}
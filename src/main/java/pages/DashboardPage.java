package main.java.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import test.java.base.BasePage;

public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");

    public boolean isDashboardDisplayed() {
        return waitForVisible(dashboardHeader).isDisplayed();
    }
    
    private By adminMenu = By.xpath("//span[text()='Admin']");

    public AdminPage clickAdminMenu() {
        click(adminMenu);
        return new AdminPage(driver);
    }
    
}
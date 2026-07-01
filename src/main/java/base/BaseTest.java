package main.java.base;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import main.java.pages.DashboardPage;
import main.java.pages.LoginPage;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {


	protected WebDriver driver;
    protected WebDriverWait wait;
    protected LoginPage login = new LoginPage(driver);
    protected DashboardPage dash=new DashboardPage(driver);
	
	@BeforeMethod
	public void setup() {
		WebDriverManager.chromedriver().setup();
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		

	}

	@AfterMethod
	public void teardown() {

		if (driver != null) {
		    driver.quit();
		}
	}

}

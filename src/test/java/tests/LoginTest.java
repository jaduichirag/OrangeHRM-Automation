package test.java.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import main.java.pages.DashboardPage;
import main.java.pages.LoginPage;
import main.java.base.BaseTest;

public class LoginTest extends BaseTest {

	


	@Test
	public void verifyValidLogin() {

		LoginPage login = new LoginPage(driver);
		DashboardPage dashboard = login.login();
			
	    Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
	    Assert.assertTrue(dashboard.isDashboardDisplayed());
	    
	}
	
	
	
	

	
}



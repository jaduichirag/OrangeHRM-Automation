package test.java.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import main.java.pages.AdminPage;
import main.java.pages.DashboardPage;
import main.java.pages.LoginPage;
import test.java.base.BaseTest;

public class AdminTest extends BaseTest {

	@Test
	public void verifyNavigateToAdminPage() {

		LoginPage login = new LoginPage(driver);

		DashboardPage dashboard = login.login();

		AdminPage admin = dashboard.clickAdminMenu();

		Assert.assertTrue(admin.isAdminPageDisplayed());

	}

	@Test
	public void deleteUser() {
		LoginPage login = new LoginPage(driver);

		DashboardPage dashboard = login.login();

		AdminPage admin = dashboard.clickAdminMenu();

		String username = admin.getSecondRowUsername();
		System.out.println("Username: " + username);

		admin.deleteSecondRecord();

	}

	@Test
	public void verifyDeleteUser() {
		LoginPage login = new LoginPage(driver);

		DashboardPage dashboard = login.login();

		AdminPage admin = dashboard.clickAdminMenu();

		String username = admin.getSecondRowUsername();

		admin.deleteSecondRecord();

		admin.searchUser(username);

		Assert.assertTrue(admin.verifyUser().contains("No Records"));
		Assert.assertTrue(admin.isDeleteSuccessful(),"Delete was not successful.");

	}

}
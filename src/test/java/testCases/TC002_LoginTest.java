package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test(groups = { "Sanity", "Master" })
	public void verify_login() {
		logger.info("****** Starting TC_002_LoginTest *****");

		try {
			// HomePage
			HomePage hp = new HomePage(driver);
			hp.clickMyaccount();
			hp.clickLogin();

			// Login
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(pt.getProperty("email"));
			lp.setPassword(pt.getProperty("password"));
			lp.clickLogin();

			// MyAccount
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isMyAccountPageExists();

			Assert.assertTrue(targetPage); // Assert.assertEquals(targetPage, true,"Login failed");
		} catch (Exception e) {
			Assert.fail();
		}
		logger.info("****** Finished TC_002_LoginTest *****");
	}

}
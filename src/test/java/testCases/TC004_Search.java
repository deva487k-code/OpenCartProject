package testCases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.SearchedPage;
import testBase.BaseClass;

public class TC004_Search extends BaseClass {

	@Test
	public void verifySearchIphoneTest() {
		try {

			logger.info("***Starting TC004_SEARCH****");
			HomePage hp = new HomePage(driver);
			hp.clickMyaccount();
			hp.clickLogin();

			LoginPage lp = new LoginPage(driver);
			lp.setEmail(pt.getProperty("email"));
			lp.setPassword(pt.getProperty("password"));
			lp.clickLogin();

			MyAccountPage ma = new MyAccountPage(driver);
			ma.searchtxt("iphone");
			ma.searchBTNClick();

			SearchedPage si = new SearchedPage(driver);

			logger.info("Verifying iPhone search result is displayed");
			Assert.assertTrue(si.productname1().toLowerCase().contains("iphone"),
					"search result does not contain iphone");
		} catch (Exception e) {
			logger.error("testFail", e);
			logger.debug("debug logs");
			Assert.fail();
		}

	}

}

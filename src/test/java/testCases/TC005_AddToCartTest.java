package testCases;

import javax.swing.plaf.synth.SynthOptionPaneUI;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.SearchedPage;
import pageObjects.Search_iphonelink;
import testBase.BaseClass;

public class TC005_AddToCartTest extends BaseClass {

	@Test
	public void verifyAddToCartTest() {
		try {
			
			logger.info("---starting TC005_AddToCartTest---");
			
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

			System.out.println("before ip click");
			SearchedPage si = new SearchedPage(driver);
			si.iphonelnkClick();

			System.out.println("before cart click");
			Search_iphonelink sil = new Search_iphonelink(driver);
			sil.ClickAddToCart();

			System.out.println("before assert");
			Assert.assertTrue(sil.CartConfiMsg().contains("Success: You have added iPhone to your shopping cart!"));
			
			logger.info("---Finished TC005_AddToCartTest---");
		} catch (Exception e) {
			logger.info(e.getMessage());
			logger.debug("test fail");
			Assert.fail();
						
		}
	}
}

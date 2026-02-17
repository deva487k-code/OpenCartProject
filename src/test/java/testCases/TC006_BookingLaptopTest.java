package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.SearchedPage;
import testBase.BaseClass;

public class TC006_BookingLaptopTest extends BaseClass {

	@Test
	public void LaptopBookingTest() {
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();

		LoginPage lp = new LoginPage(driver);
		lp.setEmail(pt.getProperty("email"));
		lp.setPassword(pt.getProperty("password"));
		lp.clickLogin();

		MyAccountPage map = new MyAccountPage(driver);
		map.searchtxt("Apple Cinema 30");
		map.searchBTNClick();

		SearchedPage sp = new SearchedPage(driver);
		sp.clickLaptop();
		
		//updating !!

	}

}

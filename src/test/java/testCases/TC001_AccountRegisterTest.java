package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegisterTest extends BaseClass {
	
	
	
    @Test
    public void verifyAccReg() throws InterruptedException {

        try {
            logger.info("****starting TC001_AccountRegisterTest***");

            HomePage hp = new HomePage(driver);
            hp.clickMyaccount();
            logger.info("clicked myaccount");
            hp.clickRegister();
            logger.info("clicked register");

            
            
            AccountRegPage regpage = new AccountRegPage(driver);
            logger.info("providing customer details");
            	regpage.setFirstName(randomString().toUpperCase());
            //regpage.setFisrtName(randomString().toUpperCase());
            regpage.setLastName(randomString().toUpperCase());
            regpage.setEmail(randomString() + "@gmail.com");
            regpage.setTelephone(randomNumber());

            String pwwn = randomPassword();
            regpage.setPassword(pwwn);
            regpage.setConfirmpassword(pwwn);

            regpage.setPolicy();
            regpage.clickContinu();

            logger.info("verfing expected message");
            String confmsg = regpage.getConfirmationMSG();

            Assert.assertEquals(confmsg, "Your Account Has Been Created!");

        } catch (Exception e) {
            logger.error("test failed", e);
            logger.debug("Debug logs");
            Assert.fail();
        }
    }
}


//package testCases;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import pageObjects.HomePage;
//import pageObjects.LoginPage;
//import pageObjects.MyAccountPage;
//import testBase.BaseClass;
//import utilities.DataProviders;
//
//public class TC003_LoginDDT extends BaseClass {
//
//    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
//    public void verify_loginDDT(String email, String pwd, String exp) {
//
//        logger.info("---TC003--starting login DDT test---");
//
//        try {
//            HomePage hp = new HomePage(driver);
//            hp.clickMyaccount();
//            hp.clickLogin();
//
//            LoginPage lp = new LoginPage(driver);
//            lp.setemail(email);
//            lp.setpassword(pwd);
//            lp.clicklogin();
//
//            MyAccountPage myacc = new MyAccountPage(driver);
//            boolean targetpage = myacc.ismyaccountexists();
//
//            if (exp.equalsIgnoreCase("Valid")) {
//                if (targetpage == true) {
//                    Assert.assertTrue(true);
//                    myacc.clicklogout();
//                } else {
//                    Assert.fail();
//                }
//            }
//
//            if (exp.equalsIgnoreCase("invalid")) {
//                if (targetpage == true) {
//                    myacc.clicklogout();
//                    Assert.fail();
//                } else {
//                    Assert.assertTrue(true);
//                }
//            }
//
//        } catch (Exception e) {
//            Assert.fail();
//        }
//
//        logger.info("---finished login DDT---");
//    }
//}
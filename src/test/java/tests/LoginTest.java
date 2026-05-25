package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.HomePage;

public class LoginTest extends BaseTest {

        @Test
        public void TC_LOGIN_001() {
                logger.info("Starting TC_LOGIN_001 - valid login");
                LoginPage loginPage = new LoginPage(driver);

                HomePage homePage = loginPage.loginSuccessfully(properties.getProperty("valid.username"),
                                properties.getProperty("valid.password"));

                logger.info("Verifying user is redirected to inventory page");
                Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                                "User is not redirected to inventory page");
        }

        @Test
        public void TC_LOGIN_002() {
                logger.info("Starting TC_LOGIN_002 - invalid password");
                LoginPage loginPage = new LoginPage(driver);

                loginPage = loginPage.loginExpectingError(properties.getProperty("valid.username"),
                                properties.getProperty("inalid.password"));

                logger.info("Verifying invalid password error message");
                Assert.assertTrue(loginPage.getErrorMsg().contains("Username and password do not match"),
                                "Error message is not displayed");
        }

        @Test
        public void TC_LOGIN_003() {
                logger.info("Starting TC_LOGIN_003 - invalid username");
                LoginPage loginPage = new LoginPage(driver);

                loginPage = loginPage.loginExpectingError(properties.getProperty("invalid.username"),
                                properties.getProperty("valid.password"));

                logger.info("Verifying invalid username error message");
                Assert.assertTrue(loginPage.getErrorMsg().contains(
                                "Epic sadface: Username and password do not match any user in this service"),
                                "Error message is not displayed");
        }

        @Test
        public void TC_LOGIN_004() {
                logger.info("Starting TC_LOGIN_004 - empty username");
                LoginPage loginPage = new LoginPage(driver);

                loginPage = loginPage.loginExpectingError("", properties.getProperty("valid.password"));
                logger.info("Verifying empty username error message");
                Assert.assertTrue(loginPage.getErrorMsg().contains(
                                "Epic sadface: Username is required"),
                                "Error message is not displayed as expected");
        }

        @Test
        public void TC_LOGIN_005() {
                logger.info("Starting TC_LOGIN_005 - empty password");
                LoginPage loginPage = new LoginPage(driver);

                loginPage = loginPage.loginExpectingError(properties.getProperty("valid.username"), "");
                logger.info("Verifying empty password error message");
                Assert.assertTrue(loginPage.getErrorMsg().contains(
                                "Epic sadface: Password is required"),
                                "Error message is not displayed as expected");
        }

        @Test
        public void TC_LOGIN_006() {
                logger.info("Starting TC_LOGIN_006 - empty username and password");
                LoginPage loginPage = new LoginPage(driver);

                loginPage = loginPage.loginExpectingError("", "");
                logger.info("Verifying empty username and password error message");
                Assert.assertTrue(loginPage.getErrorMsg().contains(
                                "Epic sadface: Username is required"),
                                "Error message is not displayed as expected");
        }

        @Test
        public void TC_LOGIN_007() {
                logger.info("Starting TC_LOGIN_007 - locked out user");
                LoginPage loginPage = new LoginPage(driver);

                loginPage = loginPage.loginExpectingError(properties.getProperty("locked.username"),
                                properties.getProperty("valid.password"));

                logger.info("Verifying locked out user error message");
                Assert.assertTrue(
                                loginPage.getErrorMsg().contains("Epic sadface: Sorry, this user has been locked out."),
                                "Error message is not displayed as expected");
        }
}

package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class HomePageTest extends BaseTest {

    @Test
    public void TC_PRODUCT_001() {
        logger.info("Starting TC_PRODUCT_001 - product list is displayed");
        LoginPage loginPage = new LoginPage(driver);

        HomePage homePage = loginPage.loginSuccessfully(properties.getProperty("valid.username"),
                properties.getProperty("valid.password"));
        logger.info("Verifying products are displayed on home page");
        Assert.assertTrue(homePage.hasProduct(), "There is no product displayed on the home page");
    }

    @Test
    public void TC_PRODUCT_002() {
        logger.info("Starting TC_PRODUCT_002 - product name is displayed");
        LoginPage loginPage = new LoginPage(driver);

        HomePage homePage = loginPage.loginSuccessfully(properties.getProperty("valid.username"),
                properties.getProperty("valid.password"));
        logger.info("Verifying product names are displayed and non null on home page");
        Assert.assertTrue(homePage.hasProductName(), "Product names are not displayed or contain empty text");
    }

}

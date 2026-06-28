package tests;

import base.BaseTest;
import config.ConfigReader;
import constants.MessageConstants;
import driver.DriverFactory;
import models.TestData;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import utils.TestDataManager;

public class LoginTest extends BaseTest {
    @Test
    public void loginSuccess() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));

        TestData data = TestDataManager.getUserData();
        String userName = data.getValidUser().getUserName();
        String passWord = data.getValidUser().getPassWord();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userName, passWord);

        ProductPage productPage = new ProductPage(driver);
        Assert.assertTrue(productPage.isProductPageDisplayed());
    }

    @Test
    public void loginInvalidUser() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));

        TestData data = TestDataManager.getUserData();
        String userName = data.getInValidUser().getUserName();
        String passWord = data.getInValidUser().getPassWord();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userName, passWord);

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertEquals(errorMessage, MessageConstants.LOGIN_ERROR_INVALID_USER);
    }

    @Test
    public void loginLockedUser() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));

        TestData data = TestDataManager.getUserData();
        String userName = data.getLockedUser().getUserName();
        String passWord = data.getLockedUser().getPassWord();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userName, passWord);

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains(MessageConstants.LOGIN_ERROR_LOCKED_USER));
    }
}
package tests;

import base.BaseTest;
import config.ConfigReader;
import driver.DriverFactory;
import models.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.TestDataManager;

import java.util.List;

public class CheckoutTest extends BaseTest {
    @Test
    public void checkoutMultipleProductSuccess() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));

        TestData userData = TestDataManager.getUserData();
        String userName = userData.getValidUser().getUserName();
        String password = userData.getValidUser().getPassWord();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userName, password);

        ProductData productData = TestDataManager.getProductData();
        ProductPage productPage = new ProductPage(driver);
        productPage.addMultipleProductToCart(productData.getCheckoutProducts());
        productPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.verifyProductsInCart(productData.getCheckoutProducts());
        cartPage.clickCheckout();

        Customer customer = TestDataManager.getCustomerData().getDefaultCustomer();
//      User user = TestDataManager.getUserData().getValidUser();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCustomerInfo(customer);
        checkoutPage.clickContinue();

        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.clickFinish();

        CheckoutCompletedPage checkoutCompletedPage = new CheckoutCompletedPage(driver);
        Assert.assertTrue(checkoutCompletedPage.isOrderSuccessLabelDisplayed());
    }

    @Test
    public void checkoutSingleProductSuccess () {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));

        TestData userData = TestDataManager.getUserData();
        String userName = userData.getValidUser().getUserName();
        String password = userData.getValidUser().getPassWord();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userName, password);

        ProductData productData = TestDataManager.getProductData();
        ProductPage productPage = new ProductPage(driver);
        String singleProduct = productPage.getRandomSingleProduct(productData.getCheckoutProducts());
        productPage.addSingleProductToCart(singleProduct);
        productPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.verifyProductsInCart(List.of(singleProduct));
        cartPage.clickCheckout();

        Customer customer = TestDataManager.getCustomerData().getVipCustomer();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCustomerInfo(customer);
        checkoutPage.clickContinue();

        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.clickFinish();

        CheckoutCompletedPage checkoutCompletedPage = new CheckoutCompletedPage(driver);
        Assert.assertTrue(checkoutCompletedPage.isOrderSuccessLabelDisplayed());

    }
}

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

public class CheckoutTest extends BaseTest {
    @Test
    public void checkoutSuccess() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));

        TestData userData = TestDataManager.getUserData();
        String userName = userData.getValidUser().getUserName();
        String password = userData.getValidUser().getPassWord();

        System.out.println("username:" + userName + " password: " + password);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(userName, password);
        System.out.println("login success");


        ProductPage productPage = new ProductPage(driver);
        ProductData productData = TestDataManager.getProductData();
        productPage.addMultipleProductToCart(productData.getCheckoutProducts());
        productPage.openCart();
        System.out.print("1");

        CartPage cartPage = new CartPage(driver);
        cartPage.verifyProductsInCart(productData.getCheckoutProducts());
        cartPage.clickCheckout();
        System.out.print("2");


        Customer customer = TestDataManager.getCustomerData().getDefaultCustomer();
        System.out.print("3");
//      User user = TestDataManager.getUserData().getValidUser();




        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCustomerInfo(customer);
        checkoutPage.clickContinue();
        System.out.print("4");

        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.clickFinish();
        System.out.print("5");

        CheckoutCompletedPage checkoutCompletedPage = new CheckoutCompletedPage(driver);
        Assert.assertTrue(checkoutCompletedPage.isOrderSuccessLabelDisplayed());
        System.out.print("6");


// Will update for add Single product later









    }
}

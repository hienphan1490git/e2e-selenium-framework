package pages;

import locators.ProductPageLocator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

import static locators.ProductPageLocator.*;

public class ProductPage extends BasePage{
    public ProductPage (WebDriver driver) {
        super (driver);
    }

    public boolean isProductPageDisplayed() {
        return isDisplayed(LBL_HOMEPAGE_TITLE);
    }

    public By getAddToCartButton(String productName) {
        return By.xpath(String.format(PRODUCT_CART + "//button[contains(@id,'add-to-cart')]",productName));
    }

    public void addSingleProductToCart(String productName) {
        click(getAddToCartButton(productName));
    }

    public void addMultipleProductToCart(List<String> productNames) {
        for (String productName : productNames) {
            addSingleProductToCart(productName);
        }
    }

    public void openCart() {
        click(BTN_CART);
    }
}

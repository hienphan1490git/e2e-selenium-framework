package pages;

import locators.ProductPageLocator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Log;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static locators.ProductPageLocator.*;

public class ProductPage extends BasePage{
    public ProductPage (WebDriver driver) {
        super (driver);
    }

    public boolean isProductPageDisplayed() {
        Log.info("Check Product page is visible");
        return isDisplayed(LBL_HOMEPAGE_TITLE);
    }

    public By getAddToCartButton(String productName) {
        return By.xpath(String.format(PRODUCT_CART + "//button[contains(@id,'add-to-cart')]",productName));
    }

    public void addSingleProductToCart(String productName) {
        Log.info("Add Single product to cart");
        click(getAddToCartButton(productName));
    }

    public void addMultipleProductToCart(List<String> productList) {
        Log.info("Add multiple products to cart");
        for (String productName : productList) {
            addSingleProductToCart(productName);
        }
    }

    public String getRandomSingleProduct(List<String> productList) {
        return productList.get(ThreadLocalRandom.current().nextInt(productList.size()));
    }

    public void openCart() {
        click(BTN_CART);
    }
}

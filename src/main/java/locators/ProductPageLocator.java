package locators;

import org.openqa.selenium.By;

public class ProductPageLocator {
    public static final By LBL_HOMEPAGE_TITLE = By.cssSelector(".app_logo");
//    public static final By BTN_ADD_TO_CART = By.id("add-to-cart-sauce-labs-backpack");
    public static final By BTN_CART = By.cssSelector(".shopping_cart_link");
    public static final String PRODUCT_CART = "//div[text() = '%s']" + "/ancestor::div[contains(@class,'inventory_item')]";
}

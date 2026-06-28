package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import static locators.CartPageLocator.*;

import java.util.List;

public class CartPage extends BasePage{
    public CartPage(WebDriver driver) {
        super(driver);
    }

    private By getCartItems (String productName) {
        return By.xpath("//div[@class='inventory_item_name' and text()='"+ productName + "']");
    }

    public boolean isProductDisplayed(String productName) {
        return isDisplayed(getCartItems(productName));
    }

    public void verifyProductsInCart (List<String> productNames) {
        for (String productName : productNames) {
            if (!isProductDisplayed(productName)) {
                throw new AssertionError("Product not found in cart: " + productName);
            }
        }
    }

    public void clickCheckout() {
        click(BTN_CHECKOUT);
    }
}

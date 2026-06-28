package pages;

import static locators.CheckoutCompletedPageLocator.*;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletedPage extends BasePage{
    public CheckoutCompletedPage (WebDriver driver) {
        super(driver);
    }

    public boolean isOrderSuccessLabelDisplayed() {
        System.out.println(driver.getCurrentUrl());
        return isDisplayed(LBL_ORDER_SUCCESS);
    }

    public String getSuccessMessage() {
        return getText(LBL_ORDER_SUCCESS);
    }
}

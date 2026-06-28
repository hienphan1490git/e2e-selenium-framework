package pages;

import org.openqa.selenium.WebDriver;
import models.Customer;
import static locators.CheckoutPageLocator.*;

public class CheckoutPage extends BasePage{
    public CheckoutPage (WebDriver driver) {
        super(driver);
    }

    public void enterCustomerInfo(Customer customer) {
        type(TXT_FIRSTNAME, customer.getFirstName());
        type(TXT_LASTNAME, customer.getLastName());
        type(TXT_POSTALCODE, customer.getPostalCode());
    }

    public void clickContinue() {
        click(BTN_CONTINUE);
    }
}

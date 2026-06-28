package pages;

import org.openqa.selenium.WebDriver;
import static locators.CheckoutOverviewPageLocator.*;

public class CheckoutOverviewPage extends BasePage{
    public CheckoutOverviewPage (WebDriver driver) {
        super(driver);
    }

    public void clickFinish() {
        click(BTN_FINISH);
    }
}

package pages;

import org.openqa.selenium.WebDriver;
import static locators.LoginPageLocator.*;

public class LoginPage extends BasePage{
    public LoginPage (WebDriver driver) {
        super(driver);
    }

    public void login (String userName, String password) {
        type(TXT_USERNAME, userName);
        type(TXT_PASSWORD, password);
        click(BTN_LOGIN);
    }

    public String getErrorMessage () {
        return getText(ERROR_MESSAGE);
    }
}

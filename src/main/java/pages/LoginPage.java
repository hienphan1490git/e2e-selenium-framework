package pages;

import org.openqa.selenium.WebDriver;
import static locators.LoginPageLocator.*;
import utils.Log;

public class LoginPage extends BasePage{
    public LoginPage (WebDriver driver) {
        super(driver);
    }

    public void login (String userName, String password) {
        Log.info("Login");
        type(TXT_USERNAME, userName);
        type(TXT_PASSWORD, password);
        click(BTN_LOGIN);
    }

    public String getErrorMessage () {
        return getText(ERROR_MESSAGE);
    }
}

package locators;

import org.openqa.selenium.By;

public class LoginPageLocator {
    public static final By TXT_USERNAME = By.id("user-name");
    public static final By TXT_PASSWORD = By.id("password");
    public static final By BTN_LOGIN = By.id("login-button");
//    public static final By BTN_LOGIN = By.cssSelector("button[type = 'submit']");
    public static final By ERROR_MESSAGE = By.cssSelector("h3[data-test='error']");
}

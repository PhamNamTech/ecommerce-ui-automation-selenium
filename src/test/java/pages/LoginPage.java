package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class LoginPage extends BasePage {
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMsg = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        logger.info("Entering username: {}", username);
        waitForElementVisible(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        logger.info("Entering password");
        waitForElementVisible(passwordInput).sendKeys(password);
    }

    public void clickLoginButton() {
        logger.info("Clicking login button");
        waitForElementClickable(loginButton).click();
    }

    public HomePage loginSuccessfully(String username, String password) {
        logger.info("Logging in expecting success");
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return new HomePage(driver);
    }

    public LoginPage loginExpectingError(String username, String password) {
        logger.info("Logging in expecting error");
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();

        return this;
    }

    public String getErrorMsg() {
        String errorMessage = waitForElementVisible(errorMsg).getText();
        logger.info("Login error message: {}", errorMessage);
        return errorMessage;
    }
}

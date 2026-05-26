package base;

import java.util.List;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.LoggerUtils;
import utils.WaitUtils;

public class BasePage {
    protected WebDriver driver;
    protected final Logger logger = LoggerUtils.getLogger(getClass());

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected WebElement waitForElementVisible(By locator) {
        return WaitUtils.waitForElementVisible(driver, locator);
    }

    protected WebElement waitForElementClickable(By locator) {
        return WaitUtils.waitForElementClickable(driver, locator);
    }

    protected List<WebElement> waitForElementsVisible(By locator) {
        return WaitUtils.waitForElementsVisible(driver, locator);
    }
}

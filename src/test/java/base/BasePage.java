package base;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import utils.LoggerUtils;

public class BasePage {
    protected WebDriver driver;
    protected final Logger logger = LoggerUtils.getLogger(getClass());

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }
}

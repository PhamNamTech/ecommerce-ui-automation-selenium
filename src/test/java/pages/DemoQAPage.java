package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class DemoQAPage extends BasePage {
    private final By elementsButton = By.xpath("//a[@href='/elements']");

    public DemoQAPage(WebDriver driver) {
        super(driver);
    }

    public void clickElements() {
        waitForElementClickable(elementsButton).click();
    }
}

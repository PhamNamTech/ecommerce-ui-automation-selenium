package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BasePage;

public class HomePage extends BasePage {
    private final By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    private final By inventoryNames = By.cssSelector("[data-test='inventory-item-name']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public int getProductCount() {
        List<WebElement> products = waitForElementsVisible(inventoryItems);
        logger.info("Product count displayed: {}", products.size());
        return products.size();
    }

    public boolean hasProductName() {
        List<WebElement> productNames = waitForElementsVisible(inventoryNames);
        logger.info("Product name count displayed: {}", productNames.size());

        if (productNames.isEmpty()) {
            return false;
        }

        for (WebElement productNameElement : productNames) {
            String productName = productNameElement.getText();
            if (productName == null || productName.isBlank()) {
                logger.info("Found empty product name");
                return false;
            }
        }

        return true;
    }

    public boolean hasProduct() {
        boolean hasProduct = getProductCount() > 0;
        logger.info("Home page has product: {}", hasProduct);
        return hasProduct;
    }
}

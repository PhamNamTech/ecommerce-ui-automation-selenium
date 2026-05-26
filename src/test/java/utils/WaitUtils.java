package utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
    private static final int DEFAULT_TIMEOUT_SECONDS = 10;

    private WaitUtils() {
    }

    public static WebElement waitForElementVisible(WebDriver driver, By locator) {
        return waitForElementVisible(driver, locator, DEFAULT_TIMEOUT_SECONDS);
    }

    public static WebElement waitForElementVisible(WebDriver driver, By locator, int timeoutSeconds) {
        return createWait(driver, timeoutSeconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementClickable(WebDriver driver, By locator) {
        return waitForElementClickable(driver, locator, DEFAULT_TIMEOUT_SECONDS);
    }

    public static WebElement waitForElementClickable(WebDriver driver, By locator, int timeoutSeconds) {
        return createWait(driver, timeoutSeconds).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static List<WebElement> waitForElementsVisible(WebDriver driver, By locator) {
        return waitForElementsVisible(driver, locator, DEFAULT_TIMEOUT_SECONDS);
    }

    public static List<WebElement> waitForElementsVisible(WebDriver driver, By locator, int timeoutSeconds) {
        return createWait(driver, timeoutSeconds).until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public static boolean waitForUrlContains(WebDriver driver, String text) {
        return waitForUrlContains(driver, text, DEFAULT_TIMEOUT_SECONDS);
    }

    public static boolean waitForUrlContains(WebDriver driver, String text, int timeoutSeconds) {
        return createWait(driver, timeoutSeconds).until(ExpectedConditions.urlContains(text));
    }

    private static WebDriverWait createWait(WebDriver driver, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }
}

package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BasePage;

public class PracticePage extends BasePage {
    private final By elementsMenu = By.xpath("//div[contains(@class,'header-text') and normalize-space()='Elements']");
    private final By tableMenu = By.xpath("//a[@href='/webtables']");
    private final By uploadDownloadMenu = By.xpath("//span[normalize-space()='Upload and Download']");
    private final By downloadButton = By.id("downloadButton");
    private final By uploadFileInput = By.id("uploadFile");
    private final By uploadedFilePath = By.id("uploadedFilePath");
    private final By tableRows = By.cssSelector(".rt-tbody .rt-tr-group");
    private final By rowCells = By.cssSelector(".rt-td");
    private final By editButtonInRow = By.cssSelector("[title='Edit']");

    public PracticePage(WebDriver driver) {
        super(driver);
    }

    public PracticePage clickElementsMenu() {
        waitForElementClickable(elementsMenu).click();

        return new PracticePage(driver);
    }

    public void clickTableMenu() {
        logger.info("Clicking table menu");
        waitForElementClickable(tableMenu).click();
    }

    public void clickUploadDownloadMenu() {
        logger.info("Clicking upload and download menu");
        waitForElementClickable(uploadDownloadMenu).click();
    }

    public void clickDownloadButton() {
        logger.info("Clicking download button");
        waitForElementClickable(downloadButton).click();
    }

    public void uploadFile(String filePath) {
        logger.info("Uploading file: {}", filePath);
        waitForElementVisible(uploadFileInput).sendKeys(filePath);
    }

    public String getUploadedFilePath() {
        String filePath = waitForElementVisible(uploadedFilePath).getText();
        logger.info("Uploaded file path: {}", filePath);
        return filePath;
    }

    public void clickEdit(String firstName, String lastName) {
        logger.info("Clicking edit button for {} {}", firstName, lastName);
        List<WebElement> rows = waitForElementsVisible(tableRows);

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(rowCells);

            if (cells.size() < 2) {
                continue;
            }

            String actualFirstName = cells.get(0).getText().trim();
            String actualLastName = cells.get(1).getText().trim();

            if (actualFirstName.equals(firstName) && actualLastName.equals(lastName)) {
                row.findElement(editButtonInRow).click();
                return;
            }
        }

        throw new NoSuchElementException("Could not find row for user: " + firstName + " " + lastName);
    }

}

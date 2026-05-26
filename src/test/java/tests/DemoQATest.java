package tests;

import java.nio.file.Paths;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DemoQAPage;
import pages.PracticePage;

public class DemoQATest extends BaseTest {

    @Test
    public void TC01() {
        DemoQAPage demoQAPage = new DemoQAPage(driver);
        PracticePage practicePage = new PracticePage(driver);

        demoQAPage.clickElements();
        practicePage.clickTableMenu();
        practicePage.clickEdit("Cierra", "Vega");
    }

    @Test
    public void TC_UPLOAD_DOWNLOAD_001() {
        DemoQAPage demoQAPage = new DemoQAPage(driver);
        PracticePage practicePage = new PracticePage(driver);
        String fileName = "upload-sample.txt";
        String filePath = Paths.get("src/test/resources/" + fileName).toAbsolutePath().toString();

        demoQAPage.clickElements();
        practicePage.clickUploadDownloadMenu();
        practicePage.uploadFile(filePath);

        Assert.assertTrue(practicePage.getUploadedFilePath().contains(fileName),
                "Uploaded file path is not displayed correctly");

        practicePage.clickDownloadButton();
    }
}

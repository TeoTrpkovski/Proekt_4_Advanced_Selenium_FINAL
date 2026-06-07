package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FileUploadPage;
import pages.FileDownloadPage;

import java.io.File;

public class FileOperationsTests extends BaseTest {

    @Test
    public void testFileUploadSuccess() {

        driver.get("https://the-internet.herokuapp.com/upload");

        FileUploadPage page = new FileUploadPage(driver);

        String filePath = System.getProperty("user.dir") + "/src/test/resources/testfiles/sample_upload.txt";

        page.uploadFile(filePath);
        page.clickUploadButton();

        Assert.assertTrue(page.getUploadedFileName().contains("sample_upload.txt"));
    }

    @Test
    public void testFileDownload() {

        driver.get("https://the-internet.herokuapp.com/download");

        FileDownloadPage page = new FileDownloadPage(driver);

        String fileName = "some-file.txt";

        page.clickDownloadLink(fileName);

        Assert.assertTrue(page.verifyFileDownloaded(fileName));
    }
}
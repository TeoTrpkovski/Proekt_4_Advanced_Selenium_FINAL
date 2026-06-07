package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class FileDownloadPage {

    WebDriver driver;

    String downloadPath = System.getProperty("user.dir") + "/downloads";

    public FileDownloadPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickDownloadLink(String fileName) {
        driver.findElement(By.linkText(fileName)).click();
    }

    public boolean verifyFileDownloaded(String fileName) {

        File file = new File(downloadPath + "/" + fileName);

        int attempts = 0;

        while (attempts < 10) {
            if (file.exists()) {
                return true;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            attempts++;
        }

        return false;
    }
}
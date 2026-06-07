package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class MultipleWindowsPage {

    WebDriver driver;

    By newWindowButton = By.linkText("Click Here");

    String originalWindow;

    public MultipleWindowsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickNewWindowButton() {
        originalWindow = driver.getWindowHandle();
        driver.findElement(newWindowButton).click();
    }

    public void switchToNewWindow() {

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public String getNewWindowText() {
        return driver.getPageSource();
    }

    public void closeWindowAndSwitchBack() {
        driver.close();
        driver.switchTo().window(originalWindow);
    }
}
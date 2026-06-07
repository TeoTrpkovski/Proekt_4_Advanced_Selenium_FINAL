package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicLoadingPage {

    WebDriver driver;
    WebDriverWait wait;

    By startButton = By.cssSelector("#start button");
    By finishText = By.id("finish");

    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickStartButton() {
        driver.findElement(startButton).click();
    }

    public void waitForElementToAppear() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(finishText));
    }

    public void waitForElementToDisappear() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(finishText));
    }

    public String getFinishText() {
        return driver.findElement(finishText).getText();
    }

    public void waitForElementAppear() {

    }
}
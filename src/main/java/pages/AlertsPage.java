package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage {

    WebDriver driver;

    By jsAlert = By.cssSelector("button[onclick='jsAlert()']");
    By jsConfirm = By.cssSelector("button[onclick='jsConfirm()']");
    By jsPrompt = By.cssSelector("button[onclick='jsPrompt()']");
    By result = By.id("result");

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAlertButton() {
        driver.findElement(jsAlert).click();
    }

    public void acceptAlert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public void dismissAlert() {
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }

    public void sendTextToPrompt(String text) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }

    public String getAlertText() {
        return driver.findElement(result).getText();
    }
}
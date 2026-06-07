package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class IFramePage {

    WebDriver driver;

    By iframe = By.id("mce_0_ifr");
    By editor = By.id("tinymce");

    public IFramePage(WebDriver driver) {
        this.driver = driver;
    }

    public void switchToIFrame() {
        WebElement frame = driver.findElement(iframe);
        driver.switchTo().frame(frame);
    }

    public void typeInEditor(String text) {
        WebElement body = driver.findElement(editor);
        body.clear();
        body.sendKeys(text);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }
}
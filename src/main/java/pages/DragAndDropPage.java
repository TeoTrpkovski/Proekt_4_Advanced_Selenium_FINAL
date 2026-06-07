package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropPage {

    WebDriver driver;

    By columnA = By.id("column-a");
    By columnB = By.id("column-b");

    public DragAndDropPage(WebDriver driver) {
        this.driver = driver;
    }

    public void dragElementAtoB() {

        Actions actions = new Actions(driver);

        actions.dragAndDrop(
                driver.findElement(columnA),
                driver.findElement(columnB)
        ).perform();
    }

    public void dragElementBtoA() {

        Actions actions = new Actions(driver);

        actions.dragAndDrop(
                driver.findElement(columnB),
                driver.findElement(columnA)
        ).perform();
    }

    public String getElementAText() {
        return driver.findElement(columnA).getText();
    }

    public String getElementBText() {
        return driver.findElement(columnB).getText();
    }
}
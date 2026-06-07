package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DragAndDropPage;

public class DragAndDropTests extends BaseTest {

    @Test
    public void testDragAndDropAtoB() {

        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

        DragAndDropPage page = new DragAndDropPage(driver);

        page.dragElementAtoB();

        Assert.assertTrue(page.getElementBText().contains("A"));
    }

    @Test
    public void testDragAndDropBtoA() {

        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

        DragAndDropPage page = new DragAndDropPage(driver);

        page.dragElementBtoA();

        Assert.assertTrue(page.getElementAText().contains("B"));
    }
}
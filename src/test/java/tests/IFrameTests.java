package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.IFramePage;

public class IFrameTests extends BaseTest {

    @Test
    public void testTypeInIFrame() {

        driver.get("https://the-internet.herokuapp.com/iframe");

        IFramePage page = new IFramePage(driver);

        page.switchToIFrame();
        page.typeInEditor("Hello Selenium");
        page.switchToDefaultContent();

        Assert.assertTrue(true);
    }
}
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MultipleWindowsPage;

public class WindowsTests extends BaseTest {

    @Test
    public void testOpenNewWindow() {

        driver.get("https://the-internet.herokuapp.com/windows");

        MultipleWindowsPage page = new MultipleWindowsPage(driver);

        page.clickNewWindowButton();
        page.switchToNewWindow();

        Assert.assertTrue(page.getNewWindowText().length() > 0);
    }

    @Test
    public void testSwitchBetweenWindows() {

        driver.get("https://the-internet.herokuapp.com/windows");

        MultipleWindowsPage page = new MultipleWindowsPage(driver);

        page.clickNewWindowButton();
        page.switchToNewWindow();
        page.closeWindowAndSwitchBack();

        Assert.assertTrue(driver.getTitle().contains("The Internet"));
    }
}
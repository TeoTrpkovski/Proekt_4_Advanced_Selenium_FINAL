package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

public class AlertsTests extends BaseTest {

    @Test
    public void testAcceptAlert() {

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        AlertsPage page = new AlertsPage(driver);

        page.clickAlertButton();
        page.acceptAlert();

        Assert.assertTrue(page.getAlertText().contains("You successfully"));
    }

    @Test
    public void testPromptWithText() {

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        AlertsPage page = new AlertsPage(driver);

        page.sendTextToPrompt("Hello");

        Assert.assertTrue(page.getAlertText().contains("Hello"));
    }
}
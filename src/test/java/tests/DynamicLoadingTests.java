package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicLoadingPage;

public class DynamicLoadingTests extends BaseTest {

    @Test
    public void testDynamicElementAppears() {

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        DynamicLoadingPage page = new DynamicLoadingPage(driver);

        page.clickStartButton();
        page.waitForElementAppear();

        Assert.assertTrue(page.getFinishText().contains("Hello"));
    }

    @Test
    public void testHiddenElementBecomesVisible() {

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        DynamicLoadingPage page = new DynamicLoadingPage(driver);

        page.clickStartButton();
        page.waitForElementAppear();

        Assert.assertEquals(page.getFinishText(), "Hello World!");
    }
}
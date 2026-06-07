package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ExcelReader;
import utils.CSVReaderUtil;

public class LoginDataDrivenTests extends BaseTest {

    @DataProvider(name = "excelData")
    public Object[][] excelData() {
        return ExcelReader.getTestData(
                System.getProperty("user.dir")
                        + "/src/test/resources/testdata/login_data.xlsx",
                "Sheet1"
        );
    }

    @DataProvider(name = "csvData")
    public Object[][] csvData() {
        return CSVReaderUtil.getTestData(
                System.getProperty("user.dir")
                        + "/src/test/resources/testdata/test_data.csv"
        );
    }

    @Test(dataProvider = "excelData")
    public void testLoginWithExcel(String user, String pass, String expected) {

        driver.get("https://the-internet.herokuapp.com/login");

        LoginPage login = new LoginPage(driver);
        login.login(user, pass);

        if (expected.equals("success")) {
            Assert.assertTrue(login.getSuccessMessage().contains("secure area"));
        } else {
            Assert.assertTrue(login.getErrorMessage().contains("invalid"));
        }
    }

    @Test(dataProvider = "csvData")
    public void testLoginWithCSV(String user, String pass, String expected) {

        driver.get("https://the-internet.herokuapp.com/login");

        LoginPage login = new LoginPage(driver);
        login.login(user, pass);

        if (expected.equals("success")) {
            Assert.assertTrue(login.getSuccessMessage().contains("secure area"));
        } else {
            Assert.assertTrue(login.getErrorMessage().contains("invalid"));
        }
    }
}
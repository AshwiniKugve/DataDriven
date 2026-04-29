package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import utils.ExcelUtil;

public class AmazonTest extends BaseTest {

    @Test(dataProvider = "amazonData")
    public void searchProduct(String product) {

        HomePage home = new HomePage(driver);

        home.searchProduct(product);
    }

    @DataProvider(name = "amazonData")
    public Object[][] getData() throws Exception {

        return ExcelUtil.getData();
    }
}
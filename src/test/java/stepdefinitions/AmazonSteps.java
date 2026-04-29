package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import utils.ExcelUtil;

public class AmazonSteps {

    WebDriver driver;
    HomePage home;

    @Given("User launches amazon")
    public void user_launches_amazon() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in");

        home = new HomePage(driver);
    }

    @When("User searches products from excel")
    public void user_searches_products_from_excel() throws Exception {

        Object[][] data = ExcelUtil.getData();

        for (Object[] obj : data) {

            String product = obj[0].toString();
            home.searchProduct(product);

            // Wait a bit if needed
            Thread.sleep(2000);

            // Go back to Amazon home before next search
            driver.navigate().to("https://www.amazon.in");
        }
    }

    @Then("Close browser")
    public void close_browser() {

        driver.quit();
    }
}
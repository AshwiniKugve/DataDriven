package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "nav-link-accountList")
    WebElement signIn;

    @FindBy(id = "ap_email")
    WebElement username;

    @FindBy(id = "continue")
    WebElement continueBtn;

    @FindBy(id = "ap_password")
    WebElement password;

    @FindBy(id = "signInSubmit")
    WebElement loginBtn;

    public void clickSignIn() {
        signIn.click();
    }

    public void login(String user, String pass) {

        username.sendKeys(user);
        continueBtn.click();
        password.sendKeys(pass);
        loginBtn.click();
    }
}
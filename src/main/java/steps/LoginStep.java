package steps;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.MainPage;

public class LoginStep {

    LoginPage loginPage;

    public LoginStep(WebDriver driver) {
        this.loginPage = new LoginPage(driver);
    }

    public MainPage login(String user, String password) {
        return loginPage
                .open()
                .isPageOpened()
                .login(user, password);
    }
}
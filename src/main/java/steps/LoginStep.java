package steps;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.MainPage;

@Log4j2
public class LoginStep {

    LoginPage loginPage;

    public LoginStep(WebDriver driver) {
        this.loginPage = new LoginPage(driver);
    }

    public MainPage login(String user, String password) {
        log.info("Executing login step");
        return loginPage
                .open()
                .isPageOpened()
                .login(user, password);
    }
}
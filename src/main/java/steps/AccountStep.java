package steps;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import pages.ModuleAccountPage;

@Log4j2
public class AccountStep {

    WebDriver driver;

    public AccountStep(WebDriver driver) {
        this.driver = driver;
    }

    public ModuleAccountPage createAccount(Account account) {
        log.info("Creating account");
        return new MainPage(driver)
                .openAccounts()
                .clickCreateAccount()
                .createAccount(account)
                .saveNewAccount();
    }
}
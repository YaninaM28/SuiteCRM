package steps;

import dto.Account;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import pages.ModuleAccountPage;

public class AccountStep {

    WebDriver driver;

    public AccountStep(WebDriver driver) {
        this.driver = driver;
    }

    public ModuleAccountPage createAccount(Account account) {
        return new MainPage(driver)
                .openAccounts()
                .clickCreateAccount()
                .createAccount(account)
                .saveNewAccount();
    }
}
package tests;

import dto.Account;
import dto.AccountFactory;
import lombok.extern.log4j.Log4j2;
import org.testng.annotations.Test;
import pages.ModuleAccountPage;

import static org.testng.Assert.assertEquals;
import static utils.TestData.PASSWORD;
import static utils.TestData.USER;

@Log4j2
public class AddAccountTest extends BaseTest {

    Account account1 = Account.builder()
            .name("test")
            .fax("1234")
            .build();

    @Test
    public void checkAddAccount() {
        log.info("Starting account creation test");
        Account account = AccountFactory.getAccount();

        log.info("Performing login");
        loginStep.login(USER, PASSWORD);
        ModuleAccountPage createdAccount = accountStep.createAccount(account);

        log.info("Verifying creating account");
        assertEquals(createdAccount.getAccountName().toLowerCase(),
                account.getName().toLowerCase(), "Not created!!!");
        log.info("Account creation test completed!");
    }
}
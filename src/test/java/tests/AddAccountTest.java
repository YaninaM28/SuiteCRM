package tests;

import dto.Account;
import dto.AccountFactory;
import org.testng.annotations.Test;
import pages.ModuleAccountPage;

import static org.testng.Assert.assertEquals;

public class AddAccountTest extends BaseTest {

    @Test
    public void checkAddAccount() {
        Account account = AccountFactory.getAccount();

        loginStep.login("will", "will");
        ModuleAccountPage createdAccount = accountStep.createAccount(account);
        assertEquals(createdAccount.getAccountName().toLowerCase(),
                account.getName().toLowerCase(), "Not created!!!");
    }
}
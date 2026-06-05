package tests;

import lombok.extern.log4j.Log4j2;
import org.testng.annotations.Test;
import pages.MainPage;

import static org.testng.Assert.assertTrue;
import static utils.TestData.PASSWORD;
import static utils.TestData.USER;

@Log4j2
public class LoginTest extends BaseTest {

    @Test
    public void checkLoginWithPositiveCred() {
        log.info("Starting login with positive cred");
        MainPage mainPage =
                loginStep.login(USER, PASSWORD);
        assertTrue(mainPage.isSalesMenuDisplayed(),
                "Login failed"
        );
        log.info("Login test completed successfully");
    }
}

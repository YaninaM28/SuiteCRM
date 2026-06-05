package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class AccountsPage extends BasePage {

    private final By createAccountBtn =
            By.xpath("//*[@id='actionMenuSidebar']/ul/li[1]/a/div[2]");

    public AccountsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public AccountsPage open() {
        log.info("Opening Accounts page");
        return this;
    }

    @Override
    public AccountsPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id='actionMenuSidebar']/ul/li[1]/a/div[2]")
        ));
        return this;
    }

    public NewAccountPage clickCreateAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(createAccountBtn));
        driver.findElement(createAccountBtn).click();
        return new NewAccountPage(driver);
    }
}
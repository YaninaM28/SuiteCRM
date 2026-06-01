package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountsPage extends BasePage {

    private final By createAccountBtn =
            By.xpath("//*[@id='actionMenuSidebar']/ul/li[1]/a/div[2]");

    public AccountsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public AccountsPage open() {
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
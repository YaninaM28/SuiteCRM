package pages;

import dto.Account;
import enums.EmailCheckBox;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.*;

@Log4j2
public class NewAccountPage extends BasePage {

    public NewAccountPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        log.info("Opening New Account page");
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=" +
                "Accounts&return_action=DetailView");
        return new LoginPage(driver);
    }

    public NewAccountPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath
                ("//div[@id='EditView_tabs']/following-sibling::div[@class='buttons']/input[@title='Save']")));
        return this;
    }

    public NewAccountPage createAccount(Account account) {
        log.info("Creating account with name '{}'", account.getName());
        new Input(driver, "Name").write(account.getName());
        new Input(driver, "Office Phone").write(account.getPhone());
        new Input(driver, "Fax").write(account.getFax());
        new CheckBox(driver, EmailCheckBox.OPT_OUT).check();
        new TextArea(driver, "Description").write(account.getDescription());
        new Select(driver, "Type").select(account.getType());
        new Select(driver, "Industry").select(account.getIndustry());
        new AddressTextarea(driver, "Billing Address", "Street").write(account.getStreet());
        new AddressTextarea(driver, "Shipping Address", "Street").write(account.getStreet());

        return this;
    }

    public ModuleAccountPage saveNewAccount() {
        driver.findElement(By.xpath
                        ("//div[@id='EditView_tabs']/following-sibling::div[@class='buttons']/input[@title='Save']"))
                .click();
        return new ModuleAccountPage(driver);
    }
}
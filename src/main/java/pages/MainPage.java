package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage extends BasePage {

    @FindBy(xpath = "//a[contains(text(),'Sales')]")
    private WebElement salesMenu;

    @FindBy(xpath = "//a[text()='Accounts']")
    private WebElement accountsMenu;

    public MainPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Override
    public MainPage open() {
        return this;
    }

    @Override
    public MainPage isPageOpened() {
        return this;
    }

    public boolean isSalesMenuDisplayed() {
        return salesMenu.isDisplayed();
    }

    public AccountsPage openAccounts() {
        salesMenu.click();
        accountsMenu.click();
        return new AccountsPage(driver);
    }
}
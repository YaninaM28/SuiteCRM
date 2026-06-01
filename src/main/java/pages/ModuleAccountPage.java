package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ModuleAccountPage extends BasePage {

    public ModuleAccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public ModuleAccountPage open() {
        return this;
    }

    public ModuleAccountPage isPageOpened() {
        return this;
    }

    public String getAccountName() {
        return driver.findElement(By.cssSelector(".module-title-text")).getText();
    }
}

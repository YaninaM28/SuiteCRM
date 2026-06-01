package wrappers;

import enums.EmailCheckBox;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckBox {

    private final WebDriver driver;
    private final EmailCheckBox checkBox;

    public CheckBox(WebDriver driver, EmailCheckBox checkBox) {
        this.driver = driver;
        this.checkBox = checkBox;
    }

    private WebElement getElement() {
        return driver.findElement(By.xpath(String.format("//div[contains(@class, 'email-address-line-container') and not(contains(@class, 'template'))]" +
                        "//input[contains(@class, 'email-address-%s-flag')]",
                checkBox.getTitle()))
        );
    }

    public void check() {
        WebElement element = getElement();
        if (!element.isSelected()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public boolean isChecked() {
        return getElement().isSelected();
    }
}